package az.medicine_tracker.controller;

import az.medicine_tracker.model.dto.response.IntakeStatusResponseDto;
import az.medicine_tracker.model.dto.shared.SuccessResponse;
import az.medicine_tracker.service.IntakeStatusService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.security.Principal;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@PreAuthorize("hasAuthority('PATIENT')")
@RequestMapping("/api/v1/users/me/intakes")
public class IntakeStatusController {

    private final IntakeStatusService intakeStatusService;

    @GetMapping
    public ResponseEntity<SuccessResponse<Page<IntakeStatusResponseDto>>> getIntakeStatus(Pageable pageable, Principal principal){
        return ResponseEntity.ok(intakeStatusService.getMyIntakeHistory(principal.getName(), pageable));
    }

    @PatchMapping("/{intakeId}")
    public ResponseEntity<SuccessResponse<Void>> confirmIntake(@PathVariable UUID intakeId, Principal principal) {
        return ResponseEntity.ok(intakeStatusService.confirmIntake(principal.getName(), intakeId));
    }


}
