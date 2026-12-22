package system.assistance.modules.credential.infrastructure.out.security;

import org.springframework.stereotype.Component;
import system.assistance.modules.credential.application.ports.out.auth.RefreshTokenHasherPort;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

@Component
public class Sha256RefreshTokenHasher implements RefreshTokenHasherPort {
    @Override
    public String hash(String refreshToken) {
        try {

            MessageDigest digest = MessageDigest.getInstance("SHA-256");

            byte[] hash = digest.digest(refreshToken.getBytes(StandardCharsets.UTF_8));

            return HexFormat.of().formatHex(hash);

        } catch (NoSuchAlgorithmException e) {

            throw new IllegalStateException(
                    "Algoritmo SHA-256 no disponible",
                    e
            );
        }
    }
}
