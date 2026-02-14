package az.medicine_tracker.model.dto.response;

import az.medicine_tracker.model.dto.shared.TaskCreatorDto;
import az.medicine_tracker.utils.enums.RequestStatus;
import az.medicine_tracker.utils.enums.TaskCategory;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.FieldDefaults;
import java.time.Instant;
import java.util.UUID;

@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class MedicineAdditionRequestResponseDto {
    UUID id;
    String medicineName;
    String description;
    TaskCategory taskCategory;
    TaskCreatorDto taskCreatorDto;
    Instant createdAt;
    RequestStatus requestStatus;
}
