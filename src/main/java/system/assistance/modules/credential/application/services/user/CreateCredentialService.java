package system.assistance.modules.credential.application.services.user;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import system.assistance.modules.attendance.application.ports.out.PersonRepositoryPort;
import system.assistance.modules.attendance.application.ports.out.StudentRepositoryPort;
import system.assistance.modules.credential.application.ports.in.user.CreateCredentialUseCase;
import system.assistance.modules.credential.application.ports.out.UserRepositoryPort;
import system.assistance.modules.credential.application.ports.out.UserRoleRepositoryPort;
import system.assistance.modules.credential.infrastructure.in.web.dto.request.user.CreateCredentialRequest;

@Service
public class CreateCredentialService implements CreateCredentialUseCase {

    private final StudentRepositoryPort studentRepository;
    private final PersonRepositoryPort personRepository;
    private final UserRepositoryPort userRepository;
    private final UserRoleRepositoryPort userRoleRepository;

    public CreateCredentialService(
        StudentRepositoryPort studentRepository,
        PersonRepositoryPort personRepository,
        UserRepositoryPort userRepository,
        UserRoleRepositoryPort userRoleRepository
    ) {
        this.studentRepository = studentRepository;
        this.personRepository = personRepository;
        this.userRepository = userRepository;
        this.userRoleRepository = userRoleRepository;
    }

    @Override
    @Transactional
    public boolean execute(CreateCredentialRequest createCredentialRequest) {
        

        return false;
    }
}
