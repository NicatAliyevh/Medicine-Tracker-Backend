package az.medicine_tracker.repository;

import az.medicine_tracker.model.entity.MedicationTimeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface MedicationTimeRepository extends JpaRepository<MedicationTimeEntity,UUID> {
}
