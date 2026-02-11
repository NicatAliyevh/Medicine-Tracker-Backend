package az.medicine_tracker.controller;

import az.medicine_tracker.model.dto.request.MedicationScheduleRequestDto;
import az.medicine_tracker.service.MedicationScheduleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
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

    @PostMapping
    public ResponseEntity<?> createMedicationSchedule(Principal principal, @Valid @RequestBody MedicationScheduleRequestDto medicationScheduleRequestDto) {
        return ResponseEntity.ok(medicationScheduleService.createMedicationSchedule(principal.getName(), medicationScheduleRequestDto));
    }
}
