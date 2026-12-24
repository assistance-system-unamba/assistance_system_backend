package system.assistance.modules.attendance.application.services.cardReadingTemp;

import org.springframework.stereotype.Service;
import system.assistance.modules.attendance.application.mapper.CardReadingTempApplicationMapper;
import system.assistance.modules.attendance.application.ports.in.cardReadinTemp.RegisterCardReadingUseCase;
import system.assistance.modules.attendance.application.ports.out.CardReadingRepositoryPort;
import system.assistance.modules.attendance.domain.model.CardReading;
import system.assistance.modules.attendance.infrastructure.in.web.dto.request.cardReadingTemp.RegisterCardReadingRequest;

@Service
public class RegisterCardReadingService implements RegisterCardReadingUseCase {
    private final CardReadingRepositoryPort cardReadingRepositoryPort;

    public RegisterCardReadingService(CardReadingRepositoryPort cardReadingRepositoryPort) {
        this.cardReadingRepositoryPort = cardReadingRepositoryPort;
    }

    @Override
    public void register(RegisterCardReadingRequest request) {
        CardReading cardReading = CardReadingTempApplicationMapper.toDomain(request);

        cardReadingRepositoryPort.save(cardReading);
    }
}
