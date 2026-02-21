package az.medicine_tracker.controller;

import az.medicine_tracker.model.dto.request.AccountVerificationRequestDto;
import az.medicine_tracker.model.dto.request.ForgotPasswordRequestDto;
import az.medicine_tracker.model.dto.request.LoginRequestDto;
import az.medicine_tracker.model.dto.request.RefreshTokenRequestDto;
import az.medicine_tracker.model.dto.request.RegistrationRequestDto;
import az.medicine_tracker.model.dto.request.ResetPasswordRequestDto;
import az.medicine_tracker.model.dto.response.AuthenticationResponseDto;
import az.medicine_tracker.model.dto.shared.SuccessResponse;
import az.medicine_tracker.service.AuthService;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @RateLimiter(name = "auth-rate-limiter")
    @PostMapping("/register")
    public ResponseEntity<SuccessResponse<Void>> register(@Valid @RequestBody RegistrationRequestDto registrationRequestDto) {
        return ResponseEntity.ok(authService.register(registrationRequestDto));
    }

    @RateLimiter(name = "auth-rate-limiter")
    @PostMapping("/verify")
    public ResponseEntity<SuccessResponse<AuthenticationResponseDto>> verify(@Valid @RequestBody AccountVerificationRequestDto accountVerificationRequestDto){
        return ResponseEntity.ok(authService.verify(accountVerificationRequestDto));
    }

    @RateLimiter(name = "auth-rate-limiter")
    @PostMapping("/login")
    public ResponseEntity<SuccessResponse<AuthenticationResponseDto>> login(@Valid @RequestBody LoginRequestDto loginRequestDto){
        return ResponseEntity.ok(authService.login(loginRequestDto));
    }

    @RateLimiter(name = "auth-rate-limiter")
    @PostMapping("/forgot-password")
    public ResponseEntity<SuccessResponse<Void>> forgotPassword(@Valid @RequestBody ForgotPasswordRequestDto forgotPasswordRequestDto) {
        return ResponseEntity.ok(authService.forgotPassword(forgotPasswordRequestDto));
    }

    @RateLimiter(name = "auth-rate-limiter")
    @PostMapping("/reset-password")
    public ResponseEntity<SuccessResponse<Void>> resetPassword(@Valid @RequestBody ResetPasswordRequestDto resetPasswordRequestDto) {
        return ResponseEntity.ok(authService.resetPassword(resetPasswordRequestDto));
    }

    @RateLimiter(name = "auth-rate-limiter")
    @PostMapping("/refresh-token")
    public ResponseEntity<SuccessResponse<AuthenticationResponseDto>> refreshToken(@Valid @RequestBody RefreshTokenRequestDto refreshTokenRequestDto) {
        return ResponseEntity.ok(authService.refreshToken(refreshTokenRequestDto));
    }

}
