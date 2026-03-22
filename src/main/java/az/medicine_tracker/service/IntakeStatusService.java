package az.medicine_tracker.service;

import az.medicine_tracker.model.dto.response.IntakeStatusResponseDto;
import az.medicine_tracker.model.dto.shared.SuccessResponse;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import java.util.UUID;

public interface IntakeStatusService {
    SuccessResponse<Void> confirmIntake(String email, UUID intakeId);
    SuccessResponse<Page<IntakeStatusResponseDto>> getMyIntakeHistory(String email, Pageable pageable);
}
