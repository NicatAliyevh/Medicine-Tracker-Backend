package az.medicine_tracker.utils.scheduler;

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
public class TokenCleanupService {

    private final VerificationTokenRepository verificationTokenRepository;

    @Scheduled(cron = "0 0 * * * *")
    @Transactional
    public void purgeExpiredTokens() {
        LocalDateTime now = LocalDateTime.now();
        log.info("Running job to clean up expired or abandoned verification tokens older than {}", now);
        verificationTokenRepository.deleteByExpiryDateBefore(now);
        log.info("Expired and abandoned token cleanup job finished at {}", now);
    }
}