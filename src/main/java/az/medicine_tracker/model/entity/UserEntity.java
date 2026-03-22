package az.medicine_tracker.model.entity;

import az.medicine_tracker.utils.enums.UserRole;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Entity
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@EntityListeners(AuditingEntityListener.class)
@Table(name = "users")
public class UserEntity {
    @Id
    @GeneratedValue
    UUID id;
    @Column(name = "name", nullable = false)
    String name;
    @Column(name = "email", unique = true,  nullable = false)
    String email;
    @Column(name = "password", nullable = false)
    String password;
    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    Instant createdAt;
    @LastModifiedDate
    @Column(name = "updated_at", nullable = false)
    Instant updatedAt;
    @Enumerated(EnumType.STRING)
    @Builder.Default
    @Column(name = "user_role", nullable = false)
    UserRole userRole = UserRole.PATIENT;
    @Column(name = "phone")
    String phone;
    @Column(name = "date_of_birth")
    LocalDate dateOfBirth;
    @Column(name = "password_changed_at")
    Instant passwordChangedAt;
    @Column(name = "email_changed_at")
    Instant emailChangedAt;
    @Column(name = "role_changed_at")
    Instant roleChangedAt;
    @Column(name = "time_zone")
    String timeZone;
    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL, orphanRemoval = true)
    List<MedicationScheduleEntity> medicationScheduleEntities;
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    List<NotificationEntity> notificationEntities;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "caregiver_id")
    UserEntity caregiver;
    @OneToMany(mappedBy = "caregiver")
    List<UserEntity> patients;
    @OneToMany(mappedBy = "patient")
    List<IntakeStatusEntity> intakeStatusEntities;
}
