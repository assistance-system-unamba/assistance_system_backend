package system.assistance.modules.attendance.infrastructure.out.persistence.adapter;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;
import system.assistance.modules.attendance.application.ports.out.PersonRepositoryPort;
import system.assistance.modules.attendance.domain.model.Person;
import system.assistance.modules.attendance.infrastructure.out.persistence.entity.PersonEntity;
import system.assistance.modules.attendance.infrastructure.out.persistence.mapper.PersonPersistenceMapper;
import system.assistance.modules.attendance.infrastructure.out.persistence.repository.PersonJpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class PersonPersistenceAdapter implements PersonRepositoryPort {

    private final PersonJpaRepository personJpaRepository;

    public PersonPersistenceAdapter(PersonJpaRepository personJpaRepository) {
        this.personJpaRepository = personJpaRepository;
    }

    @Override
    public Person save(Person person) {
        PersonEntity entity = PersonPersistenceMapper.toEntity(person);
        PersonEntity saved = personJpaRepository.save(entity);

        return PersonPersistenceMapper.toDomain(saved);
    }

    @Override
    public List<Person> findAll() {
        return personJpaRepository.findAll(Sort.by("lastName", "name")).stream().map(PersonPersistenceMapper::toDomain).toList();
    }

    @Override
    public Optional<Person> findByCardCodeOrDni(String identifier) {
        return personJpaRepository
                .findByCardCodeOrDni(identifier)
                .map(PersonPersistenceMapper::toDomain);
    }

    @Override
    public Optional<Person> findByDni(String dni) {
        return personJpaRepository
                .findByDni(dni)
                .map(PersonPersistenceMapper::toDomain);
    }

    @Override
    public Optional<Person> findByPersonId(UUID personId) {
        return personJpaRepository
                .findById(personId)
                .map(PersonPersistenceMapper::toDomain);
    }

    @Override
    public Optional<Person> findByStudentId(UUID studentId) {
        return personJpaRepository
                .findByStudentId(studentId)
                .map(PersonPersistenceMapper::toDomain);
    }

    @Override
    public boolean existsByDni(String dni) {
        return personJpaRepository.existsByDni(dni);
    }

    @Override
    public boolean existsByStudentId(UUID studentId) {
        return personJpaRepository.existsByStudentId(studentId);
    }

    @Override
    public boolean existsByCardCode(String cardCode) {
        return personJpaRepository.existsByCardCode(cardCode);
    }

    @Override
    public boolean existsById(UUID personId) {
        return personJpaRepository.existsById(personId);
    }
}
