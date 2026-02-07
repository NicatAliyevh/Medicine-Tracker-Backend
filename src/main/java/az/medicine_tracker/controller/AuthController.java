package az.medicine_tracker.controller;

import az.medicine_tracker.model.dto.request.AccountVerificationRequestDto;
import az.medicine_tracker.model.dto.request.RegistrationRequestDto;
import az.medicine_tracker.model.dto.response.AuthenticationResponseDto;
import az.medicine_tracker.model.dto.shared.SuccessResponse;
import az.medicine_tracker.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<SuccessResponse<Void>> register(@Valid @RequestBody RegistrationRequestDto registrationRequestDto) {
        return ResponseEntity.ok(authService.register(registrationRequestDto));
    }

    @PostMapping("/verify")
    public ResponseEntity<SuccessResponse<AuthenticationResponseDto>> verify(@Valid @RequestBody AccountVerificationRequestDto accountVerificationRequestDto){
        return ResponseEntity.ok(authService.verify(accountVerificationRequestDto));
    }

}
