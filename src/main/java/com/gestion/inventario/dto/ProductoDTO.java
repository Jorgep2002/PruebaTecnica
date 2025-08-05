package com.gestion.inventario.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductoDTO {

    private String id;
    private String nombreProducto;
    private Double montoTotalProducto;
    private Double precioProducto;

}
