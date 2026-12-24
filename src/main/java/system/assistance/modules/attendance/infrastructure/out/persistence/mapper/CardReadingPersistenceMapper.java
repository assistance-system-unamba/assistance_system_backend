package system.assistance.modules.attendance.infrastructure.out.persistence.mapper;

import system.assistance.modules.attendance.domain.model.CardReading;
import system.assistance.modules.attendance.infrastructure.out.persistence.entity.CardReadingEntity;

public final class CardReadingPersistenceMapper {

    private CardReadingPersistenceMapper() {}

    public static CardReading toDomain(CardReadingEntity entity) {
        return new CardReading(
            entity.getCardCode(),
            entity.getReaderCode(),
            entity.getType(),
            entity.getReadingDate(),
            entity.getCreatedAt()
        );
    }

    public static CardReadingEntity toEntity(CardReading domain) {
        CardReadingEntity entity = new CardReadingEntity();

        entity.setCardCode(domain.getCardCode());
        entity.setReaderCode(domain.getReaderCode());
        entity.setType(domain.getType());
        entity.setReadingDate(domain.getReadingDate());
        entity.setCreatedAt(domain.getCreatedAt());

        return entity;
    }
}
