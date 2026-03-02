package az.medicine_tracker.service.impl;

import az.medicine_tracker.mapper.UserMapper;
import az.medicine_tracker.model.dto.response.UserResponseDto;
import az.medicine_tracker.model.dto.shared.SuccessResponse;
import az.medicine_tracker.model.entity.UserEntity;
import az.medicine_tracker.repository.UserRepository;
import az.medicine_tracker.service.CaregiverService;
import az.medicine_tracker.utils.common.RepositoryUtils;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CaregiverServiceImpl implements CaregiverService {

    private final RepositoryUtils repositoryUtils;
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    @Transactional
    public SuccessResponse<Page<UserResponseDto>> getMyPatients(String email, Pageable pageable) {
        UserEntity caregiver = repositoryUtils.getUserByEmail(email);
        Page<UserEntity> userEntities = userRepository.findAllByCaregiver(caregiver, pageable);

        return SuccessResponse.of(userEntities.map(userMapper::toDto),"Patients retrieved successfully");
    }
}
