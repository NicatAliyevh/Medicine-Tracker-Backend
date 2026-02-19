package az.medicine_tracker.repository;

import az.medicine_tracker.model.entity.NotificationEntity;
import az.medicine_tracker.model.entity.UserEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.UUID;

public interface NotificationRepository extends JpaRepository<NotificationEntity, UUID> {
    Page<NotificationEntity> findAllByUser(UserEntity user, Pageable pageable);
    Optional<NotificationEntity> findByIdAndUser(UUID notificationId, UserEntity user);
}
