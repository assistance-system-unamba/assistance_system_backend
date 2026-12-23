package system.assistance.modules.attendance.infrastructure.out.persistence.adapter;

import org.springframework.stereotype.Repository;
import system.assistance.modules.attendance.application.ports.out.NotificationUserRepositoryPort;
import system.assistance.modules.attendance.infrastructure.out.persistence.entity.NotificationUserEntity;
import system.assistance.modules.attendance.infrastructure.out.persistence.repository.NotificationUserJpaRepository;

import java.util.List;
import java.util.Set;
import java.util.UUID;

@Repository
public class NotificationUserPersistenceAdapter implements NotificationUserRepositoryPort {

    private final NotificationUserJpaRepository notificationUserJpa;

    public NotificationUserPersistenceAdapter(
        NotificationUserJpaRepository notificationUserJpa
    ) {
        this.notificationUserJpa = notificationUserJpa;
    }

    @Override
    public void sendUsers(UUID notificationId, Set<UUID> userIds) {
        List<NotificationUserEntity> notificationUserEntities = userIds.stream().map(
            userId -> {
                NotificationUserEntity notificationUserEntity = new NotificationUserEntity();
                notificationUserEntity.setId(UUID.randomUUID());
                notificationUserEntity.setUserId(userId);
                notificationUserEntity.setNotificationId(notificationId);
                return notificationUserEntity;
            }
        ).toList();

        notificationUserJpa.saveAll(notificationUserEntities);
    }

    @Override
    public Set<UUID> findUserIdsByNotificationId(UUID notificationId) {
        return notificationUserJpa.findUserIdsByNotificationId(notificationId);
    }
}
