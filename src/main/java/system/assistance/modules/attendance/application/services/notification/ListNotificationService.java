package system.assistance.modules.attendance.application.services.notification;

import org.springframework.stereotype.Service;
import system.assistance.modules.attendance.application.mapper.NotificationApplicationMapper;
import system.assistance.modules.attendance.application.ports.in.notification.ListNotificationUseCase;
import system.assistance.modules.attendance.application.ports.out.NotificationRepositoryPort;
import system.assistance.modules.attendance.domain.model.Notification;
import system.assistance.modules.attendance.infrastructure.in.web.dto.response.notification.NotificationResponse;

import java.util.List;

@Service
public class ListNotificationService implements ListNotificationUseCase {

    private final NotificationRepositoryPort notificationRepository;

    public ListNotificationService(NotificationRepositoryPort notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    @Override
    public List<NotificationResponse> findAll(Boolean read) {
        List<Notification> notifications = read == null? notificationRepository.findAll()
                : notificationRepository.findAllByRead(read);

        return notifications.stream()
                .map(NotificationApplicationMapper::toResponse)
                .toList();
    }
}
