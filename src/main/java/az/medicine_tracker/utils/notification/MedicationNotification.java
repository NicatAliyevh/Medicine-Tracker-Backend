package az.medicine_tracker.utils.notification;

import az.medicine_tracker.model.entity.IntakeStatusEntity;
import az.medicine_tracker.model.entity.MedicationTimeEntity;
import az.medicine_tracker.model.entity.NotificationEntity;
import az.medicine_tracker.model.entity.UserEntity;
import az.medicine_tracker.repository.IntakeStatusRepository;
import az.medicine_tracker.repository.NotificationRepository;
import az.medicine_tracker.utils.common.RepositoryUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.quartz.JobDataMap;
import org.quartz.JobExecutionContext;
import org.springframework.scheduling.quartz.QuartzJobBean;
import org.springframework.stereotype.Component;
import java.time.LocalDate;

@Component
@Slf4j
@RequiredArgsConstructor
public class MedicationNotification extends QuartzJobBean {

    private final RepositoryUtils repositoryUtils;
    private final NotificationRepository notificationRepository;
    private final IntakeStatusRepository intakeStatusRepository;

    @Override
    protected void executeInternal(JobExecutionContext context) {

        JobDataMap data = context.getMergedJobDataMap();
        String patientId = data.getString("patientId");
        String medicineName = data.getString("medicineName");
        String dosage = data.getString("dosage");
        String medicationTimeId = data.getString("medicationTimeId");

        MedicationTimeEntity medicationTimeEntity = repositoryUtils.getMedicationTime(medicationTimeId);
        UserEntity user = repositoryUtils.getUserById(patientId);

        IntakeStatusEntity intakeStatusEntity = new IntakeStatusEntity();
        intakeStatusEntity.setMedicationTime(medicationTimeEntity);
        intakeStatusEntity.setScheduledDate(LocalDate.now());
        intakeStatusEntity.setTaken(Boolean.FALSE);
        intakeStatusEntity.setPatient(user);
        intakeStatusRepository.save(intakeStatusEntity);


        NotificationEntity notificationEntity = NotificationEntity.builder()
                .content("Time to get your " + medicineName + " in " + dosage + "mg. Did you take it?")
                .user(user)
                .build();

        notificationRepository.save(notificationEntity);
        log.debug("Notifying patient {} to take {} now!", patientId, medicineName);
    }
}