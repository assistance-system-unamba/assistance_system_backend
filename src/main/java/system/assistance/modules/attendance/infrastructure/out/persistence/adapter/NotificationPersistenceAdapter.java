package system.assistance.modules.attendance.infrastructure.out.persistence.adapter;

import org.springframework.stereotype.Repository;
import system.assistance.modules.attendance.application.ports.out.NotificationRepositoryPort;
import system.assistance.modules.attendance.domain.model.Notification;
import system.assistance.modules.attendance.infrastructure.out.persistence.entity.NotificationEntity;
import system.assistance.modules.attendance.infrastructure.out.persistence.mapper.NotificationPersistenceMapper;
import system.assistance.modules.attendance.infrastructure.out.persistence.repository.NotificationJpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class NotificationPersistenceAdapter implements NotificationRepositoryPort {

    private final NotificationJpaRepository notificationJpa;

    public NotificationPersistenceAdapter(
        NotificationJpaRepository notificationJpa
    ) {
        this.notificationJpa = notificationJpa;
    }

    @Override
    public Notification save(Notification notification) {
        NotificationEntity entity = NotificationPersistenceMapper.toEntity(notification);

        return NotificationPersistenceMapper.toDomain(
                notificationJpa.save(entity)
        );
    }

    @Override
    public Optional<Notification> findById(UUID notificationId) {
        return notificationJpa.findById(notificationId).map(
            NotificationPersistenceMapper::toDomain
        );
    }

    @Override
    public List<Notification> findAll() {
        return notificationJpa.findAll().stream().map(
            NotificationPersistenceMapper::toDomain
        ).toList();
    }

    @Override
    public List<Notification> findAllByRead(boolean read) {
        return notificationJpa.findAllByReadOrderByCreatedAtDesc(read).stream().map(
            NotificationPersistenceMapper::toDomain
        ).toList();
    }

    @Override
    public boolean existsById(UUID notificationId) {
        return notificationJpa.existsById(notificationId);
    }
}
