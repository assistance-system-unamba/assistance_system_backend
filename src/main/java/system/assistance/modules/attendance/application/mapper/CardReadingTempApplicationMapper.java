package system.assistance.modules.attendance.application.mapper;

import system.assistance.modules.attendance.domain.model.CardReading;
import system.assistance.modules.attendance.infrastructure.in.web.dto.request.cardReadingTemp.RegisterCardReadingRequest;
import system.assistance.modules.attendance.infrastructure.in.web.dto.response.CardReadingTempResponse;

public final class CardReadingTempApplicationMapper {

    public static CardReading toDomain(RegisterCardReadingRequest request) {
        CardReading cardReading = new CardReading();

        cardReading.setCardCode(request.cardCode());
        cardReading.setReaderCode(request.readerCode());
        cardReading.setType(request.type());
        cardReading.setReadingDate(request.readingDate());

        return cardReading;
    }

    public static CardReadingTempResponse toResponse(CardReading domain) {
        return new CardReadingTempResponse(
                domain.getCardCode(),
                domain.getReaderCode(),
                domain.getType(),
                domain.getReadingDate(),
                domain.getCreatedAt()
        );
    }
}
