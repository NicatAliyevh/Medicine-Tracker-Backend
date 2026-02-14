package az.medicine_tracker.service.impl;

import az.medicine_tracker.model.dto.request.MedicationScheduleRequestDto;
import az.medicine_tracker.model.dto.shared.SuccessResponse;
import az.medicine_tracker.model.entity.MedicationScheduleEntity;
import az.medicine_tracker.model.entity.MedicationTimeEntity;
import az.medicine_tracker.model.entity.MedicineEntity;
import az.medicine_tracker.model.entity.UserEntity;
import az.medicine_tracker.repository.MedicationScheduleRepository;
import az.medicine_tracker.repository.MedicineRepository;
import az.medicine_tracker.service.MedicationScheduleService;
import az.medicine_tracker.utils.common.RepositoryUtils;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@RequiredArgsConstructor
@Service
public class MedicationScheduleServiceImpl implements MedicationScheduleService {

    private final RepositoryUtils repositoryUtils;
    private final MedicineRepository medicineRepository;
    private final MedicationScheduleRepository medicationScheduleRepository;

    @Override
    @Transactional
    public SuccessResponse<Void> createMedicationSchedule(String email, MedicationScheduleRequestDto medicationScheduleRequestDto) {
        UserEntity user =  repositoryUtils.getUserByEmail(email);
        MedicineEntity medicineEntity = medicineRepository.findById(medicationScheduleRequestDto.getMedicineId()).orElseThrow(
                () -> new IllegalArgumentException("Medicine not found")
        );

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

        return SuccessResponse.of("Medication schedule created successfully");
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
