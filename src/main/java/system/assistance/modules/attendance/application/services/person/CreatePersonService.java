package system.assistance.modules.attendance.application.services.person;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import system.assistance.modules.attendance.application.mapper.PersonApplicationMapper;
import system.assistance.modules.attendance.application.ports.in.person.CreatePersonUseCase;
import system.assistance.modules.attendance.application.ports.out.PersonRepositoryPort;
import system.assistance.modules.attendance.application.ports.out.StudentRepositoryPort;
import system.assistance.modules.attendance.domain.model.Person;
import system.assistance.modules.attendance.infrastructure.in.web.dto.request.person.CreatePersonRequest;
import system.assistance.modules.attendance.infrastructure.in.web.dto.response.PersonResponse;
import system.assistance.modules.credential.domain.exceptions.DuplicateException;
import system.assistance.modules.credential.domain.exceptions.ResourceNotFoundException;

import java.util.UUID;

@Service
public class CreatePersonService implements CreatePersonUseCase {

    private final PersonRepositoryPort personRepositoryPort;
    private final StudentRepositoryPort studentRepositoryPort;

    public CreatePersonService(
        PersonRepositoryPort personRepositoryPort,
        StudentRepositoryPort studentRepositoryPort
    ) {
        this.personRepositoryPort = personRepositoryPort;
        this.studentRepositoryPort = studentRepositoryPort;
    }

    @Override
    public PersonResponse execute(CreatePersonRequest request) {

        if (personRepositoryPort.existsByDni(request.dni())) {
            throw new DuplicateException("El DNI ya se encuentra registrado");
        }

        String cardCode = request.cardCode() != null? request.cardCode().trim(): null;

        if (cardCode != null && personRepositoryPort.existsByCardCode(cardCode)) {
            throw new DuplicateException("El código de tarjeta ya se encuentra registrado");
        }

        if (request.studentId() != null && !studentRepositoryPort.existsByStudentId(request.studentId())) {
            throw new ResourceNotFoundException("El estudiante no existe");
        }

        Person person = new Person();
        person.setId(UUID.randomUUID());
        person.setName(request.name().trim());
        person.setLastName(request.lastName().trim());
        person.setDni(request.dni());
        person.setCardCode(cardCode);
        person.setImageUrl(null);
        person.setGender(request.gender());
        person.setPhoneNumber(request.phoneNumber());
        person.setType(request.type().trim());
        person.setOccupation(request.occupation());
        person.setStudentId(request.studentId());

        return PersonApplicationMapper.toResponse(personRepositoryPort.save(person));
    }
}
