package system.assistance.modules.attendance.application.mapper;

import system.assistance.modules.attendance.domain.model.Person;
import system.assistance.modules.attendance.infrastructure.in.web.dto.response.PersonResponse;

public class PersonApplicationMapper {
    public static PersonResponse toResponse(Person person) {
        return new PersonResponse(
                person.getId(),
                person.getName(),
                person.getLastName(),
                person.getDni(),
                person.getCardCode(),
                person.getImageUrl(),
                person.getGender(),
                person.getPhoneNumber(),
                person.getType(),
                person.getOccupation(),
                person.getStudentId(),
                person.getCreatedAt(),
                person.getUpdatedAt()
        );
    }
}
