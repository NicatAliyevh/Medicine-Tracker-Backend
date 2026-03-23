package az.medicine_tracker.service;

import az.medicine_tracker.model.dto.request.IntakeStatusHistoryRequestDto;
import az.medicine_tracker.model.dto.response.IntakeStatusResponseDto;
import az.medicine_tracker.model.dto.response.UserResponseDto;
import az.medicine_tracker.model.dto.shared.SuccessResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

public interface CaregiverService {
    SuccessResponse<Page<UserResponseDto>> getMyPatients(String email, Pageable pageable);
    SuccessResponse<List<IntakeStatusResponseDto>> getMyPatientIntakeHistory(String email, IntakeStatusHistoryRequestDto intakeStatusHistoryRequestDto);
}
