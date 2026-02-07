package az.medicine_tracker.handler;

import az.medicine_tracker.handler.exception.InvalidUuidFormatException;
import az.medicine_tracker.handler.exception.ResourceNotFoundException;
import az.medicine_tracker.model.dto.shared.ErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.util.HtmlUtils;
import java.time.LocalDateTime;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleResourceNotFoundException(ResourceNotFoundException ex, HttpServletRequest request) {
        log.debug("Resource not found: {}", ex.getMessage());
        return buildErrorResponse(ex, HttpStatus.NOT_FOUND, request);
    }

    @ExceptionHandler(InvalidUuidFormatException.class)
    public ResponseEntity<ErrorResponse> handleInvalidUuidFormatException(InvalidUuidFormatException ex, HttpServletRequest request) {
        log.debug("Invalid uuid format: {}", ex.getMessage());
        return buildErrorResponse(ex, HttpStatus.BAD_REQUEST, request);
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
