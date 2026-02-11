package az.medicine_tracker.model.entity.task;

import az.medicine_tracker.utils.enums.RequestStatus;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.springframework.data.annotation.CreatedDate;
import java.time.Instant;


@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@DiscriminatorValue("ADD_MEDICINE")
public class MedicineAdditionRequestEntity extends TaskEntity {
    @Column(name = "medicine_name")
    String medicineName;
    @Column(name = "description")
    String description;
    @Enumerated(EnumType.STRING)
    @Column(name = "request_status")
    RequestStatus requestStatus;
    @Column(name = "rejection_reason")
    String rejectionReason;
    @CreatedDate
    @Column(name = "request_closed_at")
    Instant requestClosedAt;
}
