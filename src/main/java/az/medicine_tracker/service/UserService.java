package az.medicine_tracker.service;

import az.medicine_tracker.model.dto.request.UserEmailUpdateRequestDto;
import az.medicine_tracker.model.dto.request.UserEmailVerificationRequestDto;
import az.medicine_tracker.model.dto.request.UserPasswordUpdateRequestDto;
import az.medicine_tracker.model.dto.request.UserProfileUpdateRequestDto;
import az.medicine_tracker.model.dto.response.AuthenticationResponseDto;
import az.medicine_tracker.model.dto.response.UserEmailUpdateResponseDto;
import az.medicine_tracker.model.dto.response.UserPasswordUpdateResponseDto;
import az.medicine_tracker.model.dto.response.UserResponseDto;
import az.medicine_tracker.model.dto.shared.SuccessResponse;

public interface UserService {
    SuccessResponse<UserResponseDto> getMyProfile(String email);
    SuccessResponse<UserResponseDto> updateMyProfile(String email, UserProfileUpdateRequestDto userProfileUpdateRequestDto);
    SuccessResponse<UserPasswordUpdateResponseDto> updateMyPassword(String email, UserPasswordUpdateRequestDto userPasswordUpdateRequestDto);
    SuccessResponse<Void> changeMyEmail(String email, UserEmailUpdateRequestDto userEmailUpdateRequestDto);
    SuccessResponse<UserEmailUpdateResponseDto> verifyMyEmail(String email, UserEmailVerificationRequestDto userEmailVerificationRequestDto);
    SuccessResponse<AuthenticationResponseDto> becomeCaregiver(String email);
}
