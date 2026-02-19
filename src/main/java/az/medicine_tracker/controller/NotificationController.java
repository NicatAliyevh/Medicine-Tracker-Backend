package az.medicine_tracker.controller;

import az.medicine_tracker.model.dto.response.NotificationResponseDto;
import az.medicine_tracker.model.dto.shared.SuccessResponse;
import az.medicine_tracker.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.security.Principal;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/notifications")
public class NotificationController {

    private final NotificationService notificationService;

    @GetMapping
    public ResponseEntity<SuccessResponse<Page<NotificationResponseDto>>> getNotifications(Principal principal, Pageable pageable) {
        return ResponseEntity.ok(notificationService.getNotifications(principal.getName(), pageable));
    }

    @DeleteMapping("/{notificationId}")
    public ResponseEntity<SuccessResponse<Void>> deleteNotification(Principal principal, @PathVariable String notificationId) {
        return ResponseEntity.ok(notificationService.deleteNotification(principal.getName(), notificationId));
    }

    @PutMapping("/read/{notificationId}")
    public ResponseEntity<SuccessResponse<Void>> markNotificationAsRead(Principal principal, @PathVariable String notificationId) {
        return ResponseEntity.ok(notificationService.markNotificationAsRead(principal.getName(), notificationId));
    }
}
