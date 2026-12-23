package system.assistance.modules.attendance.application.ports.out;

import java.util.Set;
import java.util.UUID;

public interface NotificationUserRepositoryPort {
    void sendUsers(UUID notificationId, Set<UUID> userIds);

    Set<UUID> findUserIdsByNotificationId(UUID notificationId);
}
