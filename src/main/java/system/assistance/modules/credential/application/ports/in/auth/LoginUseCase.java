package system.assistance.modules.credential.application.ports.in.auth;

import system.assistance.modules.credential.application.dto.comand.user.LoginCommand;
import system.assistance.modules.credential.application.dto.result.user.LoginResult;

public interface LoginUseCase {
    LoginResult login(LoginCommand command);
}
