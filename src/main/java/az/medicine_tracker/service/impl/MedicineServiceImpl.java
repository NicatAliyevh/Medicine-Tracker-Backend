package az.medicine_tracker.service.impl;

import az.medicine_tracker.model.dto.request.AddMedicineRequestDto;
import az.medicine_tracker.model.dto.response.MedicineResponseDto;
import az.medicine_tracker.model.dto.shared.SuccessResponse;
import az.medicine_tracker.model.entity.MedicineEntity;
import az.medicine_tracker.model.entity.UserEntity;
import az.medicine_tracker.model.entity.task.AddMedicineRequestEntity;
import az.medicine_tracker.repository.MedicineRepository;
import az.medicine_tracker.repository.TaskRepository;
import az.medicine_tracker.service.MedicineService;
import az.medicine_tracker.utils.common.AdminAssignmentHelper;
import az.medicine_tracker.utils.common.RepositoryUtils;
import az.medicine_tracker.utils.enums.RequestStatus;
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
    public SuccessResponse<Void> addMedicine(String email, AddMedicineRequestDto addMedicineRequestDto) {
        UserEntity user = repositoryUtils.getUserByEmail(email);
        UserEntity assignedAdmin = adminAssignmentHelper.assignRandomAdmin();

        AddMedicineRequestEntity addMedicineRequestEntity = new AddMedicineRequestEntity();
        addMedicineRequestEntity.setMedicineName(addMedicineRequestDto.getName());
        addMedicineRequestEntity.setDescription(addMedicineRequestDto.getDescription());
        addMedicineRequestEntity.setRequestStatus(RequestStatus.PENDING);
        addMedicineRequestEntity.setAssignedAdmin(assignedAdmin);
        addMedicineRequestEntity.setCreatedBy(user);

        taskRepository.save(addMedicineRequestEntity);

        return SuccessResponse.of("Your request has been submitted and assigned to an admin for review.");
    }

    @Override
    @Transactional
    public SuccessResponse<Page<MedicineResponseDto>> getMedicines(Pageable pageable) {
        Page<MedicineEntity> medicines = medicineRepository.findAll(pageable);

        return SuccessResponse.of(medicines.map(this::toDto), "Medicines retrieved successfully");
    }

    private MedicineResponseDto toDto(MedicineEntity medicineEntity) {
        System.out.println("converting to dto");
        return MedicineResponseDto.builder()
                .name(medicineEntity.getName())
                .description(medicineEntity.getDescription())
                .build();
    }
}
