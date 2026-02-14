package az.medicine_tracker.model.dto.request;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.experimental.FieldDefaults;
import lombok.AccessLevel;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class MedicationScheduleRequestDto {
    @NotNull(message = "Medicine ID must not be null")
    UUID medicineId;
    @NotNull(message = "Start date must not be null")
    @FutureOrPresent(message = "Start date cannot be in the past")
    LocalDate startDate;
    @NotNull(message = "End date must not be null")
    @Future(message = "End date must be in the future")
    LocalDate endDate;
    @NotNull(message = "Dosage must not be null")
    @Positive(message = "Dosage must be greater than 0")
    Long dosage;
    @Size(max = 500, message = "Instructions cannot exceed 500 characters")
    String instructions;
    @NotEmpty(message = "At least one time must be provided")
    List<LocalTime> medicationTimes;
}
