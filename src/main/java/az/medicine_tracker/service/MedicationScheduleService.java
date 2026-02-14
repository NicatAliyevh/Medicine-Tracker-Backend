package az.medicine_tracker.service;

import az.medicine_tracker.model.dto.request.MedicationScheduleRequestDto;
import az.medicine_tracker.model.dto.response.MedicationScheduleResponseDto;
import az.medicine_tracker.model.dto.shared.SuccessResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface MedicationScheduleService {
    SuccessResponse<Void> createMedicationSchedule(String email, MedicationScheduleRequestDto medicationScheduleRequestDto);
    SuccessResponse<Void> deleteMedicationSchedule(String email, String scheduleId);
    SuccessResponse<Page<MedicationScheduleResponseDto>> getMedicationSchedules(String email, Pageable pageable);
}
