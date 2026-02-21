package az.medicine_tracker.service.impl;

import az.medicine_tracker.model.event.NotificationEvent;
import az.medicine_tracker.service.EmailService;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmailServiceImpl implements EmailService {

    private final JavaMailSender mailSender;
    private final TemplateEngine templateEngine;
    @Value("${spring.mail.username}")
    private String fromEmail;
    @Value("${application.frontend.base-url}")
    private String frontendBaseUrl;

    @Override
    public void sendNotification(NotificationEvent notificationEvent) {
        try {

            Map<String, Object> variables = new HashMap<>(notificationEvent.params());
            variables.put("frontendBaseUrl", frontendBaseUrl);

            if (variables.containsKey("token")) {
                variables.put("resetUrl", frontendBaseUrl + "/reset-password?token=" + variables.get("token"));
            }

            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            Context context = new Context();
            context.setVariables(variables);

            String htmlContent = templateEngine.process(notificationEvent.type().getTemplate(), context);

            helper.setFrom(fromEmail);
            helper.setTo(notificationEvent.to());
            helper.setSubject(notificationEvent.type().getSubject());
            helper.setText(htmlContent, true);

            log.info("Sending mail to {}", notificationEvent.to());

            mailSender.send(message);

        } catch (MessagingException e) {
            throw new IllegalStateException("Failed to send email", e);
        }
    }

}
