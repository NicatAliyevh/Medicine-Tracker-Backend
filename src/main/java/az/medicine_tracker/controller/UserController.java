package az.medicine_tracker.controller;

import az.medicine_tracker.model.dto.request.UserProfileUpdateRequestDto;
import az.medicine_tracker.model.dto.response.UserResponseDto;
import az.medicine_tracker.model.dto.shared.SuccessResponse;
import az.medicine_tracker.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.security.Principal;

@RestController
@RequiredArgsConstructor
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
}
