package az.medicine_tracker.repository;

import az.medicine_tracker.model.entity.UserEntity;
import az.medicine_tracker.model.entity.task.TaskEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.UUID;

public interface TaskRepository extends JpaRepository<TaskEntity, UUID> {
    Page<TaskEntity> findAllByAssignedAdmin(UserEntity admin, Pageable pageable);
    Optional<TaskEntity> findByIdAndAssignedAdmin(UUID id, UserEntity admin);
}
