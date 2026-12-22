package system.assistance.modules.attendance.application.ports.out;

import system.assistance.modules.attendance.domain.model.Attendance;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface AttendanceRepositoryPort {
    Attendance save(Attendance attendance);

    Optional<Attendance> findById(UUID attendanceId);

    List<Attendance> findAllByPersonId(UUID personId);

    Optional<Attendance> findLatestByPersonId(UUID personId);

    Optional<Attendance> findLatestByReaderId(UUID readerId);

    boolean existByNotificationId(UUID notificationId);
}
