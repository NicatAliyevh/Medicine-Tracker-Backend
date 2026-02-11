package az.medicine_tracker.service;

import az.medicine_tracker.model.dto.request.MedicationScheduleRequestDto;
import az.medicine_tracker.model.dto.shared.SuccessResponse;

public interface MedicationScheduleService {
    SuccessResponse<Void> createMedicationSchedule(String email, MedicationScheduleRequestDto medicationScheduleRequestDto);
}
