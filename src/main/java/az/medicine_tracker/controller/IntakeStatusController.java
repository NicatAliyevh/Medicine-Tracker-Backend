package az.medicine_tracker.controller;

import az.medicine_tracker.model.dto.shared.SuccessResponse;
import az.medicine_tracker.service.IntakeStatusService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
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

    @PatchMapping("/{intakeId}")
    public ResponseEntity<SuccessResponse<Void>> confirmIntake(@PathVariable UUID intakeId, Principal principal) {
        return ResponseEntity.ok(intakeStatusService.confirmIntake(principal.getName(), intakeId));
    }
}
