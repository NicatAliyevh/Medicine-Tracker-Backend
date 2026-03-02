package az.medicine_tracker.repository;

import az.medicine_tracker.model.entity.UserEntity;
import az.medicine_tracker.utils.enums.UserRole;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<UserEntity, UUID> {
    Optional<UserEntity> findByEmail(String email);
    Page<UserEntity> findAllByUserRole(UserRole userRole, Pageable pageable);
    List<UserEntity> findAllByUserRole(UserRole userRole);
    Optional<UserEntity> findByEmailAndUserRole(String email, UserRole userRole);
    Boolean existsByEmail(String email);
    Page<UserEntity> findAllByCaregiver(UserEntity caregiver, Pageable pageable);
}
