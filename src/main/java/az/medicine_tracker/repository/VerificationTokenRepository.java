package az.medicine_tracker.repository;

import az.medicine_tracker.model.entity.VerificationTokenEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

public interface VerificationTokenRepository extends JpaRepository<VerificationTokenEntity, UUID> {
    Optional<VerificationTokenEntity> findByEmail(String email);
    void deleteByExpiryDateBefore(LocalDateTime expiryDateBefore);
}
