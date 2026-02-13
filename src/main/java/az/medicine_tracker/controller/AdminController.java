package az.medicine_tracker.controller;

import az.medicine_tracker.model.dto.response.TaskResponseDto;
import az.medicine_tracker.model.dto.response.UserResponseDto;
import az.medicine_tracker.model.dto.shared.SuccessResponse;
import az.medicine_tracker.service.AdminService;
import az.medicine_tracker.utils.enums.UserRole;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.security.Principal;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/admin")
@PreAuthorize("hasAuthority('ADMIN')")
public class AdminController {

    private final AdminService adminService;

    @GetMapping("/tasks")
    public ResponseEntity<SuccessResponse<Page<TaskResponseDto>>> getTasks(Principal principal, Pageable pageable) {
        return ResponseEntity.ok(adminService.getTasks(principal.getName(), pageable));
    }

    @GetMapping("/users")
    public ResponseEntity<SuccessResponse<Page<UserResponseDto>>> getUsers(Pageable pageable) {
        return ResponseEntity.ok(adminService.getUsers(pageable));
    }

    @GetMapping("/patients")
    public ResponseEntity<SuccessResponse<Page<UserResponseDto>>> getPatients(Pageable pageable) {
        return ResponseEntity.ok(adminService.getUsersByRole(UserRole.PATIENT, pageable));
    }

    @GetMapping("/caregivers")
    public ResponseEntity<SuccessResponse<Page<UserResponseDto>>> getCaregivers(Pageable pageable) {
        return ResponseEntity.ok(adminService.getUsersByRole(UserRole.CAREGIVER, pageable));
    }
}
