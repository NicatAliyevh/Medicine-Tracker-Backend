package az.medicine_tracker.service;

import az.medicine_tracker.model.dto.request.AccountVerificationRequestDto;
import az.medicine_tracker.model.dto.request.ForgotPasswordRequestDto;
import az.medicine_tracker.model.dto.request.LoginRequestDto;
import az.medicine_tracker.model.dto.request.RefreshTokenRequestDto;
import az.medicine_tracker.model.dto.request.RegistrationRequestDto;
import az.medicine_tracker.model.dto.request.ResetPasswordRequestDto;
import az.medicine_tracker.model.dto.response.AuthenticationResponseDto;
import az.medicine_tracker.model.dto.shared.SuccessResponse;

public interface AuthService {
    SuccessResponse<Void> register(RegistrationRequestDto registrationRequestDto);
    SuccessResponse<AuthenticationResponseDto> verify(AccountVerificationRequestDto accountVerificationRequestDto);
    SuccessResponse<AuthenticationResponseDto> login(LoginRequestDto loginRequestDto);
    SuccessResponse<Void> forgotPassword(ForgotPasswordRequestDto forgotPasswordRequestDto);
    SuccessResponse<Void> resetPassword(ResetPasswordRequestDto resetPasswordRequestDto);
    SuccessResponse<AuthenticationResponseDto> refreshToken(RefreshTokenRequestDto refreshTokenRequestDto);
}
