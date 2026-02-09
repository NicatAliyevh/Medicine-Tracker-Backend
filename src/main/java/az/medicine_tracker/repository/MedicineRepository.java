package az.medicine_tracker.repository;

import az.medicine_tracker.model.entity.MedicineEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface MedicineRepository extends JpaRepository<MedicineEntity, UUID> {

}
