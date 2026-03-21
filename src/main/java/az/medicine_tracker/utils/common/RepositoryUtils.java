package az.medicine_tracker.utils.common;

import static az.medicine_tracker.utils.common.UuidUtils.parse;

import az.medicine_tracker.handler.exception.ResourceNotFoundException;
import az.medicine_tracker.model.entity.MedicationTimeEntity;
import az.medicine_tracker.model.entity.UserEntity;
import az.medicine_tracker.repository.MedicationTimeRepository;
import az.medicine_tracker.repository.UserRepository;
import az.medicine_tracker.utils.enums.UserRole;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RepositoryUtils {
    private final UserRepository userRepository;
    private final MedicationTimeRepository medicationTimeRepository;

    public UserEntity getUserByEmail(String email) {
        return userRepository.findByEmail(email).orElseThrow(
                () -> new ResourceNotFoundException("User not found")
        );
    }

    public UserEntity getUserByEmailAndUserRole(String email, UserRole role) {
        return userRepository.findByEmailAndUserRole(email, role).orElseThrow(
                () -> new ResourceNotFoundException("User not found")
        );
    }

    public UserEntity getUserById(String id){
        return userRepository.findById(parse(id)).orElseThrow(
                () -> new ResourceNotFoundException("User not found")
        );
    }

    public MedicationTimeEntity getMedicationTime(String id){
        return medicationTimeRepository.findById(parse(id)).orElseThrow(
                () -> new ResourceNotFoundException("Medication time not found")
        );
    }
}
