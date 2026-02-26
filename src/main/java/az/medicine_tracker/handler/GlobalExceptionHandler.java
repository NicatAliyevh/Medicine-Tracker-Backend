package az.medicine_tracker.handler;

import az.medicine_tracker.handler.exception.EmailAlreadyExistsException;
import az.medicine_tracker.handler.exception.IllegalRequestException;
import az.medicine_tracker.handler.exception.InvalidCredentialsException;
import az.medicine_tracker.handler.exception.InvalidUuidFormatException;
import az.medicine_tracker.handler.exception.JwtInvalidException;
import az.medicine_tracker.handler.exception.ResourceNotFoundException;
import az.medicine_tracker.handler.exception.TimeZoneNotSetException;
import az.medicine_tracker.model.dto.shared.ErrorResponse;
import io.github.resilience4j.ratelimiter.RequestNotPermitted;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.util.HtmlUtils;
import org.springframework.security.access.AccessDeniedException;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleResourceNotFoundException(ResourceNotFoundException ex, HttpServletRequest request) {
        log.debug("Resource not found: {}", ex.getMessage());
        return buildErrorResponse(ex, HttpStatus.NOT_FOUND, request);
    }

    @ExceptionHandler(InvalidCredentialsException.class)
    public ResponseEntity<ErrorResponse> handleInvalidCredentialsException(InvalidCredentialsException ex, HttpServletRequest request) {
        log.debug("Invalid credentials exception: {}", ex.getMessage());
        return buildErrorResponse(ex, HttpStatus.UNAUTHORIZED, request);
    }

    @ExceptionHandler(RequestNotPermitted.class)
    public ResponseEntity<ErrorResponse> handleRequestNotPermitted(RequestNotPermitted ex, HttpServletRequest request) {
        log.debug("Rate limit exceeded: {}", ex.getMessage());
        String message = "Rate limit exceeded, please try again later.";
        return buildErrorResponse(new RuntimeException(message, ex), HttpStatus.TOO_MANY_REQUESTS, request);
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ErrorResponse> handleAccessDeniedException(AccessDeniedException ex, HttpServletRequest request) {
        log.debug("Access denied exception: {}", ex.getMessage());
        return buildErrorResponse(ex, HttpStatus.FORBIDDEN, request);
    }

    @ExceptionHandler({InvalidUuidFormatException.class, IllegalArgumentException.class, IllegalRequestException.class,
            TimeZoneNotSetException.class, EmailAlreadyExistsException.class, JwtInvalidException.class})
    public ResponseEntity<ErrorResponse> handleGeneralException(Exception ex, HttpServletRequest request) {
        log.debug("Invalid request: {}", ex.getMessage());
        return buildErrorResponse(ex, HttpStatus.BAD_REQUEST, request);
    }

    @ExceptionHandler(DateTimeParseException.class)
    public ResponseEntity<ErrorResponse> handleDateTimeParseException(DateTimeParseException ex, HttpServletRequest request) {
        log.debug("Invalid date time format: {}", ex.getMessage());
        String message = "Invalid date time format, please try again.";
        return buildErrorResponse(new RuntimeException(message, ex), HttpStatus.BAD_REQUEST, request);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationErrors(MethodArgumentNotValidException ex, HttpServletRequest request) {
        log.debug("Validation failed: {}", ex.getMessage());

        Map<String, String> errors = ex.getBindingResult().getFieldErrors().stream()
                .collect(Collectors.toMap(
                        FieldError::getField,
                        error -> HtmlUtils.htmlEscape(Objects.nonNull(error.getDefaultMessage())
                                ? error.getDefaultMessage()
                                : "Invalid value"),
                        (existing, replacement) -> existing
                ));

        ErrorResponse errorResponse = ErrorResponse.builder()
                .status(HttpStatus.BAD_REQUEST)
                .statusCode(HttpStatus.BAD_REQUEST.value())
                .timestamp(LocalDateTime.now())
                .message("Validation failed")
                .path(sanitizePath(request.getRequestURI()))
                .errors(errors)
                .build();

        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    private ResponseEntity<ErrorResponse> buildErrorResponse(Exception ex, HttpStatus status, HttpServletRequest request) {
        ErrorResponse errorResponse = ErrorResponse.builder()
                .status(status)
                .statusCode(status.value())
                .timestamp(LocalDateTime.now())
                .message(HtmlUtils.htmlEscape(ex.getMessage()))
                .path(sanitizePath(request.getRequestURI()))
                .build();
        return new ResponseEntity<>(errorResponse, status);
    }

    private String sanitizePath(String path) {
        return HtmlUtils.htmlEscape(path);
    }
}
