package az.medicine_tracker.model.dto.response;

import az.medicine_tracker.utils.enums.UserRole;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.FieldDefaults;
import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserResponseDto {
    UUID id;
    String name;
    String email;
    UserRole userRole;
    String phone;
    LocalDate dateOfBirth;
    Instant createdAt;
    Instant updatedAt;
}
