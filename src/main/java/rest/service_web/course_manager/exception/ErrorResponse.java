package rest.service_web.course_manager.exception;

import java.time.LocalDateTime;

public record ErrorResponse(

                LocalDateTime timestamp,
                int status,
                String error,
                String code,
                String message,
                String path

) {
}