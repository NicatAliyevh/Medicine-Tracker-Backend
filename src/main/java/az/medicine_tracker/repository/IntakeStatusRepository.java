package az.medicine_tracker.repository;

import az.medicine_tracker.model.entity.IntakeStatusEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface IntakeStatusRepository extends JpaRepository<IntakeStatusEntity, UUID> {
    Optional<IntakeStatusEntity> findByIdAndPatientEmail(UUID id, String email);
    Page<IntakeStatusEntity> findAllByPatientEmail(String email, Pageable pageable);
    List<IntakeStatusEntity> findAllByPatientEmail(String email);
}
