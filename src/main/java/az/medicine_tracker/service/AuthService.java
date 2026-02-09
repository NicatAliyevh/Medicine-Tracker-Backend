package az.medicine_tracker.service;

import az.medicine_tracker.model.dto.request.AccountVerificationRequestDto;
import az.medicine_tracker.model.dto.request.LoginRequestDto;
import az.medicine_tracker.model.dto.request.RegistrationRequestDto;
import az.medicine_tracker.model.dto.response.AuthenticationResponseDto;
import az.medicine_tracker.model.dto.shared.SuccessResponse;

public interface AuthService {
    SuccessResponse<Void> register(RegistrationRequestDto registrationRequestDto);
    SuccessResponse<AuthenticationResponseDto> verify(AccountVerificationRequestDto accountVerificationRequestDto);
    SuccessResponse<AuthenticationResponseDto> login(LoginRequestDto loginRequestDto);
}
