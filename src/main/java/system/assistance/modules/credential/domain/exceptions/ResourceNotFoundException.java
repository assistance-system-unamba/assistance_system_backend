package system.assistance.modules.credential.domain.exceptions;

import system.assistance.shared.exception.BusinessRuleException;
import system.assistance.shared.exception.NotFoundException;

public class ResourceNotFoundException extends NotFoundException {
    public ResourceNotFoundException(String message) {
        super(message);
    }

    public ResourceNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
