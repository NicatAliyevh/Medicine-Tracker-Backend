package az.medicine_tracker.service.impl;

import az.medicine_tracker.model.dto.response.TaskResponseDto;
import az.medicine_tracker.model.dto.shared.SuccessResponse;
import az.medicine_tracker.model.dto.shared.TaskCreatorDto;
import az.medicine_tracker.model.entity.UserEntity;
import az.medicine_tracker.model.entity.task.TaskEntity;
import az.medicine_tracker.repository.TaskRepository;
import az.medicine_tracker.service.AdminService;
import az.medicine_tracker.utils.common.RepositoryUtils;
import az.medicine_tracker.utils.enums.UserRole;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService {

    private final RepositoryUtils repositoryUtils;
    private final TaskRepository taskRepository;

    @Override
    @Transactional
    public SuccessResponse<Page<TaskResponseDto>> getTasks(String email, Pageable pageable) {
        UserEntity admin = repositoryUtils.getUserByEmailAndUserRole(email, UserRole.ADMIN);
        Page<TaskEntity> taskEntities = taskRepository.findAllByAssignedAdmin(admin, pageable);
        return SuccessResponse.of(taskEntities.map(this::toDto), "Tasks retrieved successfully");
    }

    private TaskResponseDto toDto(TaskEntity task){
        System.out.println("converting to dto task");
        return TaskResponseDto.builder()
                .id(task.getId())
                .taskCategory(task.getTaskCategory())
                .createdAt(task.getCreatedAt())
                .taskCreatorDto(
                        TaskCreatorDto.builder()
                                .id(task.getCreatedBy().getId())
                                .name(task.getCreatedBy().getName())
                                .email(task.getCreatedBy().getEmail())
                                .build()
                )
                .build();
    }
}
