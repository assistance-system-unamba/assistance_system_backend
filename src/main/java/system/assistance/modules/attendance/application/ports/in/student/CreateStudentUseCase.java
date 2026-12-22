package system.assistance.modules.attendance.application.ports.in.student;

import system.assistance.modules.attendance.infrastructure.in.web.dto.request.student.CreateStudentRequest;
import system.assistance.modules.attendance.infrastructure.in.web.dto.response.StudentResponse;

public interface CreateStudentUseCase {
    StudentResponse create(CreateStudentRequest request);
}
