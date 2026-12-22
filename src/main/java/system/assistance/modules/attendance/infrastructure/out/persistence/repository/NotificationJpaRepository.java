package system.assistance.modules.attendance.infrastructure.out.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import system.assistance.modules.attendance.infrastructure.out.persistence.entity.NotificationEntity;

import java.util.List;
import java.util.UUID;

public interface NotificationJpaRepository extends JpaRepository<NotificationEntity, UUID> {

    List<NotificationEntity> findByReadFalse();

    List<NotificationEntity> findByReadTrue();

    List<NotificationEntity> findByType(String type);

    List<NotificationEntity> findByAttendanceId(UUID attendanceId);

    List<NotificationEntity> findByAttendanceIdAndReadFalse(UUID attendanceId);

    List<NotificationEntity> findAllByOrderByCreatedAtDesc();

    List<NotificationEntity> findAllByReadOrderByCreatedAtDesc(boolean read);
}
