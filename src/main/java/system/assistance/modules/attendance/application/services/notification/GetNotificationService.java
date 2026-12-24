package system.assistance.modules.attendance.application.services.notification;

import org.springframework.stereotype.Service;
import system.assistance.modules.attendance.application.mapper.NotificationApplicationMapper;
import system.assistance.modules.attendance.application.ports.in.notification.GetNotificationUseCase;
import system.assistance.modules.attendance.application.ports.out.NotificationRepositoryPort;
import system.assistance.modules.attendance.domain.model.Notification;
import system.assistance.modules.attendance.infrastructure.in.web.dto.response.notification.NotificationResponse;
import system.assistance.modules.credential.domain.exceptions.ResourceNotFoundException;

import java.util.UUID;

@Service
public class GetNotificationService implements GetNotificationUseCase {

    private final NotificationRepositoryPort notificationRepository;

    public GetNotificationService(NotificationRepositoryPort notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    @Override
    public NotificationResponse getById(UUID notificationId) {

        Notification notification = notificationRepository.findById(
            notificationId
        ).orElseThrow(
            () -> new ResourceNotFoundException("La notificación no existe")
        );

        return NotificationApplicationMapper.toResponse(notification);
    }
}
