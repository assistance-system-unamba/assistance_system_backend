package system.assistance.modules.attendance.infrastructure.out.persistence.mapper;

import system.assistance.modules.attendance.domain.model.Attendance;
import system.assistance.modules.attendance.infrastructure.out.persistence.entity.AttendanceEntity;

public class AttendancePersistenceMapper {

    private AttendancePersistenceMapper() {
    }

    public static Attendance toDomain(AttendanceEntity entity) {
        if (entity == null) {
            return null;
        }

        return new Attendance(
                entity.getId(),
                entity.getType(),
                entity.getDateAttendance(),
                entity.getDay(),
                entity.getReaderId(),
                entity.getPersonId(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }

    public static AttendanceEntity toEntity(Attendance domain) {
        if (domain == null) {
            return null;
        }

        AttendanceEntity entity = new AttendanceEntity();

        entity.setId(domain.getId());
        entity.setType(domain.getType());
        entity.setDateAttendance(domain.getDateAttendance());
        entity.setDay(domain.getDay());
        entity.setReaderId(domain.getReaderId());
        entity.setPersonId(domain.getPersonId());
        entity.setCreatedAt(domain.getCreatedAt());

        return entity;
    }
}
