package az.medicine_tracker.repository;

import az.medicine_tracker.model.entity.IntakeStatusEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.UUID;

public interface IntakeStatusRepository extends JpaRepository<IntakeStatusEntity, UUID> {
    Optional<IntakeStatusEntity> findByIdAndMedicationTime_MedicationSchedule_Patient_Email(UUID id, String email);
}
