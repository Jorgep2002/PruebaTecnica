package com.gestion.inventario.exception.errors;

import com.gestion.inventario.exception.CustomError;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
public enum InventarioErrores implements CustomError {

    PRODUCTO_YA_EXISTE(1001, "El producto con el ID especificado ya existe", HttpStatus.CONFLICT),
    CANTIDAD_INVALIDA(1002, "Cantidad inválida (debe ser mayor a 0)", HttpStatus.BAD_REQUEST),
    PRODUCTO_NO_ENCONTRADO(1003, "Producto no encontrado", HttpStatus.NOT_FOUND),
    STOCK_INSUFICIENTE(1004, "Stock insuficiente", HttpStatus.UNPROCESSABLE_ENTITY);

    private final int errorCode;
    private final String message;
    private final HttpStatus httpStatus;

    @Override
    public int getStatus() {
        return httpStatus.value();
    }
}
