package az.medicine_tracker.service;

import az.medicine_tracker.model.dto.request.UserProfileUpdateRequestDto;
import az.medicine_tracker.model.dto.response.UserResponseDto;
import az.medicine_tracker.model.dto.shared.SuccessResponse;

public interface UserService {
    SuccessResponse<UserResponseDto> getMyProfile(String email);
    SuccessResponse<UserResponseDto> updateMyProfile(String email, UserProfileUpdateRequestDto userProfileUpdateRequestDto);
}
