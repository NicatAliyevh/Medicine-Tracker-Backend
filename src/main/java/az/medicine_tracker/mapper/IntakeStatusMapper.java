package az.medicine_tracker.mapper;

import az.medicine_tracker.model.dto.response.IntakeStatusResponseDto;
import az.medicine_tracker.model.entity.IntakeStatusEntity;
import org.springframework.stereotype.Component;

@Component
public class IntakeStatusMapper {
    public IntakeStatusResponseDto toDto(IntakeStatusEntity intakeStatusEntity) {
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
