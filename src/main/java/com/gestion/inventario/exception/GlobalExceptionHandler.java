package com.gestion.inventario.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.OffsetDateTime;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<Object> handleBusinessException(BusinessException ex) {
        Map<String, Object> body = Map.of(
                "statusCode", ex.getStatus(),
                "errorCode", ex.getErrorCode(),
                "message", ex.getMessage(),
                "timestamp", OffsetDateTime.now(),
                "errorType", ex.getClass().getSimpleName()
        );
        return new ResponseEntity<>(body, ex.getHttpStatus());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Object> handleGenericException(Exception ex) {
        Map<String, Object> body = Map.of(
                "statusCode", 500,
                "errorCode", 1000,
                "message", "Ocurrió un error interno, por favor contactar con el administrador.",
                "errorType", ex.getClass().getSimpleName(),
                "timestamp", OffsetDateTime.now()
        );
        return ResponseEntity.status(500).body(body);
    }
}
