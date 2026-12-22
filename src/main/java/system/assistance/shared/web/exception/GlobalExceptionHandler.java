package system.assistance.shared.web.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import system.assistance.shared.exception.*;
import system.assistance.shared.web.error.ApiError;
import system.assistance.shared.web.error.ApiFieldError;
import system.assistance.shared.web.response.ApiResponse;
import tools.jackson.databind.exc.InvalidFormatException;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    /**
     * Maneja recursos que no fueron encontrados.
     */
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ApiResponse<Void>> handleNotFound(NotFoundException ex) {
        return buildResponse(
                HttpStatus.NOT_FOUND,
                "RESOURCE_NOT_FOUND",
                ex.getMessage(),
                null
        );
    }

    /**
     * Maneja conflictos con el estado actual del recurso.
     */
    @ExceptionHandler(ConflictException.class)
    public ResponseEntity<ApiResponse<Void>> handleConflict(ConflictException ex) {
        return buildResponse(
                HttpStatus.CONFLICT,
                "CONFLICT",
                ex.getMessage(),
                null
        );
    }

    /**
     * Maneja reglas de negocio incumplidas.
     */
    @ExceptionHandler(BusinessRuleException.class)
    public ResponseEntity<ApiResponse<Void>> handleBusinessRule(BusinessRuleException ex) {
        return buildResponse(
                HttpStatus.UNPROCESSABLE_ENTITY,
                "BUSINESS_RULE_VIOLATION",
                ex.getMessage(),
                null
        );
    }

    /**
     * Maneja errores de autenticación generados por la aplicación.
     */
    @ExceptionHandler(UnauthorizedException.class)
    public ResponseEntity<ApiResponse<Void>> handleUnauthorized(
            UnauthorizedException ex
    ) {
        return buildResponse(
                HttpStatus.UNAUTHORIZED,
                "UNAUTHORIZED",
                ex.getMessage(),
                null
        );
    }

    /**
     * Maneja operaciones que el usuario no tiene permiso de realizar.
     */
    @ExceptionHandler(ForbiddenException.class)
    public ResponseEntity<ApiResponse<Void>> handleForbidden(ForbiddenException ex) {
        return buildResponse(
                HttpStatus.FORBIDDEN,
                "FORBIDDEN",
                ex.getMessage(),
                null
        );
    }

    /**
     * Maneja errores de persistencia o acceso a datos.
     */
    @ExceptionHandler(PersistenceException.class)
    public ResponseEntity<ApiResponse<Void>> handlePersistence(PersistenceException ex) {

        log.error(
                "Persistence error: {}",
                ex.getMessage(),
                ex
        );

        return buildResponse(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "PERSISTENCE_ERROR",
                "Ocurrió un error al procesar los datos",
                null
        );
    }

    /**
     * Maneja errores de autenticación generados por la aplicación.
     */
    @ExceptionHandler(AuthenticateException.class)
    public ResponseEntity<ApiResponse<Void>> handleAuthentication(
            AuthenticateException ex
    ) {

        return buildResponse(
                HttpStatus.UNAUTHORIZED,
                "AUTHENTICATION_ERROR",
                ex.getMessage(),
                null
        );
    }

    /**
     * Maneja errores de validación de DTOs.
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Void>> handleValidation(MethodArgumentNotValidException ex) {

        List<ApiFieldError> fields = ex.getBindingResult().getFieldErrors().stream().map(
            error -> new ApiFieldError(
                error.getField(),
                error.getDefaultMessage()
            )
        ).toList();

        return buildResponse(
                HttpStatus.BAD_REQUEST,
                "VALIDATION_ERROR",
                "Los datos enviados no son válidos",
                fields
        );
    }

    /**
     * Maneja errores de deserialización del cuerpo de la solicitud.
     */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiResponse<Void>> handleNotReadable(
            HttpMessageNotReadableException ex
    ) {

        if (ex.getCause() instanceof InvalidFormatException cause) {

            String field = cause.getPath().stream()
                    .map(reference -> reference.getPropertyName())
                    .filter(name -> name != null)
                    .reduce((parent, child) -> parent + "." + child)
                    .orElse("body");

            Class<?> targetType = cause.getTargetType();

            String message = "El valor proporcionado no es válido";

            if (UUID.class.equals(targetType)) {
                message = "Debe proporcionar un UUID válido";
            } else if (targetType != null && targetType.isEnum()) {
                message = "Los valores permitidos son: "
                        + Arrays.toString(targetType.getEnumConstants());
            }

            return buildResponse(
                    HttpStatus.BAD_REQUEST,
                    "VALIDATION_ERROR",
                    "Los datos enviados no son válidos",
                    List.of(new ApiFieldError(field, message))
            );
        }

        return buildResponse(
                HttpStatus.BAD_REQUEST,
                "INVALID_REQUEST_BODY",
                "El cuerpo de la solicitud no es válido",
                null
        );
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ApiResponse<Void>> handleTypeMismatch(
            MethodArgumentTypeMismatchException ex
    ) {
        Class<?> type = ex.getRequiredType();
        String parameter = "El parámetro '" + ex.getName() + "'";
        String message;

        if (Boolean.class.equals(type) || boolean.class.equals(type)) {
            message = parameter + " debe ser true o false";
        } else if (UUID.class.equals(type)) {
            message = parameter + " debe ser un UUID válido";
        } else if (Integer.class.equals(type) || int.class.equals(type)
                || Long.class.equals(type) || long.class.equals(type)) {
            message = parameter + " debe ser un número entero";
        } else if (Double.class.equals(type) || double.class.equals(type)
                || Float.class.equals(type) || float.class.equals(type)) {
            message = parameter + " debe ser un número válido";
        } else {
            message = parameter + " tiene un valor inválido";
        }

        return ResponseEntity.badRequest().body(
                ApiResponse.fail(
                        HttpStatus.BAD_REQUEST.value(),
                        message,
                        new ApiError("INVALID_PARAMETER", message, null)
                )
        );
    }

    /**
     * Maneja errores no controlados.
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Void>> handleUnexpected(Exception ex) {

        log.error("Unhandled exception", ex);

        return buildResponse(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "INTERNAL_ERROR",
                "Ocurrió un error inesperado",
                null
        );
    }

    // contruccion de respuesta de excepcion
    private ResponseEntity<ApiResponse<Void>> buildResponse(
            HttpStatus status,
            String code,
            String message,
            List<ApiFieldError> fields
    ) {

        ApiError error = new ApiError(
                code,
                message,
                fields
        );

        return ResponseEntity.status(status).body(
            ApiResponse.fail(
                status.value(),
                message,
                error
            )
        );
    }
}