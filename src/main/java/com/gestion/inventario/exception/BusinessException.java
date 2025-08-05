package com.gestion.inventario.exception;

import org.springframework.http.HttpStatus;

public class BusinessException extends RuntimeException {

    private final int errorCode;
    private final int status;
    private final HttpStatus httpStatus;

    public BusinessException(CustomError error) {
        super(error.getMessage());
        this.errorCode = error.getErrorCode();
        this.httpStatus = error.getHttpStatus();
        this.status = error.getStatus();
    }

    public int getErrorCode() { return errorCode; }
    public int getStatus() { return status; }
    public HttpStatus getHttpStatus() { return httpStatus; }
}
