package system.assistance.modules.credential.application.services.user;

import org.springframework.stereotype.Service;
import system.assistance.modules.credential.application.mapper.UserApplicationMapper;
import system.assistance.modules.credential.application.ports.in.user.ListUserUseCase;
import system.assistance.modules.credential.application.ports.out.UserRepositoryPort;
import system.assistance.modules.credential.infrastructure.in.web.dto.response.user.UserResponse;

import java.util.List;

@Service
public class ListUserService implements ListUserUseCase {

    private final UserRepositoryPort userRepositoryPort;

    public ListUserService(UserRepositoryPort userRepositoryPort) {
        this.userRepositoryPort = userRepositoryPort;
    }

    @Override
    public List<UserResponse> findAll() {
        return userRepositoryPort.findAll().stream().map(
                UserApplicationMapper::toResponse
        ).toList();
    }
}
