package az.medicine_tracker.service.impl;

import az.medicine_tracker.model.dto.request.MedicineAdditionRequestDto;
import az.medicine_tracker.model.dto.response.MedicineResponseDto;
import az.medicine_tracker.model.dto.shared.SuccessResponse;
import az.medicine_tracker.model.entity.MedicineEntity;
import az.medicine_tracker.model.entity.UserEntity;
import az.medicine_tracker.model.entity.task.MedicineAdditionRequestEntity;
import az.medicine_tracker.repository.MedicineRepository;
import az.medicine_tracker.repository.TaskRepository;
import az.medicine_tracker.service.MedicineService;
import az.medicine_tracker.utils.common.AdminAssignmentHelper;
import az.medicine_tracker.utils.common.RepositoryUtils;
import az.medicine_tracker.utils.enums.RequestStatus;
import az.medicine_tracker.utils.enums.UserRole;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class MedicineServiceImpl implements MedicineService {

    private final MedicineRepository medicineRepository;
    private final TaskRepository taskRepository;
    private final AdminAssignmentHelper adminAssignmentHelper;
    private final RepositoryUtils repositoryUtils;

    @Override
    @Transactional
    public SuccessResponse<Void> addMedicine(String email, MedicineAdditionRequestDto medicineAdditionRequestDto) {
        UserEntity user = repositoryUtils.getUserByEmail(email);

        if(user.getUserRole() == UserRole.ADMIN){
            MedicineEntity medicineEntity = new MedicineEntity();
            medicineEntity.setName(medicineAdditionRequestDto.getName());
            medicineEntity.setDescription(medicineAdditionRequestDto.getDescription());
            medicineRepository.save(medicineEntity);

            return SuccessResponse.of("Medicine added successfully");
        }

        UserEntity assignedAdmin = adminAssignmentHelper.assignRandomAdmin();
        MedicineAdditionRequestEntity medicineAdditionRequestEntity = getMedicineRequestEntity(medicineAdditionRequestDto, assignedAdmin, user);

        taskRepository.save(medicineAdditionRequestEntity);

        return SuccessResponse.of("Your request has been submitted and assigned to an admin for review.");
    }

    @Override
    @Transactional
    public SuccessResponse<Page<MedicineResponseDto>> getMedicines(Pageable pageable) {
        Page<MedicineEntity> medicines = medicineRepository.findAll(pageable);

        return SuccessResponse.of(medicines.map(this::toDto), "Medicines retrieved successfully");
    }

    private MedicineAdditionRequestEntity getMedicineRequestEntity(MedicineAdditionRequestDto medicineAdditionRequestDto, UserEntity assignedAdmin, UserEntity user) {
        MedicineAdditionRequestEntity medicineAdditionRequestEntity = new MedicineAdditionRequestEntity();
        medicineAdditionRequestEntity.setMedicineName(medicineAdditionRequestDto.getName());
        medicineAdditionRequestEntity.setDescription(medicineAdditionRequestDto.getDescription());
        medicineAdditionRequestEntity.setRequestStatus(RequestStatus.PENDING);
        medicineAdditionRequestEntity.setAssignedAdmin(assignedAdmin);
        medicineAdditionRequestEntity.setCreatedBy(user);

        return medicineAdditionRequestEntity;
    }

    private MedicineResponseDto toDto(MedicineEntity medicineEntity) {
        return MedicineResponseDto.builder()
                .id(medicineEntity.getId())
                .name(medicineEntity.getName())
                .description(medicineEntity.getDescription())
                .build();
    }
}
