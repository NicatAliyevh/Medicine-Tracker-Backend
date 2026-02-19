package az.medicine_tracker.service.impl;

import static az.medicine_tracker.utils.common.UuidUtils.parse;

import az.medicine_tracker.handler.exception.ResourceNotFoundException;
import az.medicine_tracker.model.dto.response.NotificationResponseDto;
import az.medicine_tracker.model.dto.shared.SuccessResponse;
import az.medicine_tracker.model.entity.NotificationEntity;
import az.medicine_tracker.model.entity.UserEntity;
import az.medicine_tracker.repository.NotificationRepository;
import az.medicine_tracker.service.NotificationService;
import az.medicine_tracker.utils.common.RepositoryUtils;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {

    private final RepositoryUtils repositoryUtils;
    private final NotificationRepository notificationRepository;

    @Override
    @Transactional
    public SuccessResponse<Page<NotificationResponseDto>> getNotifications(String email, Pageable pageable) {
        UserEntity user = repositoryUtils.getUserByEmail(email);
        Page<NotificationEntity> notificationEntities = notificationRepository.findAllByUser(user, pageable);

        return SuccessResponse.of(notificationEntities.map(this::toDto), "Notifications retrieved successfully");
    }

    @Override
    @Transactional
    public SuccessResponse<Void> deleteNotification(String email, String notificationId) {
        UserEntity user = repositoryUtils.getUserByEmail(email);
        NotificationEntity notificationEntity = notificationRepository.findByIdAndUser(parse(notificationId), user).orElseThrow(
                () -> new ResourceNotFoundException("Notification not found")
        );

        notificationRepository.delete(notificationEntity);

        return SuccessResponse.of("Notification deleted successfully");
    }

    @Override
    @Transactional
    public SuccessResponse<Void> markNotificationAsRead(String email, String notificationId) {
        UserEntity user = repositoryUtils.getUserByEmail(email);
        NotificationEntity notificationEntity = notificationRepository.findByIdAndUser(parse(notificationId), user).orElseThrow(
                () -> new ResourceNotFoundException("Notification not found")
        );

        notificationEntity.setIsRead(Boolean.TRUE);
        notificationRepository.save(notificationEntity);

        return SuccessResponse.of("Notification marked as read successfully");
    }

    private NotificationResponseDto toDto(NotificationEntity notificationEntity) {
        return NotificationResponseDto.builder()
                .id(notificationEntity.getId())
                .content(notificationEntity.getContent())
                .createdAt(notificationEntity.getCreatedAt())
                .isRead(notificationEntity.getIsRead())
                .build();
    }
}
