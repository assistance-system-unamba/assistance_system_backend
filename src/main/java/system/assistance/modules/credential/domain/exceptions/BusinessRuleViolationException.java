package system.assistance.modules.credential.domain.exceptions;

import system.assistance.shared.exception.BusinessRuleException;

public class BusinessRuleViolationException extends BusinessRuleException{

    public BusinessRuleViolationException(String message) {
        super(message);
    }

    public BusinessRuleViolationException(String message, Throwable cause) {
        super(message, cause);
    }
}
