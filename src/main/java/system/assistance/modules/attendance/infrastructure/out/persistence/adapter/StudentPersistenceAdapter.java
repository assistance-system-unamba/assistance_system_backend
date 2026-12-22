package system.assistance.modules.attendance.infrastructure.out.persistence.adapter;

import org.springframework.stereotype.Repository;
import system.assistance.modules.attendance.application.ports.out.StudentRepositoryPort;
import system.assistance.modules.attendance.domain.model.Student;
import system.assistance.modules.attendance.infrastructure.out.persistence.entity.StudentEntity;
import system.assistance.modules.attendance.infrastructure.out.persistence.mapper.StudentPersistenceMapper;
import system.assistance.modules.attendance.infrastructure.out.persistence.repository.StudentJpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class StudentPersistenceAdapter implements StudentRepositoryPort {
    private final StudentJpaRepository studentJpaRepository;

    public StudentPersistenceAdapter(StudentJpaRepository studentJpaRepository) {
        this.studentJpaRepository = studentJpaRepository;
    }


    @Override
    public Student save(Student student) {
        StudentEntity entity = StudentPersistenceMapper.toEntity(student);
        StudentEntity saved = studentJpaRepository.save(entity);

        return StudentPersistenceMapper.toDomain(saved);
    }

    @Override
    public Optional<Student> findById(UUID studentId) {
        return studentJpaRepository
                .findById(studentId)
                .map(StudentPersistenceMapper::toDomain);
    }

    @Override
    public Optional<Student> findByEmail(String email) {
        return studentJpaRepository
                .findByEmail(email)
                .map(StudentPersistenceMapper::toDomain);
    }

    @Override
    public Optional<Student> findByCode(String code) {
        return studentJpaRepository
                .findByCode(code)
                .map(StudentPersistenceMapper::toDomain);
    }

    @Override
    public boolean existsByEmail(String email) {
        return studentJpaRepository.existsByEmail(email);
    }

    @Override
    public boolean existsByCode(String code) {
        return studentJpaRepository.existsByCode(code);
    }

    @Override
    public boolean existsByStudentId(UUID studentId) {
        return studentJpaRepository.existsById(studentId);
    }

    @Override
    public List<Student> findAll() {
        return studentJpaRepository.findAll().stream().map(StudentPersistenceMapper::toDomain).toList();
    }
}
