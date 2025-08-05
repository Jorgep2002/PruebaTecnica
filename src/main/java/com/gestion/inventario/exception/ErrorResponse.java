package com.gestion.inventario.exception;

import lombok.Getter;
import java.time.LocalDateTime;


@Getter
public class ErrorResponse {

    private int statusCode;
    private int errorCode;
    private String message;
    private String timestamp;

    public ErrorResponse(int statusCode, int errorCode, String message) {
        this.statusCode = statusCode;
        this.errorCode = errorCode;
        this.message = message;
        this.timestamp = LocalDateTime.now().toString();
    }
}
