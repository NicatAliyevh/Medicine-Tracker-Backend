package az.medicine_tracker.utils.scheduler;

import az.medicine_tracker.repository.EmailUpdateTokenRepository;
import az.medicine_tracker.repository.PasswordResetTokenRepository;
import az.medicine_tracker.repository.VerificationTokenRepository;
import jakarta.transaction.Transactional;
import java.time.LocalDateTime;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class TokenCleanUpService {

    private final VerificationTokenRepository verificationTokenRepository;
    private final PasswordResetTokenRepository passwordResetTokenRepository;
    private final EmailUpdateTokenRepository emailUpdateTokenRepository;

    @Scheduled(cron = "0 0 * * * *")
    @Transactional
    public void purgeExpiredTokens() {
        LocalDateTime now = LocalDateTime.now();
        log.info("Running job to clean up expired or abandoned verification tokens older than {}", now);
        verificationTokenRepository.deleteByExpiryDateBefore(now);
        log.info("Expired and abandoned token cleanup job finished at {}", now);
    }

    @Scheduled(cron = "0 0 * * * *")
    @Transactional
    public void purgeExpiredPasswordResetTokens() {
        LocalDateTime now = LocalDateTime.now();
        log.info("Running job to clean up expired password reset tokens older than {}", now);
        passwordResetTokenRepository.deleteByExpiryDateBefore(now);
        log.info("Expired and abandoned password reset token cleanup job finished.");
    }

    @Scheduled(cron = "0 0 * * * *")
    @Transactional
    public void purgeExpiredEmailUpdateTokens() {
        LocalDateTime now = LocalDateTime.now();
        log.info("Running job to clean up expired email update tokens older than {}", now);
        emailUpdateTokenRepository.deleteByExpiryDateBefore(now);
        log.info("Expired and abandoned email update token cleanup job finished at {}", now);
    }
}