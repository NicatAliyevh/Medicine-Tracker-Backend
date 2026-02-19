package az.medicine_tracker.utils.common.notification;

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
    private static final ZoneId BAKU_ZONE = ZoneId.of("Asia/Baku");
    private static final TimeZone BAKU_TIMEZONE = TimeZone.getTimeZone(BAKU_ZONE);

    public void createSchedule(MedicationScheduleEntity entity) throws SchedulerException {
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
                    .build();

            Date startDate = Date.from(entity.getStartDate()
                    .atStartOfDay(BAKU_ZONE).toInstant());
            Date endDate = Date.from(entity.getEndDate()
                    .atTime(LocalTime.MAX).atZone(BAKU_ZONE).toInstant());

            Trigger trigger = TriggerBuilder.newTrigger()
                    .withIdentity(identityId, "medication-triggers")
                    .startAt(startDate)
                    .endAt(endDate)
                    .withSchedule(CronScheduleBuilder.dailyAtHourAndMinute(
                                    timeSlot.getTime().getHour(),
                                    timeSlot.getTime().getMinute())
                            .inTimeZone(BAKU_TIMEZONE) // Forces Baku time logic
                            .withMisfireHandlingInstructionFireAndProceed())
                    .build();

            scheduler.scheduleJob(jobDetail, trigger);
        }
    }
}