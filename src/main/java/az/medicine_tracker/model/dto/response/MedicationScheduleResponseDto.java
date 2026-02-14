package az.medicine_tracker.model.dto.response;

import az.medicine_tracker.model.dto.shared.UserBriefDto;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.FieldDefaults;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
@Builder
public class MedicationScheduleResponseDto {
    UUID id;
    LocalDate startDate;
    LocalDate endDate;
    Long dosage;
    String instructions;
    UserBriefDto patient;
    MedicineResponseDto medicine;
    List<LocalTime> medicationTimes;
}
