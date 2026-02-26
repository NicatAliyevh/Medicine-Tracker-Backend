package az.medicine_tracker.service.impl;

import static az.medicine_tracker.utils.common.VerificationCodeGenerator.generateSixDigitVerificationCode;
import static org.springframework.security.core.userdetails.User.withUsername;

import az.medicine_tracker.handler.exception.EmailAlreadyExistsException;
import az.medicine_tracker.handler.exception.IllegalRequestException;
import az.medicine_tracker.handler.exception.InvalidCredentialsException;
import az.medicine_tracker.handler.exception.ResourceNotFoundException;
import az.medicine_tracker.mapper.UserMapper;
import az.medicine_tracker.model.dto.request.UserEmailUpdateRequestDto;
import az.medicine_tracker.model.dto.request.UserEmailVerificationRequestDto;
import az.medicine_tracker.model.dto.request.UserPasswordUpdateRequestDto;
import az.medicine_tracker.model.dto.request.UserProfileUpdateRequestDto;
import az.medicine_tracker.model.dto.response.AuthenticationResponseDto;
import az.medicine_tracker.model.dto.response.UserEmailUpdateResponseDto;
import az.medicine_tracker.model.dto.response.UserPasswordUpdateResponseDto;
import az.medicine_tracker.model.dto.response.UserResponseDto;
import az.medicine_tracker.model.dto.shared.SuccessResponse;
import az.medicine_tracker.model.entity.EmailUpdateTokenEntity;
import az.medicine_tracker.model.entity.UserEntity;
import az.medicine_tracker.repository.EmailUpdateTokenRepository;
import az.medicine_tracker.repository.UserRepository;
import az.medicine_tracker.service.UserService;
import az.medicine_tracker.utils.common.RepositoryUtils;
import az.medicine_tracker.utils.enums.NotificationType;
import az.medicine_tracker.utils.enums.UserRole;
import az.medicine_tracker.utils.notification.NotificationSender;
import az.medicine_tracker.utils.security.JwtService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Map;

@RequiredArgsConstructor
@Service
public class UserServiceImpl implements UserService {

    private final RepositoryUtils repositoryUtils;
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final NotificationSender notificationSender;
    private final EmailUpdateTokenRepository emailUpdateTokenRepository;
    private final AuthServiceImpl authServiceImpl;

    @Override
    @Transactional
    public SuccessResponse<UserResponseDto> getMyProfile(String email) {
        UserEntity user = repositoryUtils.getUserByEmail(email);

        return SuccessResponse.of(userMapper.toDto(user), "User profile retrieved successfully");
    }

    @Override
    @Transactional
    public SuccessResponse<UserResponseDto> updateMyProfile(String email, UserProfileUpdateRequestDto userProfileUpdateRequestDto) {
        UserEntity user = repositoryUtils.getUserByEmail(email);

        user.setName(userProfileUpdateRequestDto.getName());
        user.setPhone(userProfileUpdateRequestDto.getPhone());
        user.setDateOfBirth(userProfileUpdateRequestDto.getDateOfBirth());
        userRepository.save(user);

        return SuccessResponse.of(userMapper.toDto(user), "User profile updated successfully");
    }

    @Override
    @Transactional
    public SuccessResponse<UserPasswordUpdateResponseDto> updateMyPassword(String email, UserPasswordUpdateRequestDto userPasswordUpdateRequestDto) {
        UserEntity userEntity = repositoryUtils.getUserByEmail(email);

        if (!passwordEncoder.matches(userPasswordUpdateRequestDto.getOldPassword(), userEntity.getPassword())) {
            throw new InvalidCredentialsException("Invalid credentials.");
        }
        if (userPasswordUpdateRequestDto.getNewPassword().equals(userPasswordUpdateRequestDto.getOldPassword())) {
            throw new IllegalRequestException("New password must be different from the old password.");
        }

        userEntity.setPassword(passwordEncoder.encode(userPasswordUpdateRequestDto.getNewPassword()));
        userEntity.setPasswordChangedAt(Instant.now());
        userRepository.save(userEntity);

        var userDetails = withUsername(userEntity.getEmail())
                .password(userEntity.getPassword())
                .authorities(userEntity.getUserRole().name())
                .build();

        String accessToken = jwtService.generateToken(userDetails);
        String refreshToken = jwtService.generateRefreshToken(userDetails);
        var userPasswordUpdateResponseDto = UserPasswordUpdateResponseDto.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .userResponseDto(userMapper.toDto(userEntity))
                .build();

        Map<String, Object> data = Map.of("userName", userEntity.getName());

        notificationSender.send(email, NotificationType.PASSWORD_CHANGED, data);

        return SuccessResponse.of(userPasswordUpdateResponseDto, "Password has been updated successfully.");
    }

