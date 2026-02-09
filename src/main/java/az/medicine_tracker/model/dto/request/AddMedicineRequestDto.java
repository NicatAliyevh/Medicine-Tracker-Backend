package az.medicine_tracker.model.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AddMedicineRequestDto {
    @NotBlank(message = "Name is required")
    @Size(max = 40, message = "Name must be at most 40 characters")
    String name;
    @Size(max = 200, message = "Description must be at most 200 characters")
    String description;
}
