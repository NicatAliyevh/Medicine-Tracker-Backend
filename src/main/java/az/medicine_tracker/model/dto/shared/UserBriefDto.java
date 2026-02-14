package az.medicine_tracker.model.dto.shared;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.FieldDefaults;
import java.util.UUID;

@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserBriefDto {
    UUID id;
    String name;
    String email;
}
