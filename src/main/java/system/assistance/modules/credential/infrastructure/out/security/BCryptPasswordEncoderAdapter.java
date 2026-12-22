package system.assistance.modules.credential.infrastructure.out.security;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import system.assistance.modules.credential.application.ports.out.auth.PasswordHasherPort;

@Component
public class BCryptPasswordEncoderAdapter implements PasswordHasherPort {

    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder(12);


    /* verifica una contraseña contra el hash almacenado */
    @Override
    public boolean matches(String rawPassword, String passwordHash) {
        return passwordEncoder.matches(
                rawPassword,
                passwordHash
        );
    }

    /* genera el hash de una contraseña, que utilizaremos en el registro y también en tu implementación actual de refresh token.*/
    @Override
    public String hash(String rawPassword) {
        return passwordEncoder.encode(rawPassword);
    }
}
