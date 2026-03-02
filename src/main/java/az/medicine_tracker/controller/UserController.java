package az.medicine_tracker.controller;

import az.medicine_tracker.model.dto.request.UserEmailUpdateRequestDto;
import az.medicine_tracker.model.dto.request.UserEmailVerificationRequestDto;
import az.medicine_tracker.model.dto.request.UserPasswordUpdateRequestDto;
import az.medicine_tracker.model.dto.request.UserProfileUpdateRequestDto;
import az.medicine_tracker.model.dto.response.AuthenticationResponseDto;
import az.medicine_tracker.model.dto.response.UserEmailUpdateResponseDto;
import az.medicine_tracker.model.dto.response.UserPasswordUpdateResponseDto;
import az.medicine_tracker.model.dto.response.UserResponseDto;
import az.medicine_tracker.model.dto.shared.SuccessResponse;
import az.medicine_tracker.service.UserService;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.security.Principal;

@RestController
@RequiredArgsConstructor
@PreAuthorize("hasAnyAuthority('PATIENT','CAREGIVER')")
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserService userService;

    @GetMapping("/me")
    public ResponseEntity<SuccessResponse<UserResponseDto>> getMyProfile(Principal principal) {
        return ResponseEntity.ok(userService.getMyProfile(principal.getName()));
    }

    @PutMapping("/me")
    public ResponseEntity<SuccessResponse<UserResponseDto>> editMyProfile(Principal principal, @Valid @RequestBody UserProfileUpdateRequestDto userProfileUpdateRequestDto) {
        return ResponseEntity.ok(userService.updateMyProfile(principal.getName(), userProfileUpdateRequestDto));
    }

    @RateLimiter(name = "auth-rate-limiter")
    @PutMapping("/password")
    public ResponseEntity<SuccessResponse<UserPasswordUpdateResponseDto>> updatePassword(Principal principal, @Valid @RequestBody UserPasswordUpdateRequestDto userPasswordUpdateRequestDto){
        return ResponseEntity.ok(userService.updateMyPassword(principal.getName(), userPasswordUpdateRequestDto));
    }

    @RateLimiter(name = "auth-rate-limiter")
    @PutMapping("/email")
    public ResponseEntity<SuccessResponse<Void>> changeMyEmail(Principal principal, @Valid @RequestBody UserEmailUpdateRequestDto userEmailUpdateRequestDto) {
        return ResponseEntity.ok(userService.changeMyEmail(principal.getName(), userEmailUpdateRequestDto));
    }

    @RateLimiter(name = "auth-rate-limiter")
    @PostMapping("/email/verify")
    public ResponseEntity<SuccessResponse<UserEmailUpdateResponseDto>> verifyMyEmail(Principal principal, @Valid @RequestBody UserEmailVerificationRequestDto userEmailVerificationRequestDto) {
        return ResponseEntity.ok(userService.verifyMyEmail(principal.getName(), userEmailVerificationRequestDto));
    }

    @PreAuthorize("hasAuthority('PATIENT')")
    @PostMapping("/role/caregiver")
    public ResponseEntity<SuccessResponse<AuthenticationResponseDto>> becomeCaregiver(Principal principal){
        return ResponseEntity.ok(userService.becomeCaregiver(principal.getName()));
    }
}
