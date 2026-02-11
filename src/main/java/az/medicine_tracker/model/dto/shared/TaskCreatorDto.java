package az.medicine_tracker.model.dto.shared;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.FieldDefaults;
import java.util.UUID;

@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TaskCreatorDto {
    UUID id;
    String name;
    String email;
}
