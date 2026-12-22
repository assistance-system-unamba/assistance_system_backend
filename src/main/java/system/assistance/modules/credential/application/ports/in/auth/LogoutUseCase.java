package system.assistance.modules.credential.application.ports.in.auth;

public interface LogoutUseCase {
    void logout(String refreshToken);
}
