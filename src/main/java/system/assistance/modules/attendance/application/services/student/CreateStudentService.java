package system.assistance.modules.attendance.application.services.student;

import org.springframework.stereotype.Service;
import system.assistance.modules.attendance.application.mapper.StudentApplicationMapper;
import system.assistance.modules.attendance.application.ports.in.student.CreateStudentUseCase;
import system.assistance.modules.attendance.application.ports.out.StudentRepositoryPort;
import system.assistance.modules.attendance.domain.model.Student;
import system.assistance.modules.attendance.infrastructure.in.web.dto.request.student.CreateStudentRequest;
import system.assistance.modules.attendance.infrastructure.in.web.dto.response.StudentResponse;
import system.assistance.modules.attendance.infrastructure.out.persistence.entity.enums.StudentState;
import system.assistance.modules.credential.domain.exceptions.DuplicateException;

import java.util.Locale;
import java.util.UUID;

@Service
public class CreateStudentService implements CreateStudentUseCase{

    private final StudentRepositoryPort studentRepository;

    public CreateStudentService(StudentRepositoryPort studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public StudentResponse create(CreateStudentRequest request) {
        String email = request.email().trim().toLowerCase(Locale.ROOT);
        String code = request.code().trim();

        if (studentRepository.existsByEmail(email)) {
            throw new DuplicateException("El correo electrónico ya está registrado");
        }

        if (studentRepository.existsByCode(code)) {
            throw new DuplicateException("El código de estudiante ya está registrado");
        }

        Student student = new Student();
        student.setId(UUID.randomUUID());
        student.setCareer(request.career().trim());
        student.setFaculty(request.faculty() != null ? request.faculty().trim() : null);
        student.setState(request.state() != null? request.state(): StudentState.ESTUDIANTE);
        student.setEmail(email);
        student.setCode(code);

        Student saved = studentRepository.save(student);

        return StudentApplicationMapper.toResponse(saved);
    }
}
