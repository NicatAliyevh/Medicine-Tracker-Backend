package az.medicine_tracker.service;

import az.medicine_tracker.model.dto.request.AddMedicineRequestDto;
import az.medicine_tracker.model.dto.response.MedicineResponseDto;
import az.medicine_tracker.model.dto.shared.SuccessResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface MedicineService {
    SuccessResponse<Void> addMedicine(String email, AddMedicineRequestDto addMedicineRequestDto);
    SuccessResponse<Page<MedicineResponseDto>> getMedicines(Pageable pageable);
}
