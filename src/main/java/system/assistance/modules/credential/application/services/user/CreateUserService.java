package system.assistance.modules.credential.application.services.user;

import org.springframework.stereotype.Service;
import system.assistance.modules.attendance.application.ports.out.PersonRepositoryPort;
import system.assistance.modules.credential.application.mapper.UserApplicationMapper;
import system.assistance.modules.credential.application.ports.in.user.CreateUserUseCase;
import system.assistance.modules.credential.application.ports.out.UserRepositoryPort;
import system.assistance.modules.credential.application.ports.out.auth.PasswordHasherPort;
import system.assistance.modules.credential.domain.exceptions.DuplicateException;
import system.assistance.modules.credential.domain.exceptions.ResourceNotFoundException;
import system.assistance.modules.credential.domain.model.User;
import system.assistance.modules.credential.infrastructure.in.web.dto.request.user.CreateUserRequest;
import system.assistance.modules.credential.infrastructure.in.web.dto.response.user.UserResponse;

import java.util.Locale;
import java.util.UUID;

@Service
public class CreateUserService implements CreateUserUseCase {

    private final UserRepositoryPort userRepositoryPort;
    private final PersonRepositoryPort personRepositoryPort;
    private final PasswordHasherPort passwordHasherPort;

    public CreateUserService(
            UserRepositoryPort userRepositoryPort,
            PersonRepositoryPort personRepositoryPort,
            PasswordHasherPort passwordHasherPort
    ) {
        this.userRepositoryPort = userRepositoryPort;
        this.personRepositoryPort = personRepositoryPort;
        this.passwordHasherPort = passwordHasherPort;
    }

    @Override
    public UserResponse create(CreateUserRequest request) {

        String email = request.email().trim().toLowerCase(Locale.ROOT);

        if (userRepositoryPort.existsByEmail(email)) {
            throw new DuplicateException("El correo electrónico ya está registrado");
        }

        if (userRepositoryPort.existByPersonId(request.personId())) {
            throw new DuplicateException("La persona ya se encuentra registrado");
        }

        if (!personRepositoryPort.existsById(request.personId())) {
            throw new ResourceNotFoundException("La persona no existe");
        }


        User user = new User(
                UUID.randomUUID(),
                email,
                passwordHasherPort.hash(request.password()),
                request.state(),
                request.personId(),
                null,
                null
        );

        return UserApplicationMapper.toResponse(userRepositoryPort.save(user));
    }
}
