package az.medicine_tracker.service.impl;

import az.medicine_tracker.model.dto.request.UserProfileUpdateRequestDto;
import az.medicine_tracker.model.dto.response.UserResponseDto;
import az.medicine_tracker.model.dto.shared.SuccessResponse;
import az.medicine_tracker.model.entity.UserEntity;
import az.medicine_tracker.repository.UserRepository;
import az.medicine_tracker.service.UserService;
import az.medicine_tracker.utils.common.RepositoryUtils;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class UserServiceImpl implements UserService {

    private final RepositoryUtils repositoryUtils;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public SuccessResponse<UserResponseDto> getMyProfile(String email) {
        UserEntity user = repositoryUtils.getUserByEmail(email);

        return SuccessResponse.of(toDto(user), "User profile retrieved successfully");
    }

    @Override
    @Transactional
    public SuccessResponse<UserResponseDto> updateMyProfile(String email, UserProfileUpdateRequestDto userProfileUpdateRequestDto) {
        UserEntity user = repositoryUtils.getUserByEmail(email);

        user.setName(userProfileUpdateRequestDto.getName());
        user.setPhone(userProfileUpdateRequestDto.getPhone());
        user.setDateOfBirth(userProfileUpdateRequestDto.getDateOfBirth());
        userRepository.save(user);

        return SuccessResponse.of(toDto(user), "User profile updated successfully");
    }

    private UserResponseDto toDto(UserEntity userEntity) {
        return UserResponseDto.builder()
                .id(userEntity.getId())
                .name(userEntity.getName())
                .email(userEntity.getEmail())
                .userRole(userEntity.getUserRole())
                .phone(userEntity.getPhone())
                .dateOfBirth(userEntity.getDateOfBirth())
                .createdAt(userEntity.getCreatedAt())
                .updatedAt(userEntity.getUpdatedAt())
                .build();
    }
}

