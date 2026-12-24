package system.assistance.modules.attendance.application.services.cardReadingTemp;

import org.springframework.stereotype.Service;
import system.assistance.modules.attendance.application.exception.ResourceNotFoundException;
import system.assistance.modules.attendance.application.mapper.CardReadingTempApplicationMapper;
import system.assistance.modules.attendance.application.ports.in.cardReadinTemp.FindLatestCardReadingUseCase;
import system.assistance.modules.attendance.application.ports.out.CardReadingRepositoryPort;
import system.assistance.modules.attendance.domain.model.CardReading;
import system.assistance.modules.attendance.infrastructure.in.web.dto.response.CardReadingTempResponse;

@Service
public class FindLastestCardReadingService implements FindLatestCardReadingUseCase {
    private final CardReadingRepositoryPort cardReadingRepositoryPort;

    public FindLastestCardReadingService(CardReadingRepositoryPort cardReadingRepositoryPort) {
        this.cardReadingRepositoryPort = cardReadingRepositoryPort;
    }

    @Override
    public CardReadingTempResponse execute(String readerCode) {
        CardReading cardReading = cardReadingRepositoryPort.findLatestByReaderCode(
            readerCode
        ).orElseThrow(() -> new ResourceNotFoundException(
            "No se encontraron lecturas para el lector proporcionado"
        ));

        return CardReadingTempApplicationMapper.toResponse(cardReading);
    }
}
