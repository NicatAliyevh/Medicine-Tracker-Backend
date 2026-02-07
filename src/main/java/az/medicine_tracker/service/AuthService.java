package az.medicine_tracker.service;

import az.medicine_tracker.model.dto.request.RegistrationRequestDto;
import az.medicine_tracker.model.dto.shared.SuccessResponse;

public interface AuthService {
    SuccessResponse<Void> register(RegistrationRequestDto registrationRequestDto);
}
