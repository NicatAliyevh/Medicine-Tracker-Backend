package az.medicine_tracker.controller;

import az.medicine_tracker.model.dto.request.IntakeStatusHistoryRequestDto;
import az.medicine_tracker.model.dto.response.IntakeStatusResponseDto;
import az.medicine_tracker.model.dto.response.UserResponseDto;
import az.medicine_tracker.model.dto.shared.SuccessResponse;
import az.medicine_tracker.service.CaregiverService;
import org.springframework.web.bind.annotation.RequestBody;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.security.Principal;
import java.util.List;

@RestController
@RequiredArgsConstructor
@PreAuthorize("hasAuthority('CAREGIVER')")
@RequestMapping("/api/v1/users/me")
public class CaregiverController {

    private final CaregiverService caregiverService;

    @GetMapping("/patients")
    public ResponseEntity<SuccessResponse<Page<UserResponseDto>>> getPatients(Principal principal, Pageable pageable){
        return ResponseEntity.ok(caregiverService.getMyPatients(principal.getName(), pageable));
    }

    @PostMapping("/patients/history")
    public ResponseEntity<SuccessResponse<List<IntakeStatusResponseDto>>> getPatientHistory(@RequestBody @Valid IntakeStatusHistoryRequestDto intakeStatusHistoryRequestDto, Principal principal){
        System.out.println("Received DTO: " + intakeStatusHistoryRequestDto);
        return ResponseEntity.ok(caregiverService.getMyPatientIntakeHistory(principal.getName(), intakeStatusHistoryRequestDto));
    }
}
