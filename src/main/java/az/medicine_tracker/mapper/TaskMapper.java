package az.medicine_tracker.mapper;

import az.medicine_tracker.handler.exception.IllegalRequestException;
import az.medicine_tracker.model.dto.response.MedicineAdditionRequestResponseDto;
import az.medicine_tracker.model.dto.shared.UserBriefDto;
import az.medicine_tracker.model.entity.task.MedicineAdditionRequestEntity;
import az.medicine_tracker.model.entity.task.TaskEntity;
import org.springframework.stereotype.Component;

@Component
public class TaskMapper {
    public MedicineAdditionRequestResponseDto toDto(TaskEntity taskEntity){

        var creator = UserBriefDto.builder()
                .id(taskEntity.getCreatedBy().getId())
                .name(taskEntity.getCreatedBy().getName())
                .email(taskEntity.getCreatedBy().getEmail())
                .build();

        if(taskEntity instanceof MedicineAdditionRequestEntity medicineAdditionRequestEntity) {
            return MedicineAdditionRequestResponseDto.builder()
                    .id(medicineAdditionRequestEntity.getId())
                    .medicineName(medicineAdditionRequestEntity.getMedicineName())
                    .description(medicineAdditionRequestEntity.getDescription())
                    .taskCategory(medicineAdditionRequestEntity.getTaskCategory())
                    .createdAt(medicineAdditionRequestEntity.getCreatedAt())
                    .taskCreator(creator)
                    .requestStatus(medicineAdditionRequestEntity.getRequestStatus())
                    .build();
        }

        throw new IllegalRequestException("Task is not a medicine addition request!");
    }
}
