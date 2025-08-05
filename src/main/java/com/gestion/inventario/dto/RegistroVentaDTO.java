package com.gestion.inventario.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegistroVentaDTO {
    private Long id;
    private String productoId;
    private Integer cantidad;
}
