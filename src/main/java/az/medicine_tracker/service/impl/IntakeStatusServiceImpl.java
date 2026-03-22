package az.medicine_tracker.service.impl;

import az.medicine_tracker.handler.exception.ResourceNotFoundException;
import az.medicine_tracker.model.dto.response.IntakeStatusResponseDto;
import az.medicine_tracker.model.dto.shared.SuccessResponse;
import az.medicine_tracker.model.entity.IntakeStatusEntity;
import az.medicine_tracker.repository.IntakeStatusRepository;
import az.medicine_tracker.service.IntakeStatusService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class IntakeStatusServiceImpl implements IntakeStatusService {

    private final IntakeStatusRepository intakeStatusRepository;

    @Override
    @Transactional
    public SuccessResponse<Void> confirmIntake(String email, UUID intakeId) {
        IntakeStatusEntity intakeStatus = intakeStatusRepository.findByIdAndPatientEmail(intakeId, email)
                .orElseThrow(() -> new ResourceNotFoundException("Intake record not found"));

        intakeStatus.setTaken(Boolean.TRUE);
        intakeStatusRepository.save(intakeStatus);
        return SuccessResponse.of("Intake confirmed successfully");
    }

    @Override
    @Transactional
    public SuccessResponse<Page<IntakeStatusResponseDto>> getMyIntakeHistory(String email, Pageable pageable) {
        Page<IntakeStatusEntity> intakeStatusEntities = intakeStatusRepository.findAllByPatientEmail(email, pageable);
        return SuccessResponse.of(intakeStatusEntities.map(this::toDto), "Intake status history retrieved successfully!");
    }

    private IntakeStatusResponseDto toDto(IntakeStatusEntity intakeStatusEntity) {
        return IntakeStatusResponseDto.builder()
                .id(intakeStatusEntity.getId())
                .name(intakeStatusEntity.getPatient().getName())
                .email(intakeStatusEntity.getPatient().getEmail())
                .isTaken(intakeStatusEntity.isTaken())
                .scheduledDate(intakeStatusEntity.getScheduledDate())
                .scheduledTime(intakeStatusEntity.getMedicationTime().getTime())
                .build();
    }
}
