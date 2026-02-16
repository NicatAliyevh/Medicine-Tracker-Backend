package az.medicine_tracker.mapper;

import az.medicine_tracker.model.dto.response.MedicineResponseDto;
import az.medicine_tracker.model.entity.MedicineEntity;
import org.springframework.stereotype.Component;

@Component
public class MedicineMapper {
    public MedicineResponseDto toDto(MedicineEntity medicineEntity) {
        return MedicineResponseDto.builder()
                .id(medicineEntity.getId())
                .name(medicineEntity.getName())
                .description(medicineEntity.getDescription())
                .build();
    }
}
