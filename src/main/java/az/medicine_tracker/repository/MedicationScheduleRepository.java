package az.medicine_tracker.repository;

import az.medicine_tracker.model.entity.MedicationScheduleEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface MedicationScheduleRepository extends JpaRepository<MedicationScheduleEntity, UUID> {

}
