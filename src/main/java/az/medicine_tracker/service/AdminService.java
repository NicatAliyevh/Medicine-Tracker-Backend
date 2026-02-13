package az.medicine_tracker.service;

import az.medicine_tracker.model.dto.response.TaskResponseDto;
import az.medicine_tracker.model.dto.response.UserResponseDto;
import az.medicine_tracker.model.dto.shared.SuccessResponse;
import az.medicine_tracker.utils.enums.UserRole;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface AdminService {
    SuccessResponse<Page<TaskResponseDto>> getTasks(String email, Pageable pageable);
    SuccessResponse<Page<UserResponseDto>> getUsers(Pageable pageable);
    SuccessResponse<Page<UserResponseDto>> getUsersByRole(UserRole userRole, Pageable pageable);
    SuccessResponse<Void> approve(String email, String taskId);
}
