package system.assistance.modules.attendance.application.services.notification;

import org.springframework.stereotype.Service;
import system.assistance.modules.attendance.application.mapper.NotificationApplicationMapper;
import system.assistance.modules.attendance.application.ports.in.notification.CreateNotificationUseCase;
import system.assistance.modules.attendance.application.ports.out.AttendanceRepositoryPort;
import system.assistance.modules.attendance.application.ports.out.NotificationRepositoryPort;
import system.assistance.modules.attendance.domain.model.Notification;
import system.assistance.modules.attendance.infrastructure.in.web.dto.request.notification.CreateNotificationRequest;
import system.assistance.modules.attendance.infrastructure.in.web.dto.response.notification.NotificationResponse;
import system.assistance.modules.credential.domain.exceptions.ResourceNotFoundException;

import java.util.Locale;
import java.util.UUID;

@Service
public class CreateNotificationService implements CreateNotificationUseCase {

    private final NotificationRepositoryPort notificationRepository;
    private final AttendanceRepositoryPort attendanceRepository;

    public CreateNotificationService(
        NotificationRepositoryPort notificationRepository,
        AttendanceRepositoryPort attendanceRepository
    ) {
        this.notificationRepository = notificationRepository;
        this.attendanceRepository = attendanceRepository;
    }

    @Override
    public NotificationResponse create(CreateNotificationRequest request) {

        if(request.attendanceId() != null && !attendanceRepository.existByNotificationId(request.attendanceId())){
            throw new ResourceNotFoundException("El id de notificacion nose encuentra");
        }

        Notification notification = new Notification();
        notification.setId(UUID.randomUUID());
        notification.setTitle(request.title().trim());
        notification.setMessage(request.message().trim());
        notification.setType(request.type().trim().toUpperCase(Locale.ROOT));
        notification.setRead(false);
        notification.setAttendanceId(request.attendanceId());


        Notification saved = notificationRepository.save(notification);

        return NotificationApplicationMapper.toResponse(saved);
    }
}
