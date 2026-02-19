package az.medicine_tracker.service.impl;

import static az.medicine_tracker.utils.common.UuidUtils.parse;

import az.medicine_tracker.handler.exception.ResourceNotFoundException;
import az.medicine_tracker.handler.exception.TimeZoneNotSetException;
import az.medicine_tracker.model.dto.request.MedicationScheduleRequestDto;
import az.medicine_tracker.model.dto.response.MedicationScheduleResponseDto;
import az.medicine_tracker.model.dto.response.MedicineResponseDto;
import az.medicine_tracker.model.dto.shared.SuccessResponse;
import az.medicine_tracker.model.dto.shared.UserBriefDto;
import az.medicine_tracker.model.entity.MedicationScheduleEntity;
import az.medicine_tracker.model.entity.MedicationTimeEntity;
import az.medicine_tracker.model.entity.MedicineEntity;
import az.medicine_tracker.model.entity.UserEntity;
import az.medicine_tracker.repository.MedicationScheduleRepository;
import az.medicine_tracker.repository.MedicineRepository;
import az.medicine_tracker.service.MedicationScheduleService;
import az.medicine_tracker.utils.common.RepositoryUtils;
import az.medicine_tracker.utils.notification.ScheduleManager;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.quartz.SchedulerException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Objects;

@RequiredArgsConstructor
@Service
public class MedicationScheduleServiceImpl implements MedicationScheduleService {

    private final RepositoryUtils repositoryUtils;
    private final MedicineRepository medicineRepository;
    private final MedicationScheduleRepository medicationScheduleRepository;
    private final ScheduleManager scheduleManager;

    @Override
    @Transactional
    public SuccessResponse<Page<MedicationScheduleResponseDto>> getMedicationSchedules(String email, Pageable pageable) {
        UserEntity user = repositoryUtils.getUserByEmail(email);
        Page<MedicationScheduleEntity> medicationScheduleEntities = medicationScheduleRepository.findAllByPatient(user, pageable);

        return SuccessResponse.of(medicationScheduleEntities.map(this::toDto), "Medication schedules retrieved successfully");
    }

    @Override
    @Transactional
    public SuccessResponse<Void> createMedicationSchedule(String email, MedicationScheduleRequestDto medicationScheduleRequestDto) {
        UserEntity user =  repositoryUtils.getUserByEmail(email);
        MedicineEntity medicineEntity = medicineRepository.findById(medicationScheduleRequestDto.getMedicineId()).orElseThrow(
                () -> new IllegalArgumentException("Medicine not found")
        );

        if(!Objects.nonNull(user.getTimeZone())){
            throw new TimeZoneNotSetException("TimeZone has not been set yet!");
        }

        if(!medicationScheduleRequestDto.getStartDate().isBefore(medicationScheduleRequestDto.getEndDate())){
            throw new IllegalArgumentException("Start date must be after end date");
        }

        MedicationScheduleEntity medicationScheduleEntity = getMedicationScheduleEntity(medicationScheduleRequestDto, medicineEntity, user);

        List<MedicationTimeEntity> medicationTimeEntities = medicationScheduleRequestDto.getMedicationTimes().stream().map(
                time -> {
                    MedicationTimeEntity medicationTimeEntity = new MedicationTimeEntity();
                    medicationTimeEntity.setTime(time);
                    medicationTimeEntity.setMedicationSchedule(medicationScheduleEntity);
                    return medicationTimeEntity;
                }
        ).toList();

        medicationScheduleEntity.setMedicationTimeEntities(medicationTimeEntities);
        medicationScheduleRepository.save(medicationScheduleEntity);

        try {
            scheduleManager.createSchedule(medicationScheduleEntity);
        } catch (SchedulerException e) {
            throw new RuntimeException("Failed to schedule notifications", e);
        }

        return SuccessResponse.of("Medication schedule created successfully");
    }

    @Override
    @Transactional
    public SuccessResponse<Void> deleteMedicationSchedule(String email, String scheduleId) {
        UserEntity user =  repositoryUtils.getUserByEmail(email);
        MedicationScheduleEntity medicationScheduleEntity = medicationScheduleRepository.findByIdAndPatient(parse(scheduleId), user).orElseThrow(
                () -> new ResourceNotFoundException("Schedule not found")
        );

        medicationScheduleRepository.delete(medicationScheduleEntity);

        return SuccessResponse.of("Medication schedule deleted successfully");
    }

    private MedicationScheduleResponseDto toDto(MedicationScheduleEntity medicationScheduleEntity) {
        return MedicationScheduleResponseDto.builder()
                .id(medicationScheduleEntity.getId())
                .startDate(medicationScheduleEntity.getStartDate())
                .endDate(medicationScheduleEntity.getEndDate())
                .dosage(medicationScheduleEntity.getDosage())
                .instructions(medicationScheduleEntity.getInstructions())
                .patient(toUserBriefDto(medicationScheduleEntity))
                .medicine(toMedicineResponseDto(medicationScheduleEntity))
                .medicationTimes(medicationScheduleEntity.getMedicationTimeEntities().stream().map(MedicationTimeEntity::getTime).toList())
                .build();
    }

    private UserBriefDto toUserBriefDto(MedicationScheduleEntity medicationScheduleEntity) {
        return UserBriefDto.builder()
                .id(medicationScheduleEntity.getPatient().getId())
                .name(medicationScheduleEntity.getPatient().getName())
                .email(medicationScheduleEntity.getPatient().getEmail())
                .build();
    }

    private MedicineResponseDto toMedicineResponseDto(MedicationScheduleEntity medicationScheduleEntity) {
        return MedicineResponseDto.builder()
                .id(medicationScheduleEntity.getMedicine().getId())
                .name(medicationScheduleEntity.getMedicine().getName())
                .description(medicationScheduleEntity.getMedicine().getDescription())
                .build();
    }

    private MedicationScheduleEntity getMedicationScheduleEntity(MedicationScheduleRequestDto medicationScheduleRequestDto, MedicineEntity medicineEntity, UserEntity user) {
        MedicationScheduleEntity medicationScheduleEntity = new MedicationScheduleEntity();
        medicationScheduleEntity.setMedicine(medicineEntity);
        medicationScheduleEntity.setStartDate(medicationScheduleRequestDto.getStartDate());
        medicationScheduleEntity.setEndDate(medicationScheduleRequestDto.getEndDate());
        medicationScheduleEntity.setDosage(medicationScheduleRequestDto.getDosage());
        medicationScheduleEntity.setInstructions(medicationScheduleRequestDto.getInstructions());
        medicationScheduleEntity.setPatient(user);

        return medicationScheduleEntity;
    }
}
