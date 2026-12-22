package system.assistance.modules.attendance.application.mapper;

import system.assistance.modules.attendance.domain.model.Student;
import system.assistance.modules.attendance.infrastructure.in.web.dto.response.StudentResponse;

public class StudentApplicationMapper {
    public static StudentResponse toResponse(Student student) {
        return new StudentResponse(
                student.getId(),
                student.getCareer(),
                student.getFaculty(),
                student.getState(),
                student.getEmail(),
                student.getCode(),
                student.getCreatedAt(),
                student.getUpdatedAt()
        );
    }
}
