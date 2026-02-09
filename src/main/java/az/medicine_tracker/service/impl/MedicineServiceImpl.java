package az.medicine_tracker.service.impl;

import az.medicine_tracker.model.dto.request.AddMedicineRequestDto;
import az.medicine_tracker.model.dto.response.MedicineResponseDto;
import az.medicine_tracker.model.dto.shared.SuccessResponse;
import az.medicine_tracker.model.entity.MedicineEntity;
import az.medicine_tracker.repository.MedicineRepository;
import az.medicine_tracker.service.MedicineService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class MedicineServiceImpl implements MedicineService {

    private final MedicineRepository medicineRepository;

    @Override
    public SuccessResponse<Void> addMedicine(AddMedicineRequestDto addMedicineRequestDto) {
        MedicineEntity medicineEntity = new MedicineEntity();
        medicineEntity.setName(addMedicineRequestDto.getName());
        medicineEntity.setDescription(addMedicineRequestDto.getDescription());

        medicineRepository.save(medicineEntity);
        return SuccessResponse.of("Medicine added successfully");
    }

    @Override
    public SuccessResponse<Page<MedicineResponseDto>> getMedicines(Pageable pageable) {
        Page<MedicineEntity> medicines = medicineRepository.findAll(pageable);

        return SuccessResponse.of(medicines.map(this::toDto), "Medicines retrieved successfully");
    }

    private MedicineResponseDto toDto(MedicineEntity medicineEntity) {
        return MedicineResponseDto.builder()
                .name(medicineEntity.getName())
                .description(medicineEntity.getDescription())
                .build();
    }
}
