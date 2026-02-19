package az.medicine_tracker.service;

import az.medicine_tracker.model.dto.response.NotificationResponseDto;
import az.medicine_tracker.model.dto.shared.SuccessResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface NotificationService {
    SuccessResponse<Page<NotificationResponseDto>> getNotifications(String email, Pageable pageable);
    SuccessResponse<Void> deleteNotification(String email, String notificationId);
    SuccessResponse<Void> markNotificationAsRead(String email, String notificationId);
}
