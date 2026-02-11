package az.medicine_tracker.service;

import az.medicine_tracker.model.dto.response.TaskResponseDto;
import az.medicine_tracker.model.dto.shared.SuccessResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface AdminService {
    SuccessResponse<Page<TaskResponseDto>> getTasks(String email, Pageable pageable);
}
