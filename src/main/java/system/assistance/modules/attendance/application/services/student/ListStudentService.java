package system.assistance.modules.attendance.application.services.student;

import org.springframework.stereotype.Service;
import system.assistance.modules.attendance.application.mapper.StudentApplicationMapper;
import system.assistance.modules.attendance.application.ports.in.student.ListStudentUseCase;
import system.assistance.modules.attendance.application.ports.out.StudentRepositoryPort;
import system.assistance.modules.attendance.infrastructure.in.web.dto.response.StudentResponse;

import java.util.List;

@Service
public class ListStudentService implements ListStudentUseCase{

    private final StudentRepositoryPort studentRepository;

    public ListStudentService(StudentRepositoryPort studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public List<StudentResponse> findAll() {
        return studentRepository.findAll().stream().map(StudentApplicationMapper::toResponse).toList();
    }
}
