package system.assistance.modules.credential.application.services.user;

import org.springframework.stereotype.Service;
import system.assistance.modules.credential.application.mapper.UserApplicationMapper;
import system.assistance.modules.credential.application.ports.in.user.GetUserUseCase;
import system.assistance.modules.credential.application.ports.out.UserRepositoryPort;
import system.assistance.modules.credential.domain.exceptions.ResourceNotFoundException;
import system.assistance.modules.credential.domain.model.User;
import system.assistance.modules.credential.infrastructure.in.web.dto.response.user.UserResponse;

import java.util.UUID;

@Service
public class GetUserService implements GetUserUseCase{

    private final UserRepositoryPort userRepositoryPort;

    public GetUserService(UserRepositoryPort userRepositoryPort) {
        this.userRepositoryPort = userRepositoryPort;
    }

    @Override
    public UserResponse getById(UUID userId) {
        User user = userRepositoryPort.findById(userId).orElseThrow(
                ()-> new ResourceNotFoundException("El usuario no existe")
        );

        return UserApplicationMapper.toResponse(user);
    }
}
