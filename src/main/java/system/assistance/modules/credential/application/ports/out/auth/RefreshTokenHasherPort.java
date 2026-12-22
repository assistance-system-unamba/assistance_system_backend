package system.assistance.modules.credential.application.ports.out.auth;

public interface RefreshTokenHasherPort {
    String hash(String refreshToken);
}
