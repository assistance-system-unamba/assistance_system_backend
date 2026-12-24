package system.assistance.modules.attendance.infrastructure.in.web.dto.response;

import java.time.LocalDateTime;

public record CardReadingTempResponse(
    String cardCode,
    String readerCode,
    String type,
    LocalDateTime readingDate,
    LocalDateTime createdAt
) {
}
