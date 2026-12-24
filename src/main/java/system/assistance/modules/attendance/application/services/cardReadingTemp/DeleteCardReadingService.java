package system.assistance.modules.attendance.application.services.cardReadingTemp;

import org.springframework.stereotype.Service;
import system.assistance.modules.attendance.application.ports.in.cardReadinTemp.DeleteCardReadingUseCase;
import system.assistance.modules.attendance.application.ports.out.CardReadingRepositoryPort;

@Service
public class DeleteCardReadingService implements DeleteCardReadingUseCase {
    private final CardReadingRepositoryPort cardReadingRepositoryPort;

    public DeleteCardReadingService(CardReadingRepositoryPort cardReadingRepositoryPort) {
        this.cardReadingRepositoryPort = cardReadingRepositoryPort;
    }

    @Override
    public void execute(String cardCode) {
        cardReadingRepositoryPort.deleteByCardCode(cardCode);
    }
}
