package system.assistance.modules.attendance.application.ports.out;

import system.assistance.modules.attendance.domain.model.CardReading;

import java.util.Optional;

public interface CardReadingRepositoryPort {
    Optional<CardReading> findLatestByReaderCode(String readerCode);

    CardReading save(CardReading cardReading);

    void deleteByCardCode(String cardCode);
}
