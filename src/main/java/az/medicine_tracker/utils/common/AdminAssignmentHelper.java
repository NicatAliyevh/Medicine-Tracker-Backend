package az.medicine_tracker.utils.common;

import az.medicine_tracker.handler.exception.ResourceNotFoundException;
import az.medicine_tracker.model.entity.UserEntity;
import az.medicine_tracker.repository.UserRepository;
import az.medicine_tracker.utils.enums.UserRole;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@Component
@RequiredArgsConstructor
public class AdminAssignmentHelper {
    private final UserRepository userRepository;

    public UserEntity assignRandomAdmin(){
        List<UserEntity> admins = userRepository.findAllByUserRole(UserRole.ADMIN);

        if(admins.isEmpty()){
            throw new ResourceNotFoundException("No admins available");
        }

        return admins.get(ThreadLocalRandom.current().nextInt(admins.size()));
    }
}
