package az.medicine_tracker.service;

import az.medicine_tracker.model.dto.request.TaskRejectRequestDto;
import az.medicine_tracker.model.dto.response.MedicineAdditionRequestResponseDto;
import az.medicine_tracker.model.dto.response.MedicineResponseDto;
import az.medicine_tracker.model.dto.response.UserResponseDto;
import az.medicine_tracker.model.dto.shared.SuccessResponse;
import az.medicine_tracker.utils.enums.UserRole;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface AdminService {
    SuccessResponse<Page<MedicineAdditionRequestResponseDto>> getTasks(String email, Pageable pageable);
    SuccessResponse<Page<UserResponseDto>> getUsers(Pageable pageable);
    SuccessResponse<Page<UserResponseDto>> getUsersByRole(UserRole userRole, Pageable pageable);
    SuccessResponse<Void> approve(String email, String taskId);
    SuccessResponse<Void> reject(String email, String taskId, TaskRejectRequestDto taskRejectRequestDto);
    SuccessResponse<Page<MedicineResponseDto>> getMedicines(Pageable pageable);
    SuccessResponse<Void> deleteMedicine(String medicineId);
}
