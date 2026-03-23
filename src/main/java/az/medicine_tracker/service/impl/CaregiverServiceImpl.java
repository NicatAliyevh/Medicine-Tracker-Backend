package az.medicine_tracker.service.impl;

import az.medicine_tracker.handler.exception.ForbiddenActionException;
import az.medicine_tracker.mapper.IntakeStatusMapper;
import az.medicine_tracker.mapper.UserMapper;
import az.medicine_tracker.model.dto.request.IntakeStatusHistoryRequestDto;
import az.medicine_tracker.model.dto.response.IntakeStatusResponseDto;
import az.medicine_tracker.model.dto.response.UserResponseDto;
import az.medicine_tracker.model.dto.shared.SuccessResponse;
import az.medicine_tracker.model.entity.IntakeStatusEntity;
import az.medicine_tracker.model.entity.UserEntity;
import az.medicine_tracker.repository.IntakeStatusRepository;
import az.medicine_tracker.repository.UserRepository;
import az.medicine_tracker.service.CaregiverService;
import az.medicine_tracker.utils.common.RepositoryUtils;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CaregiverServiceImpl implements CaregiverService {

    private final RepositoryUtils repositoryUtils;
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final IntakeStatusRepository intakeStatusRepository;
    private final IntakeStatusMapper intakeStatusMapper;

    @Override
    @Transactional
    public SuccessResponse<Page<UserResponseDto>> getMyPatients(String email, Pageable pageable) {
        UserEntity caregiver = repositoryUtils.getUserByEmail(email);
        Page<UserEntity> userEntities = userRepository.findAllByCaregiver(caregiver, pageable);

        return SuccessResponse.of(userEntities.map(userMapper::toDto),"Patients retrieved successfully");
    }

    @Override
    @Transactional
    public SuccessResponse<List<IntakeStatusResponseDto>> getMyPatientIntakeHistory(String email, IntakeStatusHistoryRequestDto intakeStatusHistoryRequestDto) {
        UserEntity caregiver = repositoryUtils.getUserByEmail(email);
        UserEntity patient = repositoryUtils.getUserByEmail(intakeStatusHistoryRequestDto.getPatientEmail());

        if(!caregiver.getPatients().contains(patient)){
            throw new ForbiddenActionException("You are not allowed to perform this action");
        }

        List<IntakeStatusEntity> intakeStatusEntities = intakeStatusRepository.findAllByPatientEmail(patient.getEmail());
        return SuccessResponse.of(intakeStatusEntities.stream().map(intakeStatusMapper::toDto).toList(),"Intake status history retrieved successfully!");
    }
}
