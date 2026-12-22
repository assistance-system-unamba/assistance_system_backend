package system.assistance.modules.attendance.application.ports.out;

import system.assistance.modules.attendance.domain.model.Student;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface StudentRepositoryPort {

    Student save(Student student);

    Optional<Student> findById(UUID studentId);

    Optional<Student> findByEmail(String email);

    Optional<Student> findByCode(String code);

    boolean existsByEmail(String email);

    boolean existsByCode(String code);

    boolean existsByStudentId(UUID studentId);

    List<Student> findAll();
}
