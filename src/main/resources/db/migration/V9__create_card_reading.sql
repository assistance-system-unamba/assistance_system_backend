CREATE TABLE card_reading (
    card_code VARCHAR(36) NOT NULL,

    reader_code VARCHAR(36) NOT NULL,

    type VARCHAR(45) NOT NULL,

    reading_date DATETIME NOT NULL,

    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT pk_card_reading   PRIMARY KEY (card_code),

    INDEX idx_card_reading_reading_date (reading_date DESC)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_unicode_ci;