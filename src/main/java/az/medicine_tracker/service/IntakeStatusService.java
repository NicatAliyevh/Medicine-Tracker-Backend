package az.medicine_tracker.service;

import az.medicine_tracker.model.dto.shared.SuccessResponse;
import java.util.UUID;

public interface IntakeStatusService {
    SuccessResponse<Void> confirmIntake(String email, UUID intakeId);
}
