package system.assistance.modules.attendance.infrastructure.out.persistence.adapter;

import org.springframework.stereotype.Repository;
import system.assistance.modules.attendance.application.ports.out.AttendanceRepositoryPort;
import system.assistance.modules.attendance.domain.model.Attendance;
import system.assistance.modules.attendance.infrastructure.out.persistence.entity.AttendanceEntity;
import system.assistance.modules.attendance.infrastructure.out.persistence.mapper.AttendancePersistenceMapper;
import system.assistance.modules.attendance.infrastructure.out.persistence.repository.AttendanceJpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class AttendancePersistenceAdapter implements AttendanceRepositoryPort {

    private final AttendanceJpaRepository attendanceJpaRepository;

    public AttendancePersistenceAdapter(
        AttendanceJpaRepository attendanceJpaRepository
    ) {
        this.attendanceJpaRepository = attendanceJpaRepository;
    }

    @Override
    public Attendance save(Attendance attendance) {
        AttendanceEntity entity = AttendancePersistenceMapper.toEntity(attendance);
        AttendanceEntity saved = attendanceJpaRepository.save(entity);

        return AttendancePersistenceMapper.toDomain(saved);
    }

    @Override
    public Optional<Attendance> findById(UUID attendanceId) {
        return attendanceJpaRepository
                .findById(attendanceId)
                .map(AttendancePersistenceMapper::toDomain);
    }

    @Override
    public List<Attendance> findAllByPersonId(UUID personId) {
        return attendanceJpaRepository
                .findAllByPersonId(personId)
                .stream()
                .map(AttendancePersistenceMapper::toDomain)
                .toList();
    }

    @Override
    public Optional<Attendance> findLatestByPersonId(UUID personId) {
        return attendanceJpaRepository
                .findFirstByPersonIdOrderByDateAttendanceDesc(personId)
                .map(AttendancePersistenceMapper::toDomain);
    }

    @Override
    public Optional<Attendance> findLatestByReaderId(UUID readerId) {
        return attendanceJpaRepository
                .findFirstByReaderIdOrderByDateAttendanceDesc(readerId)
                .map(AttendancePersistenceMapper::toDomain);
    }

    @Override
    public boolean existByNotificationId(UUID notificationId) {
        return attendanceJpaRepository.existsById(notificationId);
    }
}
