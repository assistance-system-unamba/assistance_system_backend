package system.assistance.modules.attendance.application.ports.out;

import system.assistance.modules.attendance.domain.model.Person;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PersonRepositoryPort {
    Person save(Person person);

    Optional<Person> findByCardCodeOrDni(String identifier);

    Optional<Person> findByDni(String dni);

    Optional<Person> findByPersonId(UUID personId);

    Optional<Person> findByStudentId(UUID studentId);

    boolean existsByDni(String dni);

    boolean existsByStudentId(UUID studentId);

    boolean existsByCardCode(String cardCode);

    boolean existsById(UUID personId);

    List<Person> findAll();
}
