package az.medicine_tracker.service.impl;

import static az.medicine_tracker.utils.common.CommonConstraints.VERIFICATION_CODE_EXPIRY_MINUTES;
import static az.medicine_tracker.utils.common.VerificationCodeGenerator.generateSixDigitVerificationCode;
import static org.springframework.security.core.userdetails.User.withUsername;

import az.medicine_tracker.handler.exception.InvalidCredentialsException;
import az.medicine_tracker.handler.exception.ResourceNotFoundException;
import az.medicine_tracker.model.dto.request.AccountVerificationRequestDto;
import az.medicine_tracker.model.dto.request.LoginRequestDto;
import az.medicine_tracker.model.dto.request.RegistrationRequestDto;
import az.medicine_tracker.model.dto.response.AuthenticationResponseDto;
import az.medicine_tracker.model.dto.shared.SuccessResponse;
import az.medicine_tracker.model.entity.UserEntity;
import az.medicine_tracker.model.entity.VerificationTokenEntity;
import az.medicine_tracker.model.event.NotificationEvent;
import az.medicine_tracker.repository.UserRepository;
import az.medicine_tracker.repository.VerificationTokenRepository;
import az.medicine_tracker.service.AuthService;
import az.medicine_tracker.utils.enums.NotificationType;
import az.medicine_tracker.utils.security.JwtService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final VerificationTokenRepository verificationTokenRepository;
    private final PasswordEncoder passwordEncoder;
    private final ApplicationEventPublisher applicationEventPublisher;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    @Override
    @Transactional
    public SuccessResponse<Void> register(RegistrationRequestDto registrationRequestDto) {
        if(userRepository.findByEmail(registrationRequestDto.getEmail()).isPresent()) {
            throw new ResourceNotFoundException("Email is already in use");
        }

        VerificationTokenEntity verificationTokenEntity = verificationTokenRepository.findByEmail(registrationRequestDto.getEmail())
                .orElse(new VerificationTokenEntity());

        String code = generateSixDigitVerificationCode();

        verificationTokenEntity.setToken(passwordEncoder.encode(code));
        verificationTokenEntity.setName(registrationRequestDto.getUsername());
        verificationTokenEntity.setPassword(passwordEncoder.encode(registrationRequestDto.getPassword()));
        verificationTokenEntity.setEmail(registrationRequestDto.getEmail());
        verificationTokenEntity.setExpiryDate(LocalDateTime.now().plusMinutes(VERIFICATION_CODE_EXPIRY_MINUTES));
        verificationTokenRepository.save(verificationTokenEntity);

        applicationEventPublisher.publishEvent(new NotificationEvent(
                registrationRequestDto.getEmail(),
                NotificationType.VERIFICATION_CODE,
                Map.of(
                        "userName", registrationRequestDto.getUsername(),
                        "code", code,
                        "isRegistration", Boolean.TRUE
                )
        ));

        return SuccessResponse.of("Verification code has been sent to your email");
    }

    @Override
    @Transactional
    public SuccessResponse<AuthenticationResponseDto> verify(AccountVerificationRequestDto accountVerificationRequestDto) {
        VerificationTokenEntity verificationTokenEntity = verificationTokenRepository.findByEmail(accountVerificationRequestDto.getEmail())
                .orElseThrow( () -> new ResourceNotFoundException("No verification process found for the specified email"));

        if(verificationTokenEntity.getExpiryDate().isBefore(LocalDateTime.now())) {
            System.out.println("Verification code expiry: " + verificationTokenEntity.getExpiryDate());
            System.out.println("Now: " + LocalDateTime.now());
            throw new ResourceNotFoundException("Verification code has expired");
        }

        System.out.println("Raw code from DTO: " + accountVerificationRequestDto.getCode());
        System.out.println("Encoded token from DB: " + verificationTokenEntity.getToken());

        if(!passwordEncoder.matches(accountVerificationRequestDto.getCode(), verificationTokenEntity.getToken())) {
            throw new InvalidCredentialsException("Invalid verification code");
        }

        var user = UserEntity.builder()
                .name(verificationTokenEntity.getName())
                .email(verificationTokenEntity.getEmail())
                .password(verificationTokenEntity.getPassword())
                .build();
        userRepository.save(user);
        verificationTokenRepository.delete(verificationTokenEntity);

        applicationEventPublisher.publishEvent(new NotificationEvent(
                verificationTokenEntity.getEmail(),
                NotificationType.ACCOUNT_VERIFIED,
                Map.of(
                        "userName", verificationTokenEntity.getName()
                )
        ));

        return SuccessResponse.of(generateAuthResponse(user), "Account verified successfully. Welcome to Shopery!");
    }

    @Override
    @Transactional
    public SuccessResponse<AuthenticationResponseDto> login(LoginRequestDto loginRequestDto) {
        UserEntity user = getUser(loginRequestDto.getEmail());

        try{
            authenticate(loginRequestDto);
        } catch (Exception e) {
            throw new InvalidCredentialsException("Invalid username or password");
        }

        return SuccessResponse.of(generateAuthResponse(user), "Login successful");
    }

    private UserEntity getUser(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new InvalidCredentialsException("Invalid email or password."));
    }

    private void authenticate(LoginRequestDto dto) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        dto.getEmail(),
                        dto.getPassword()
                )
        );
    }

    private AuthenticationResponseDto generateAuthResponse(UserEntity user) {
        var userDetails = withUsername(user.getEmail())
                .password(user.getPassword())
                .authorities(user.getUserRole().name())
                .build();

        String accessToken = jwtService.generateToken(userDetails);
        String refreshToken = jwtService.generateRefreshToken(userDetails);

        return AuthenticationResponseDto.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .build();
    }
}
