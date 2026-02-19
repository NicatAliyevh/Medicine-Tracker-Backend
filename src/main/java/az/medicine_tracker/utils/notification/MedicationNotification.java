package az.medicine_tracker.utils.notification;

import az.medicine_tracker.model.entity.NotificationEntity;
import az.medicine_tracker.model.entity.UserEntity;
import az.medicine_tracker.repository.NotificationRepository;
import az.medicine_tracker.utils.common.RepositoryUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.quartz.JobDataMap;
import org.quartz.JobExecutionContext;
import org.springframework.scheduling.quartz.QuartzJobBean;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@RequiredArgsConstructor
public class MedicationNotification extends QuartzJobBean {

    private final RepositoryUtils repositoryUtils;
    private final NotificationRepository notificationRepository;

    @Override
    protected void executeInternal(JobExecutionContext context) {

        JobDataMap data = context.getMergedJobDataMap();
        String patientId = data.getString("patientId");
        String medicineName = data.getString("medicineName");
        String dosage = data.getString("dosage");
        UserEntity user = repositoryUtils.getUserById(patientId);

        NotificationEntity notificationEntity = NotificationEntity.builder()
                .content("Time to get your " + medicineName + " in " + dosage + "mg")
                .user(user)
                .build();

        notificationRepository.save(notificationEntity);
        log.debug("Notifying patient {} to take {} now!", patientId, medicineName);
    }
}