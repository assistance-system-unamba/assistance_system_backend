package system.assistance.modules.credential.domain.exceptions;

import system.assistance.shared.exception.ConflictException;

public final class DuplicateException extends ConflictException {
    public DuplicateException(String message) {
        super(message);
    }

    public DuplicateException(String message, Throwable cause) {
        super(message, cause);
    }
}
