package az.medicine_tracker.controller;

import az.medicine_tracker.model.dto.request.MedicineAdditionRequestDto;
import az.medicine_tracker.model.dto.response.MedicineResponseDto;
import az.medicine_tracker.model.dto.shared.SuccessResponse;
import az.medicine_tracker.service.MedicineService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.security.Principal;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/medicines")
public class MedicineController {

    private final MedicineService medicineService;

    @PostMapping("/add")
    public ResponseEntity<SuccessResponse<Void>> addMedicine(Principal principal, @Valid @RequestBody MedicineAdditionRequestDto medicineAdditionRequestDto) {
        return ResponseEntity.ok(medicineService.addMedicine(principal.getName(), medicineAdditionRequestDto));
    }

    @GetMapping
    public ResponseEntity<SuccessResponse<Page<MedicineResponseDto>>> getMedicines(Pageable pageable){
        return ResponseEntity.ok(medicineService.getMedicines(pageable));
    }
}
