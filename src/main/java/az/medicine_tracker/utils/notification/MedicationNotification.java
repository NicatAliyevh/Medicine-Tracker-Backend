package az.medicine_tracker.utils.notification;

import az.medicine_tracker.model.entity.UserEntity;
import az.medicine_tracker.utils.common.RepositoryUtils;
import az.medicine_tracker.utils.enums.NotificationType;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.quartz.JobDataMap;
import org.quartz.JobExecutionContext;
import org.springframework.scheduling.quartz.QuartzJobBean;
import org.springframework.stereotype.Component;
import java.util.Map;

@Component
@Slf4j
@RequiredArgsConstructor
public class MedicationNotification extends QuartzJobBean {

    private final NotificationSender notificationSender;
    private final RepositoryUtils repositoryUtils;

    @Override
    protected void executeInternal(JobExecutionContext context) {

        JobDataMap data = context.getMergedJobDataMap();
        String patientId = data.getString("patientId");
        String medicineName = data.getString("medicineName");
        String dosage = data.getString("dosage");
        UserEntity user = repositoryUtils.getUserById(patientId);

        Map<String, Object> notification_data = Map.of(
                "userName",user.getName(),
                "medicineName",medicineName,
                "dosage",dosage
        );

        notificationSender.send(user.getEmail(), NotificationType.MEDICINE_TIME, notification_data);
        log.debug("Notifying patient {} to take {} now!", patientId, medicineName);
    }
}