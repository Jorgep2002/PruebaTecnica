package com.gestion.inventario.exception;

import org.springframework.http.HttpStatus;

import java.io.Serializable;

public interface CustomError extends Serializable {

    int getErrorCode();
    String getMessage();
    int getStatus();
    HttpStatus getHttpStatus();
}
