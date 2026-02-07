package az.medicine_tracker.listener;

import az.medicine_tracker.model.event.NotificationEvent;
import az.medicine_tracker.service.EmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class NotificationEventListener {
    private final EmailService emailService;

    @EventListener
    public void  onNotification(NotificationEvent notification) {
        emailService.sendNotification(notification);
    }
}
