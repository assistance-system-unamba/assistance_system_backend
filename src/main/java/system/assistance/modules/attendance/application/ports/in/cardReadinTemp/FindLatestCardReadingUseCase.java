package system.assistance.modules.attendance.application.ports.in.cardReadinTemp;

import system.assistance.modules.attendance.infrastructure.in.web.dto.response.CardReadingTempResponse;

public interface FindLatestCardReadingUseCase {
    CardReadingTempResponse execute(String readerCode);
}