    @Override
    @Transactional
    public SuccessResponse<Void> changeMyEmail(String email, UserEmailUpdateRequestDto userEmailUpdateRequestDto) {
        UserEntity userEntity = repositoryUtils.getUserByEmail(email);
        if (userRepository.existsByEmail(userEmailUpdateRequestDto.getEmail())) {
            throw new EmailAlreadyExistsException("Email already exists");
        }

        String code = generateSixDigitVerificationCode();
        EmailUpdateTokenEntity emailUpdateTokenEntity = emailUpdateTokenRepository.findByEmail(userEmailUpdateRequestDto.getEmail())
                .orElse(new EmailUpdateTokenEntity());
        emailUpdateTokenEntity.setEmail(userEmailUpdateRequestDto.getEmail());
        emailUpdateTokenEntity.setToken(code);
        emailUpdateTokenEntity.setExpiryDate(LocalDateTime.now().plusMinutes(5));
        emailUpdateTokenRepository.save(emailUpdateTokenEntity);

        Map<String, Object> data = Map.of(
                "userName", userEntity.getName(),
                "isRegistration", Boolean.FALSE,
                "code", code
        );

        notificationSender.send(userEmailUpdateRequestDto.getEmail(), NotificationType.VERIFICATION_CODE, data);

        return SuccessResponse.of("Verification code has been sent to your email address");
    }

    @Override
    @Transactional
    public SuccessResponse<UserEmailUpdateResponseDto> verifyMyEmail(String email, UserEmailVerificationRequestDto userEmailVerificationRequestDto) {
        UserEntity userEntity = repositoryUtils.getUserByEmail(email);
        EmailUpdateTokenEntity emailUpdateTokenEntity = emailUpdateTokenRepository.findByEmail(userEmailVerificationRequestDto.getEmail())
                .orElseThrow(() -> new ResourceNotFoundException("No pending verification found. It may have expired or been verified already"));

        if (emailUpdateTokenEntity.getExpiryDate().isBefore(LocalDateTime.now())) {
            emailUpdateTokenRepository.delete(emailUpdateTokenEntity);
            throw new InvalidCredentialsException("Verification token expired. Please request a new one.");
        }
        if (!emailUpdateTokenEntity.getToken().equals(userEmailVerificationRequestDto.getCode())) {
            throw new InvalidCredentialsException("Invalid verification code");
        }

        emailUpdateTokenRepository.delete(emailUpdateTokenEntity);
        userEntity.setEmail(userEmailVerificationRequestDto.getEmail());
        userEntity.setEmailChangedAt(Instant.now());
        userRepository.save(userEntity);

        var userDetails = withUsername(userEntity.getEmail())
                .password(userEntity.getPassword())
                .authorities(userEntity.getUserRole().name())
                .build();

        String accessToken = jwtService.generateToken(userDetails);
        String refreshToken = jwtService.generateRefreshToken(userDetails);
        var userEmailUpdateResponseDto = UserEmailUpdateResponseDto.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .userResponseDto(userMapper.toDto(userEntity))
                .build();

        return SuccessResponse.of(userEmailUpdateResponseDto,"Email has been updated successfully");
    }

    @Override
    @Transactional
    public SuccessResponse<AuthenticationResponseDto> becomeCaregiver(String email) {
        UserEntity userEntity = repositoryUtils.getUserByEmail(email);

        if(userEntity.getUserRole() == UserRole.CAREGIVER){
            throw new IllegalRequestException("Illegal request");
        }

        userEntity.setUserRole(UserRole.CAREGIVER);
        userEntity.setRoleChangedAt(Instant.now());
        userRepository.save(userEntity);

        Map<String, Object> data = Map.of("userName", userEntity.getName());

        notificationSender.send(email, NotificationType.BECOME_CAREGIVER, data);

        return SuccessResponse.of(authServiceImpl.generateAuthResponse(userEntity), "Patient has been become caregiver successfully");
    }
}

