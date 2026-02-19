package az.medicine_tracker.service.impl;

import static az.medicine_tracker.utils.common.UuidUtils.parse;

import az.medicine_tracker.handler.exception.IllegalRequestException;
import az.medicine_tracker.handler.exception.ResourceNotFoundException;
import az.medicine_tracker.mapper.MedicineMapper;
import az.medicine_tracker.mapper.TaskMapper;
import az.medicine_tracker.mapper.UserMapper;
import az.medicine_tracker.model.dto.request.TaskRejectRequestDto;
import az.medicine_tracker.model.dto.response.MedicineAdditionRequestResponseDto;
import az.medicine_tracker.model.dto.response.MedicineResponseDto;
import az.medicine_tracker.model.dto.response.UserResponseDto;
import az.medicine_tracker.model.dto.shared.SuccessResponse;
import az.medicine_tracker.model.entity.MedicineEntity;
import az.medicine_tracker.model.entity.UserEntity;
import az.medicine_tracker.model.entity.task.MedicineAdditionRequestEntity;
import az.medicine_tracker.model.entity.task.TaskEntity;
import az.medicine_tracker.repository.MedicineRepository;
import az.medicine_tracker.repository.TaskRepository;
import az.medicine_tracker.repository.UserRepository;
import az.medicine_tracker.service.AdminService;
import az.medicine_tracker.utils.common.notification.NotificationSender;
import az.medicine_tracker.utils.common.RepositoryUtils;
import az.medicine_tracker.utils.enums.NotificationType;
import az.medicine_tracker.utils.enums.RequestStatus;
import az.medicine_tracker.utils.enums.UserRole;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService {

    private final RepositoryUtils repositoryUtils;
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final MedicineRepository medicineRepository;
    private final NotificationSender notificationSender;
    private final TaskMapper taskMapper;
    private final MedicineMapper medicineMapper;

    @Override
    @Transactional
    public SuccessResponse<Page<MedicineAdditionRequestResponseDto>> getTasks(String email, Pageable pageable) {
        UserEntity admin = repositoryUtils.getUserByEmailAndUserRole(email, UserRole.ADMIN);
        Page<TaskEntity> taskEntities = taskRepository.findAllByAssignedAdmin(admin, pageable);

        return SuccessResponse.of(taskEntities.map(taskMapper::toDto), "Tasks retrieved successfully");
    }

    @Override
    @Transactional
    public SuccessResponse<Void> approve(String email, String taskId) {
        MedicineAdditionRequestEntity medicineAdditionRequestEntity = getMedicineAdditionRequestEntity(email, taskId);

        if(medicineAdditionRequestEntity.getRequestStatus() != RequestStatus.PENDING) {
            throw new IllegalRequestException("The request is not pending!");
        }

        MedicineEntity medicineEntity = MedicineEntity.builder()
                .name(medicineAdditionRequestEntity.getMedicineName())
                .description(medicineAdditionRequestEntity.getDescription())
                .build();

        medicineAdditionRequestEntity.setRequestStatus(RequestStatus.APPROVED);
        taskRepository.save(medicineAdditionRequestEntity);
        medicineRepository.save(medicineEntity);

        Map<String, Object> data = Map.of(
                "userName", medicineAdditionRequestEntity.getCreatedBy().getName(),
                "medicineName", medicineAdditionRequestEntity.getMedicineName()
        );

        notificationSender.send(medicineAdditionRequestEntity.getCreatedBy().getEmail(), NotificationType.MEDICINE_APPROVED, data);

        return SuccessResponse.of("The request has been approved");
    }

    @Override
    @Transactional
    public SuccessResponse<Void> reject(String email, String taskId, TaskRejectRequestDto taskRejectRequestDto) {
        MedicineAdditionRequestEntity medicineAdditionRequestEntity = getMedicineAdditionRequestEntity(email, taskId);

        if(medicineAdditionRequestEntity.getRequestStatus() != RequestStatus.PENDING) {
            throw new IllegalRequestException("The request is not pending!");
        }

        medicineAdditionRequestEntity.setRequestStatus(RequestStatus.REJECTED);
        medicineAdditionRequestEntity.setRejectionReason(taskRejectRequestDto.getRejectionReason());
        taskRepository.save(medicineAdditionRequestEntity);

        Map<String, Object> data = Map.of(
                "userName", medicineAdditionRequestEntity.getCreatedBy().getName(),
                "medicineName", medicineAdditionRequestEntity.getMedicineName(),
                "rejectionReason", taskRejectRequestDto.getRejectionReason()
        );

        notificationSender.send(medicineAdditionRequestEntity.getCreatedBy().getEmail(), NotificationType.MEDICINE_REJECTED, data);

        return SuccessResponse.of("The request has been rejected");
    }

    @Override
    @Transactional
    public SuccessResponse<Page<UserResponseDto>> getUsers(Pageable pageable) {
        Page<UserEntity> users = userRepository.findAll(pageable);

        return SuccessResponse.of(users.map(userMapper::toDto), "Users retrieved successfully");
    }

    @Override
    @Transactional
    public SuccessResponse<Page<UserResponseDto>> getUsersByRole(UserRole userRole, Pageable pageable) {
       Page<UserEntity> users =  userRepository.findAllByUserRole(userRole, pageable);

       return SuccessResponse.of(users.map(userMapper::toDto), "Users retrieved successfully");
    }

    @Override
    @Transactional
    public SuccessResponse<Page<MedicineResponseDto>> getMedicines(Pageable pageable) {
        Page<MedicineEntity> medicines = medicineRepository.findAll(pageable);

        return SuccessResponse.of(medicines.map(medicineMapper::toDto), "Medicines retrieved successfully");

    }

    @Override
    @Transactional
    public SuccessResponse<Void> deleteMedicine(String medicineId) {
        MedicineEntity medicine = medicineRepository.findById(parse(medicineId)).orElseThrow(
                () -> new ResourceNotFoundException("Medicine not found")
        );
        medicineRepository.delete(medicine);

        return SuccessResponse.of("The medicine has been deleted successfully");
    }

    private MedicineAdditionRequestEntity getMedicineAdditionRequestEntity(String email, String taskId){
        UserEntity admin = repositoryUtils.getUserByEmailAndUserRole(email, UserRole.ADMIN);
        TaskEntity task = taskRepository.findByIdAndAssignedAdmin(parse(taskId), admin).orElseThrow(
                () -> new ResourceNotFoundException("Task not found")
        );

        if(!(task instanceof MedicineAdditionRequestEntity medicineAdditionRequestEntity)){
            throw new IllegalRequestException("Task is not a medicine addition request!");
        }

        return medicineAdditionRequestEntity;
    }
}
