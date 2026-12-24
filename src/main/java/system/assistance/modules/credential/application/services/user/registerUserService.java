package system.assistance.modules.credential.application.services.user;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import system.assistance.modules.attendance.application.exception.ResourceNotFoundException;
import system.assistance.modules.attendance.application.ports.in.person.CreatePersonUseCase;
import system.assistance.modules.attendance.application.ports.in.student.CreateStudentUseCase;
import system.assistance.modules.attendance.infrastructure.in.web.dto.request.person.CreatePersonRequest;
import system.assistance.modules.attendance.infrastructure.in.web.dto.request.student.CreateStudentRequest;
import system.assistance.modules.attendance.infrastructure.in.web.dto.response.PersonResponse;
import system.assistance.modules.attendance.infrastructure.in.web.dto.response.StudentResponse;
import system.assistance.modules.attendance.infrastructure.out.persistence.entity.enums.StudentState;
import system.assistance.modules.credential.application.ports.in.user.AssignRoleUseCase;
import system.assistance.modules.credential.application.ports.in.user.CreateUserUseCase;
import system.assistance.modules.credential.application.ports.in.user.RegisterUserUseCase;
import system.assistance.modules.credential.application.ports.out.RoleRepositoryPort;
import system.assistance.modules.credential.domain.exceptions.BusinessRuleViolationException;
import system.assistance.modules.credential.domain.model.Role;
import system.assistance.modules.credential.infrastructure.in.web.dto.request.user.AssignRolRequest;
import system.assistance.modules.credential.infrastructure.in.web.dto.request.user.CreateUserRequest;
import system.assistance.modules.credential.infrastructure.in.web.dto.request.user.RegisterUserRequest;
import system.assistance.modules.credential.infrastructure.in.web.dto.response.user.AssignRoleResponse;
import system.assistance.modules.credential.infrastructure.in.web.dto.response.user.UserResponse;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;

@Service
public class registerUserService implements RegisterUserUseCase {

    private final CreateStudentUseCase createStudentUseCase;
    private final CreatePersonUseCase createPersonUseCase;
    private final CreateUserUseCase createUserUseCase;
    private final AssignRoleUseCase assignRoleUseCase;
    private final RoleRepositoryPort roleRepositoryPort;

    public registerUserService(
        CreateStudentUseCase createStudentUseCase,
        CreatePersonUseCase createPersonUseCase,
        CreateUserUseCase createUserUseCase,
        AssignRoleUseCase assignRoleUseCase,
        RoleRepositoryPort roleRepositoryPort
    ) {
        this.createStudentUseCase = createStudentUseCase;
        this.createPersonUseCase = createPersonUseCase;
        this.createUserUseCase = createUserUseCase;
        this.assignRoleUseCase = assignRoleUseCase;
        this.roleRepositoryPort = roleRepositoryPort;
    }

    @Override
    @Transactional
    public void register(RegisterUserRequest request) {
        RegisterUserRequest.PersonData person = request.person();
        RegisterUserRequest.StudentData student = request.student();
        RegisterUserRequest.AccountData account = request.account();

        boolean isStudent = person.type() == RegisterUserRequest.RegistrationType.ESTUDIANTE;

        // Validar la coherencia de los datos académicos
        if (isStudent && student == null) {
            throw new BusinessRuleViolationException(
                "Los datos del estudiante son obligatorios"
            );
        }

        if (!isStudent && student != null) {
            throw new BusinessRuleViolationException(
                "El visitante no debe proporcionar datos de estudiante"
            );
        }

        // Validar el límite de BCrypt
        if (account.password().getBytes(StandardCharsets.UTF_8).length > 80) {
            throw new BusinessRuleViolationException(
                "La contraseña no debe superar los 72 bytes"
            );
        }

        // Determinar el rol desde el servidor
        String roleName = switch (person.type()) {
            case ESTUDIANTE -> "ESTUDIANTE";
            case VISITANTE -> "VISITANTE";
        };

        Role role = roleRepositoryPort.findByName(roleName).orElseThrow(
            () -> new ResourceNotFoundException("El rol de registro no está configurado")
        );

        if (!Boolean.TRUE.equals(role.getActive())) {
            throw new ResourceNotFoundException(
                "El rol de registro no está activo"
            );
        }

        String email = account.email().trim().toLowerCase(Locale.ROOT);

        // Registrar estudiante si corresponde
        UUID studentId = null;

        if (isStudent) {

            CreateStudentRequest studentRequest = new CreateStudentRequest(
                student.career(),
                student.faculty(),
                StudentState.valueOf(student.state().name()),
                email,
                student.code()
            );

            StudentResponse studentResponse = createStudentUseCase.create(studentRequest);

            studentId = studentResponse.id();
        }

        // Registrar persona
        CreatePersonRequest personRequest = new CreatePersonRequest(
            person.name(),
            person.lastName(),
            person.dni(),
            null,
            person.gender(),
            person.phoneNumber(),
            person.type().name(),
            person.occupation(),
            studentId
        );
        PersonResponse personResponse = createPersonUseCase.execute(personRequest);

        // Registrar usuario
        CreateUserRequest userRequest = new CreateUserRequest(
            email,
            account.password(),
            true,
            personResponse.id()
        );

        UserResponse userResponse = createUserUseCase.create(userRequest);

        // Asignar rol
        AssignRolRequest roleRequest = new AssignRolRequest(Set.of(role.getId()));

        AssignRoleResponse roleResponse = assignRoleUseCase.assign(
            userResponse.id(),
            roleRequest
        );

        // Garantizar que el rol fue asignado
        if (!roleResponse.assigned().contains(role.getId())) {
            throw new BusinessRuleViolationException(
                "No se pudo asignar el rol al usuario"
            );
        }
    }
}
