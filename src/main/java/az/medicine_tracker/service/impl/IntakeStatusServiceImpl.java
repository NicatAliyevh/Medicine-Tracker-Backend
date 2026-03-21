package az.medicine_tracker.service.impl;

import az.medicine_tracker.handler.exception.ResourceNotFoundException;
import az.medicine_tracker.model.dto.shared.SuccessResponse;
import az.medicine_tracker.model.entity.IntakeStatusEntity;
import az.medicine_tracker.repository.IntakeStatusRepository;
import az.medicine_tracker.service.IntakeStatusService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class IntakeStatusServiceImpl implements IntakeStatusService {

    private final IntakeStatusRepository intakeStatusRepository;

    @Override
    @Transactional
    public SuccessResponse<Void> confirmIntake(String email, UUID intakeId) {
        IntakeStatusEntity intakeStatus = intakeStatusRepository.findByIdAndMedicationTime_MedicationSchedule_Patient_Email(intakeId, email)
                .orElseThrow(() -> new ResourceNotFoundException("Intake record not found"));

        intakeStatus.setTaken(true);
        intakeStatusRepository.save(intakeStatus);
        return SuccessResponse.of("Intake confirmed successfully");
    }
}
