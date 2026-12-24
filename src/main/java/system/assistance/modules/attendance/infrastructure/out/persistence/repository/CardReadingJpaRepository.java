package system.assistance.modules.attendance.infrastructure.out.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import system.assistance.modules.attendance.infrastructure.out.persistence.entity.CardReadingEntity;

import java.util.Optional;

public interface CardReadingJpaRepository extends JpaRepository<CardReadingEntity, String> {
    Optional<CardReadingEntity> findFirstByReaderCodeOrderByReadingDateDesc(
            String readerCode
    );
}
