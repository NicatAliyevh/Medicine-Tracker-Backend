package az.medicine_tracker.repository;

import az.medicine_tracker.model.entity.MedicationScheduleEntity;
import az.medicine_tracker.model.entity.UserEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.UUID;

public interface MedicationScheduleRepository extends JpaRepository<MedicationScheduleEntity, UUID> {
    Optional<MedicationScheduleEntity> findByIdAndPatient(UUID medicationId, UserEntity patient);
    Page<MedicationScheduleEntity> findAllByPatient(UserEntity patient, Pageable pageable);
}
