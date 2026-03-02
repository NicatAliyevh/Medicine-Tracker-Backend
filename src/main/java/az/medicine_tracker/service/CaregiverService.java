package az.medicine_tracker.service;

import az.medicine_tracker.model.dto.response.UserResponseDto;
import az.medicine_tracker.model.dto.shared.SuccessResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CaregiverService {
    SuccessResponse<Page<UserResponseDto>> getMyPatients(String email, Pageable pageable);
}
