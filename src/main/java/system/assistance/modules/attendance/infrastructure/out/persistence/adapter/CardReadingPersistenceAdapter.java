package system.assistance.modules.attendance.infrastructure.out.persistence.adapter;

import org.springframework.stereotype.Repository;
import system.assistance.modules.attendance.application.ports.out.CardReadingRepositoryPort;
import system.assistance.modules.attendance.domain.model.CardReading;
import system.assistance.modules.attendance.infrastructure.out.persistence.entity.CardReadingEntity;
import system.assistance.modules.attendance.infrastructure.out.persistence.mapper.CardReadingPersistenceMapper;
import system.assistance.modules.attendance.infrastructure.out.persistence.repository.CardReadingJpaRepository;

import java.util.Optional;

@Repository
public class CardReadingPersistenceAdapter implements CardReadingRepositoryPort{

    private final CardReadingJpaRepository cardReadingJpaRepository;

    public CardReadingPersistenceAdapter(CardReadingJpaRepository cardReadingJpaRepository) {
        this.cardReadingJpaRepository = cardReadingJpaRepository;
    }

    @Override
    public Optional<CardReading> findLatestByReaderCode(String readerCode) {
        return cardReadingJpaRepository.findFirstByReaderCodeOrderByReadingDateDesc(
            readerCode
        ).map(CardReadingPersistenceMapper::toDomain);
    }

    @Override
    public CardReading save(CardReading cardReading) {
        CardReadingEntity entity = CardReadingPersistenceMapper.toEntity(cardReading);
        CardReadingEntity savedEntity = cardReadingJpaRepository.save(entity);

        return CardReadingPersistenceMapper.toDomain(savedEntity);
    }

    @Override
    public void deleteByCardCode(String cardCode) {
        cardReadingJpaRepository.deleteById(cardCode);
    }
}
