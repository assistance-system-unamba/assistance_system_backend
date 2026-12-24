package system.assistance.modules.attendance.application.services.notification;

import org.springframework.stereotype.Service;
import system.assistance.modules.attendance.application.ports.in.notification.SendNotificationUseCase;
import system.assistance.modules.attendance.application.ports.out.NotificationRepositoryPort;
import system.assistance.modules.attendance.application.ports.out.NotificationUserRepositoryPort;
import system.assistance.modules.attendance.infrastructure.in.web.dto.request.notification.SendNotificationRequest;
import system.assistance.modules.attendance.infrastructure.in.web.dto.response.notification.AssignNotificationResponse;
import system.assistance.modules.credential.application.ports.out.UserRepositoryPort;
import system.assistance.modules.credential.domain.exceptions.ResourceNotFoundException;

import java.util.*;

@Service
public class SendNotificationService implements SendNotificationUseCase {

    private final NotificationRepositoryPort notificationRepository;
    private final UserRepositoryPort userRepository;
    private final NotificationUserRepositoryPort notificationUserRepository;

    public SendNotificationService(
        NotificationRepositoryPort notificationRepository,
        UserRepositoryPort userRepository,
        NotificationUserRepositoryPort notificationUserRepository
    ) {
        this.notificationRepository = notificationRepository;
        this.userRepository = userRepository;
        this.notificationUserRepository = notificationUserRepository;
    }

    @Override
    public AssignNotificationResponse send(UUID notificationId, SendNotificationRequest request) {
        if(!notificationRepository.existsById(notificationId)){
            throw new ResourceNotFoundException("Notificacion no encontrada con el id");
        }

        Set<UUID> assignedUserIds = notificationUserRepository.findUserIdsByNotificationId(notificationId);

        Set<UUID> notifiedUserIds = new HashSet<>();
        List<Map<String, String>> failedRecipients = new ArrayList<>();

        for(UUID userId: request.userIds()){
            if(!userRepository.existById(userId)){
                failedRecipients.add(Map.of(
                    "UserId", userId.toString(),
                    "reason", "El usuario no existe"
                ));
                continue;
            }

            if(assignedUserIds.contains(userId)){
                failedRecipients.add(Map.of(
                        "UserId", userId.toString(),
                        "reason", "El usuario ya fue notificado"
                ));
                continue;
            }

            notifiedUserIds.add(userId);
        }

        if(!notifiedUserIds.isEmpty()){
            notificationUserRepository.sendUsers(notificationId, notifiedUserIds);
        }

        return new AssignNotificationResponse(
            notificationId,
            List.copyOf(notifiedUserIds),
            failedRecipients
        );
    }
}
