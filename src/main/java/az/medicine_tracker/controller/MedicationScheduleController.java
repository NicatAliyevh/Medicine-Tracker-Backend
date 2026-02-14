package az.medicine_tracker.controller;

import az.medicine_tracker.model.dto.request.MedicationScheduleRequestDto;
import az.medicine_tracker.model.dto.response.MedicationScheduleResponseDto;
import az.medicine_tracker.model.dto.shared.SuccessResponse;
import az.medicine_tracker.service.MedicationScheduleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.security.Principal;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/schedule")
@PreAuthorize("hasAuthority('PATIENT')")
public class MedicationScheduleController {
    private final MedicationScheduleService medicationScheduleService;

    @GetMapping
    public ResponseEntity<SuccessResponse<Page<MedicationScheduleResponseDto>>> getMedicationSchedules(Principal principal, Pageable pageable){
        return ResponseEntity.ok(medicationScheduleService.getMedicationSchedules(principal.getName(), pageable));
    }

    @PostMapping
    public ResponseEntity<SuccessResponse<Void>> createMedicationSchedule(Principal principal, @Valid @RequestBody MedicationScheduleRequestDto medicationScheduleRequestDto) {
        return ResponseEntity.ok(medicationScheduleService.createMedicationSchedule(principal.getName(), medicationScheduleRequestDto));
    }

    @DeleteMapping("/{scheduleId}")
    public ResponseEntity<SuccessResponse<Void>> deleteMedicationSchedule(Principal principal, @PathVariable String scheduleId) {
        return ResponseEntity.ok(medicationScheduleService.deleteMedicationSchedule(principal.getName(), scheduleId));
    }
}
