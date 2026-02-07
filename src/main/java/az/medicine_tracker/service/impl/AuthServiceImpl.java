package az.medicine_tracker.service.impl;

import static az.medicine_tracker.utils.common.CommonConstraints.VERIFICATION_CODE_EXPIRY_MINUTES;
import static az.medicine_tracker.utils.common.VerificationCodeGenerator.generateSixDigitVerificationCode;

import az.medicine_tracker.handler.exception.ResourceNotFoundException;
import az.medicine_tracker.model.dto.request.RegistrationRequestDto;
import az.medicine_tracker.model.dto.shared.SuccessResponse;
import az.medicine_tracker.model.entity.VerificationTokenEntity;
import az.medicine_tracker.model.event.NotificationEvent;
import az.medicine_tracker.repository.UserRepository;
import az.medicine_tracker.repository.VerificationTokenRepository;
import az.medicine_tracker.service.AuthService;
import az.medicine_tracker.utils.enums.NotificationType;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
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

    @Override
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
}
