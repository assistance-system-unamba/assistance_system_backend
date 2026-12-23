package system.assistance.modules.attendance.application.ports.out;

import system.assistance.modules.attendance.domain.model.Notification;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface NotificationRepositoryPort {
    Notification save(Notification notification);

    Optional<Notification> findById(UUID notificationId);

    List<Notification> findAll();

    List<Notification> findAllByRead(boolean read);

    boolean existsById(UUID notificationId);

}
