package system.assistance.modules.attendance.application.services.person;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import system.assistance.modules.attendance.application.mapper.PersonApplicationMapper;
import system.assistance.modules.attendance.application.ports.in.cardReadinTemp.DeleteCardReadingUseCase;
import system.assistance.modules.attendance.application.ports.in.cardReadinTemp.FindLatestCardReadingUseCase;
import system.assistance.modules.attendance.application.ports.in.cardReadinTemp.RegisterCardReadingUseCase;
import system.assistance.modules.attendance.application.ports.in.person.AssignCardUseCase;
import system.assistance.modules.attendance.application.ports.out.PersonRepositoryPort;
import system.assistance.modules.attendance.domain.model.Person;
import system.assistance.modules.attendance.infrastructure.in.web.dto.response.CardReadingTempResponse;
import system.assistance.modules.attendance.infrastructure.in.web.dto.response.PersonResponse;
import system.assistance.modules.credential.domain.exceptions.ResourceNotFoundException;

import java.util.UUID;

@Service
public class AssignCardService implements AssignCardUseCase{

    private final PersonRepositoryPort personRepositoryPort;
    private final FindLatestCardReadingUseCase findLatestCardReadingUseCase;
    private final DeleteCardReadingUseCase deleteCardReadingUseCase;

    public AssignCardService(
        PersonRepositoryPort personRepositoryPort,
        FindLatestCardReadingUseCase findLatestCardReadingUseCase,
        DeleteCardReadingUseCase deleteCardReadingUseCase
    ) {
        this.personRepositoryPort = personRepositoryPort;
        this.findLatestCardReadingUseCase = findLatestCardReadingUseCase;
        this.deleteCardReadingUseCase = deleteCardReadingUseCase;
    }


    @Override
    @Transactional
    public PersonResponse assign(UUID personId, String readerCode) {
        Person person = personRepositoryPort.findByPersonId(personId).orElseThrow(
            () -> new ResourceNotFoundException("Persona con el Id no existe no existe")
        );

        CardReadingTempResponse cardReading = findLatestCardReadingUseCase.execute(readerCode);

        person.setCardCode(cardReading.cardCode());

        Person savedPerson = personRepositoryPort.save(person);

        deleteCardReadingUseCase.execute(cardReading.cardCode());

        return PersonApplicationMapper.toResponse(savedPerson);
    }
}
