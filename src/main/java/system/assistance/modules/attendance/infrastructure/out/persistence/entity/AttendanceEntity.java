package system.assistance.modules.attendance.infrastructure.out.persistence.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.type.SqlTypes;
import system.assistance.modules.attendance.infrastructure.out.persistence.entity.enums.DayName;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "attendance")
public class AttendanceEntity {
    @Id
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "attendance_id", length = 36, nullable = false)
    private UUID id;

    @Column(name = "type", length = 45, nullable = false)
    private String type;

    @Column(name = "date_attendance", nullable = false)
    private LocalDateTime dateAttendance;

    @Enumerated(EnumType.STRING)
    @Column(name = "day")
    private DayName day;

    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "reader_id", length = 36, nullable = false)
    private UUID readerId;

    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "person_id", length = 36, nullable = false)
    private UUID personId;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false, updatable = false)
    private LocalDateTime updatedAt;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public LocalDateTime getDateAttendance() {
        return dateAttendance;
    }

    public void setDateAttendance(LocalDateTime dateAttendance) {
        this.dateAttendance = dateAttendance;
    }

    public DayName getDay() {
        return day;
    }

    public void setDay(DayName day) {
        this.day = day;
    }

    public UUID getReaderId() {
        return readerId;
    }

    public void setReaderId(UUID readerId) {
        this.readerId = readerId;
    }

    public UUID getPersonId() {
        return personId;
    }

    public void setPersonId(UUID personId) {
        this.personId = personId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
