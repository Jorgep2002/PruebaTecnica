package com.gestion.inventario.controller;

import com.gestion.inventario.dto.ApiResponse;
import com.gestion.inventario.dto.ProductoDTO;
import com.gestion.inventario.dto.RegistroVentaDTO;
import com.gestion.inventario.service.InventarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/inventario")
public class InventarioController {

    @Autowired
    private InventarioService inventarioService;

    @PostMapping("/productos")
    public ApiResponse<ProductoDTO> crearProducto(@RequestBody ProductoDTO productoDTO) {
        return inventarioService.guardarProducto(productoDTO);
    }

    @PostMapping("/ventas")
    public ApiResponse<RegistroVentaDTO> registrarVenta(@RequestBody RegistroVentaDTO registroVentaDTO) {
        return inventarioService.registrarVenta(registroVentaDTO);
    }
}
