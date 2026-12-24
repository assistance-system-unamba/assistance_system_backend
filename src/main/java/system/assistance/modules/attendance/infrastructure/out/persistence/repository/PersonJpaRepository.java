package system.assistance.modules.attendance.infrastructure.out.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import system.assistance.modules.attendance.infrastructure.out.persistence.entity.PersonEntity;

import java.util.Optional;
import java.util.UUID;

public interface PersonJpaRepository extends JpaRepository<PersonEntity, UUID> {

    @Query("""
        SELECT p FROM PersonEntity p
        WHERE p.cardCode = :identifier OR p.dni = :identifier
    """)
    Optional<PersonEntity> findByCardCodeOrDni(@Param("identifier") String identifier);

    Optional<PersonEntity> findByDni(String dni);

    Optional<PersonEntity> findByStudentId(UUID studentId);

    boolean existsByDni(String dni);

    boolean existsByStudentId(UUID studentId);

    boolean existsByCardCode(String cardCode);
}
