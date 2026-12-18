package rest.service_web.course_manager.exception;

import jakarta.persistence.EntityNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import tools.jackson.databind.exc.InvalidFormatException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.time.Clock;
import java.time.LocalDateTime;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

        private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

        // Horloge injectable pour les tests unitaires
        private final Clock clock;

        public GlobalExceptionHandler(Clock clock) {
                this.clock = clock;
        }

        private ResponseEntity<ErrorResponse> buildErrorResponse(
                        HttpStatus status, String code, String message, HttpServletRequest request) {

                ErrorResponse response = new ErrorResponse(
                                LocalDateTime.now(clock),
                                status.value(),
                                status.getReasonPhrase(),
                                code,
                                message,
                                request.getRequestURI());

                return ResponseEntity.status(status).body(response);
        }

        // 400 - Validation (@Valid)
        @ExceptionHandler(MethodArgumentNotValidException.class)
        public ResponseEntity<ErrorResponse> handleValidation(
                        MethodArgumentNotValidException ex, HttpServletRequest request) {

                String message = ex.getBindingResult().getFieldErrors().stream()
                                .map(e -> e.getField() + " : " + e.getDefaultMessage())
                                .collect(Collectors.joining(", "));

                return buildErrorResponse(HttpStatus.BAD_REQUEST, "VALIDATION_ERROR", message, request);
        }

        // 400 - JSON invalide ou mauvais type (ex: "Salut" dans un Integer)
        @ExceptionHandler(HttpMessageNotReadableException.class)
        public ResponseEntity<ErrorResponse> handleNotReadable(
                        HttpMessageNotReadableException ex, HttpServletRequest request) {

                String message = "Corps de requête invalide";

                if (ex.getCause() instanceof InvalidFormatException ife) {
                        String champ = ife.getPath().isEmpty()
                                        ? "inconnu"
                                        : ife.getPath().get(ife.getPath().size() - 1).getPropertyName();
                        String attendu = ife.getTargetType().getSimpleName();
                        message = "Le champ '" + champ + "' a une valeur invalide : '"
                                        + ife.getValue() + "' (type attendu : " + attendu + ")";
                }

                return buildErrorResponse(HttpStatus.BAD_REQUEST, "INVALID_FORMAT", message, request);
        }

        // 400 - Mauvais type dans l'URL (ex: /cours/abc)
        @ExceptionHandler(MethodArgumentTypeMismatchException.class)
        public ResponseEntity<ErrorResponse> handleTypeMismatch(
                        MethodArgumentTypeMismatchException ex, HttpServletRequest request) {

                String attendu = ex.getRequiredType() != null
                                ? ex.getRequiredType().getSimpleName()
                                : "inconnu";
                String message = "Le paramètre '" + ex.getName() + "' doit être de type " + attendu;

                return buildErrorResponse(HttpStatus.BAD_REQUEST, "TYPE_MISMATCH", message, request);
        }

        // 400 - Argument invalide
        @ExceptionHandler(IllegalArgumentException.class)
        public ResponseEntity<ErrorResponse> handleIllegalArgument(
                        IllegalArgumentException ex, HttpServletRequest request) {

                return buildErrorResponse(HttpStatus.BAD_REQUEST, "INVALID_ARGUMENT", ex.getMessage(), request);
        }

        // 404 - Ressource non trouvée
        @ExceptionHandler(EntityNotFoundException.class)
        public ResponseEntity<ErrorResponse> handleNotFound(
                        EntityNotFoundException ex, HttpServletRequest request) {

                return buildErrorResponse(HttpStatus.NOT_FOUND, "RESOURCE_NOT_FOUND", ex.getMessage(), request);
        }

        // 409 - Conflit d'intégrité en base
        @ExceptionHandler(DataIntegrityViolationException.class)
        public ResponseEntity<ErrorResponse> handleDataIntegrity(
                        DataIntegrityViolationException ex, HttpServletRequest request) {

                return buildErrorResponse(HttpStatus.CONFLICT, "DATA_CONFLICT",
                                "Cette opération provoque un conflit avec les données existantes.", request);
        }

        // 500 - Erreur inattendue (loguée pour ne pas perdre la stack trace)
        @ExceptionHandler(Exception.class)
        public ResponseEntity<ErrorResponse> handleGeneral(
                        Exception ex, HttpServletRequest request) {

                log.error("Erreur inattendue sur {}", request.getRequestURI(), ex);
                return buildErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR, "INTERNAL_SERVER_ERROR",
                                "Une erreur interne est survenue.", request);
        }
}