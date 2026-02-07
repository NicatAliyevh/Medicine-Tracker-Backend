package az.medicine_tracker.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "verification_tokens")
public class VerificationTokenEntity {
    @Id
    @GeneratedValue
    UUID id;
    @Column(name = "name", nullable = false)
    String name;
    @Column(name = "email", unique = true,  nullable = false)
    String email;
    @Column(name = "password", nullable = false)
    String password;
//    @Column(name = "phone")
//    String phone;
//    @Column(name = "date_of_birth")
//    LocalDate dateOfBirth;
    @Column(name = "expiry_date", nullable = false)
    LocalDateTime expiryDate;
    @Column(name = "token", nullable = false)
    String token;
}
