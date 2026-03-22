package az.medicine_tracker.model.dto.response;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.FieldDefaults;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class IntakeStatusResponseDto {
    UUID id;
    String name;
    String email;
    Boolean isTaken;
    LocalDate scheduledDate;
    LocalTime scheduledTime;
}
