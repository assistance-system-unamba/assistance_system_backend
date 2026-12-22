package system.assistance.modules.attendance.application.ports.in.student;

import system.assistance.modules.attendance.infrastructure.in.web.dto.response.StudentResponse;

import java.util.List;

public interface ListStudentUseCase {
    List<StudentResponse> findAll();
}
