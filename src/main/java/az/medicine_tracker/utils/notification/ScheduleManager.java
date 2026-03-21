package az.medicine_tracker.utils.notification;

import az.medicine_tracker.model.entity.MedicationScheduleEntity;
import az.medicine_tracker.model.entity.MedicationTimeEntity;
import lombok.RequiredArgsConstructor;
import org.quartz.CronScheduleBuilder;
import org.quartz.JobBuilder;
import org.quartz.JobDetail;
import org.quartz.JobKey;
import org.quartz.Scheduler;
import org.quartz.SchedulerException;
import org.quartz.Trigger;
import org.quartz.TriggerBuilder;
import org.springframework.stereotype.Service;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.TimeZone;

@Service
@RequiredArgsConstructor
public class ScheduleManager {

    private final Scheduler scheduler;

    public void createSchedule(MedicationScheduleEntity entity) throws SchedulerException {

        ZoneId USER_ZONE = ZoneId.of(entity.getPatient().getTimeZone());
        TimeZone USER_TIMEZONE = TimeZone.getTimeZone(USER_ZONE);

        for (MedicationTimeEntity timeSlot : entity.getMedicationTimeEntities()) {

            String identityId = timeSlot.getId().toString();
            JobKey jobKey = new JobKey(identityId, "medication-jobs");

            if (scheduler.checkExists(jobKey)) {
                scheduler.deleteJob(jobKey);
            }

            JobDetail jobDetail = JobBuilder.newJob(MedicationNotification.class)
                    .withIdentity(jobKey)
                    .usingJobData("patientId", entity.getPatient().getId().toString())
                    .usingJobData("medicineName", entity.getMedicine().getName())
                    .usingJobData("dosage", entity.getDosage().toString())
                    .usingJobData("medicationTimeId", timeSlot.getId().toString())
                    .build();

            Date startDate = Date.from(entity.getStartDate()
                    .atStartOfDay(USER_ZONE).toInstant());
            Date endDate = Date.from(entity.getEndDate()
                    .atTime(LocalTime.MAX).atZone(USER_ZONE).toInstant());

            Trigger trigger = TriggerBuilder.newTrigger()
                    .withIdentity(identityId, "medication-triggers")
                    .startAt(startDate)
                    .endAt(endDate)
                    .withSchedule(CronScheduleBuilder.dailyAtHourAndMinute(
                                    timeSlot.getTime().getHour(),
                                    timeSlot.getTime().getMinute())
                            .inTimeZone(USER_TIMEZONE)
                            .withMisfireHandlingInstructionFireAndProceed())
                    .build();

            scheduler.scheduleJob(jobDetail, trigger);
        }
    }
}