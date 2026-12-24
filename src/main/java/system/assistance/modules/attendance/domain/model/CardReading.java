package system.assistance.modules.attendance.domain.model;

import java.time.LocalDateTime;

public class CardReading {

    private String cardCode;
    private String readerCode;
    private String type;
    private LocalDateTime readingDate;
    private LocalDateTime createdAt;

    public CardReading() {}

    public CardReading(
        String cardCode,
        String readerCode,
        String type,
        LocalDateTime readingDate,
        LocalDateTime createdAt
    ) {
        this.cardCode = cardCode;
        this.readerCode = readerCode;
        this.type = type;
        this.readingDate = readingDate;
        this.createdAt = createdAt;
    }

    public String getCardCode() {
        return cardCode;
    }

    public void setCardCode(String cardCode) {
        this.cardCode = cardCode;
    }

    public String getReaderCode() {
        return readerCode;
    }

    public void setReaderCode(String readerCode) {
        this.readerCode = readerCode;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public LocalDateTime getReadingDate() {
        return readingDate;
    }

    public void setReadingDate(LocalDateTime readingDate) {
        this.readingDate = readingDate;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
