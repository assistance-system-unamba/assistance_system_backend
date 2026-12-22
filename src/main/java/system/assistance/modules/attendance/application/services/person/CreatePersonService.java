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
    @Transactional
    public PersonResponse execute(CreatePersonRequest request) {
        // falta validacion
        Person person = new Person();
        person.setId(UUID.randomUUID());
        person.setName(request.name());
        person.setLastName(request.lastName());
        person.setDni(request.dni());
        person.setCardCode(request.cardCode());
        person.setImageUrl(null);
        person.setGender(request.gender());
        person.setPhoneNumber(request.phoneNumber());
        person.setType(request.type());
        person.setOccupation(request.occupation());
        person.setStudentId(request.studentId());

        Person saved = personRepositoryPort.save(person);

        return PersonApplicationMapper.toResponse(saved);
    }
}
