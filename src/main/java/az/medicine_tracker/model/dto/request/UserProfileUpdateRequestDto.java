package az.medicine_tracker.model.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import java.time.LocalDate;

@Data
@RequiredArgsConstructor
public class UserProfileUpdateRequestDto {
    @NotBlank(message = "First name cannot be empty!")
    @Size(max = 50, message = "First name is too long.")
    @Pattern(regexp = "^[A-Za-z0-9]+$", message = "First name cannot contain special characters!")
    String name;
    @Pattern(regexp = "^\\+?[0-9]{7,15}$", message = "Phone number is invalid")
    String phone;
    @Past(message = "Date of birth must be a past date")
    LocalDate dateOfBirth;
    @Size(max = 50, message = "Time Zone must be up to 50 characters")
    String timeZone;
}
