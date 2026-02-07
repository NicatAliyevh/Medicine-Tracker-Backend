package az.medicine_tracker.service;

import az.medicine_tracker.model.event.NotificationEvent;

public interface EmailService {
    void sendNotification(NotificationEvent notification);
}
