package system.assistance.modules.attendance.application.services.attendance;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import system.assistance.modules.attendance.application.exception.ResourceNotFoundException;
import system.assistance.modules.attendance.application.ports.in.attendance.RegisterAttendanceUseCase;
import system.assistance.modules.attendance.application.ports.out.AttendanceRepositoryPort;
import system.assistance.modules.attendance.application.ports.out.PersonRepositoryPort;
import system.assistance.modules.attendance.application.ports.out.ReaderRepositoryPort;
import system.assistance.modules.attendance.application.ports.out.StudentRepositoryPort;
import system.assistance.modules.attendance.domain.model.Attendance;
import system.assistance.modules.attendance.domain.model.Person;
import system.assistance.modules.attendance.domain.model.Reader;
import system.assistance.modules.attendance.domain.model.Student;
import system.assistance.modules.attendance.infrastructure.in.web.dto.request.attendance.RegisterRequest;
import system.assistance.modules.attendance.infrastructure.in.web.dto.response.sse.AttendanceRegisteredEvent;
import system.assistance.modules.attendance.infrastructure.in.web.dto.response.sse.SendNotificationResponse;
import system.assistance.modules.attendance.infrastructure.out.persistence.entity.enums.DayName;
import system.assistance.modules.credential.application.ports.out.UserRepositoryPort;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
public class RegisterAttendanceService implements RegisterAttendanceUseCase {

    private final AttendanceRepositoryPort attendanceRepositoryPort;
    private final PersonRepositoryPort personRepositoryPort;
    private final ReaderRepositoryPort readerRepositoryPort;
    private final StudentRepositoryPort studentRepositoryPort;
    private final UserRepositoryPort userRepositoryPort;
    private final ApplicationEventPublisher eventPublisher;

    public RegisterAttendanceService(
            AttendanceRepositoryPort attendanceRepositoryPort,
            PersonRepositoryPort personRepositoryPort,
            ReaderRepositoryPort readerRepositoryPort,
            StudentRepositoryPort studentRepositoryPort,
            UserRepositoryPort userRepositoryPort,
            ApplicationEventPublisher eventPublisher
    ) {
        this.attendanceRepositoryPort = attendanceRepositoryPort;
        this.personRepositoryPort = personRepositoryPort;
        this.readerRepositoryPort = readerRepositoryPort;
        this.studentRepositoryPort = studentRepositoryPort;
        this.userRepositoryPort = userRepositoryPort;
        this.eventPublisher = eventPublisher;
    }

    @Override
    @Transactional
    public void execute(RegisterRequest request) {

        Reader reader = readerRepositoryPort.findByCode(request.readerCode()).orElseThrow(
            ()-> new ResourceNotFoundException("El lector no existe con el codigo enviado")
        );

        Person person = personRepositoryPort.findByCardCode(request.cardCode()).orElseThrow(
            ()-> new ResourceNotFoundException("No existe una persona asociada a la tarjeta")
        );

        // Registrar asistencia
        Attendance attendance = new Attendance();
        attendance.setId(UUID.randomUUID());
        attendance.setType(request.attendanceType().name());
        attendance.setDateAttendance(request.date());
        attendance.setDay(DayName.from(request.date().getDayOfWeek()));
        attendance.setReaderId(reader.getId());
        attendance.setPersonId(person.getId());

        Attendance savedAttendance = attendanceRepositoryPort.save(attendance);

        // Buscar usuario asociado a la persona
        Optional<UUID> userId = userRepositoryPort.findUserIdByPersonId(person.getId());

        // Si no tiene cuenta, solo se registra la asistencia
        if (userId.isEmpty()) {
            return;
        }

        // Recuperar datos académicos
        Student student = null;

        if (person.getStudentId() != null) {
            student = studentRepositoryPort.findById(
                person.getStudentId()
            ).orElseThrow(
                () -> new ResourceNotFoundException("El estudiante asociado no existe")
            );
        }

        // Construir datos de la notificación
        SendNotificationResponse response = new SendNotificationResponse(
                person.getName() + " " + person.getLastName(),
                person.getDni(),
                person.getImageUrl(),
                person.getGender(),
                person.getPhoneNumber(),
                person.getType(),
                student != null ? student.getCareer() : null,
                student != null ? student.getEmail() : null,
                student != null ? student.getCode() : null,
                person.getCardCode(),
                person.getOccupation(),
                savedAttendance.getDateAttendance(),
                savedAttendance.getDay().name(),
                reader.getName(),
                reader.getAddress(),
                reader.getType().name()
        );

        // Publicar evento de asistencia registrada
        eventPublisher.publishEvent(
            new AttendanceRegisteredEvent(
                userId.get(),
                response
            )
        );
    }
}
