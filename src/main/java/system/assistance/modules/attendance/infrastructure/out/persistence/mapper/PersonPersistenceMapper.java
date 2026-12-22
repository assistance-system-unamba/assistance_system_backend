package system.assistance.modules.attendance.infrastructure.out.persistence.mapper;

import system.assistance.modules.attendance.domain.model.Person;
import system.assistance.modules.attendance.infrastructure.out.persistence.entity.PersonEntity;

public class PersonPersistenceMapper {

    private PersonPersistenceMapper() {
    }

    public static Person toDomain(PersonEntity entity) {
        if (entity == null) {
            return null;
        }

        return new Person(
                entity.getId(),
                entity.getName(),
                entity.getLastName(),
                entity.getDni(),
                entity.getCardCode(),
                entity.getImageUrl(),
                entity.getGender(),
                entity.getPhoneNumber(),
                entity.getType(),
                entity.getOccupation(),
                entity.getStudentId(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }

    public static PersonEntity toEntity(Person domain) {
        if (domain == null) {
            return null;
        }

        PersonEntity entity = new PersonEntity();

        entity.setId(domain.getId());
        entity.setName(domain.getName());
        entity.setLastName(domain.getLastName());
        entity.setDni(domain.getDni());
        entity.setCardCode(domain.getCardCode());
        entity.setImageUrl(domain.getImageUrl());
        entity.setGender(domain.getGender());
        entity.setPhoneNumber(domain.getPhoneNumber());
        entity.setType(domain.getType());
        entity.setOccupation(domain.getOccupation());
        entity.setStudentId(domain.getStudentId());
        entity.setCreatedAt(domain.getCreatedAt());
        entity.setUpdatedAt(domain.getUpdatedAt());

        return entity;
    }
}
