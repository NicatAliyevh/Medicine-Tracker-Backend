package az.medicine_tracker.utils.common.notification;

import az.medicine_tracker.model.event.NotificationEvent;
import az.medicine_tracker.utils.enums.NotificationType;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class NotificationSender {

    private final ApplicationEventPublisher applicationEventPublisher;

    public void send(String email, NotificationType notificationType, Map<String, Object> data){
        applicationEventPublisher.publishEvent(new NotificationEvent(
                email,
                notificationType,
                data
        ));
    }
}
