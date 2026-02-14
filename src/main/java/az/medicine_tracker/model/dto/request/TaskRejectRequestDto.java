package az.medicine_tracker.model.dto.request;

import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TaskRejectRequestDto {
    @Size(min = 10, max = 300, message = "Message must be at most 300 characters")
    String rejectionReason;
}
