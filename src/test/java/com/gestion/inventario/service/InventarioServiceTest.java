package com.gestion.inventario.service;

import com.gestion.inventario.dto.ApiResponse;
import com.gestion.inventario.dto.RegistroVentaDTO;
import com.gestion.inventario.exception.BusinessException;
import com.gestion.inventario.model.Producto;
import com.gestion.inventario.model.RegistroVenta;
import com.gestion.inventario.repository.ProductoRepository;
import com.gestion.inventario.repository.RegistroVentaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.modelmapper.ModelMapper;

import java.util.Optional;

import static com.gestion.inventario.exception.errors.InventarioErrores.STOCK_INSUFICIENTE;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class InventarioServiceTest {

    private ProductoRepository productoRepository;
    private RegistroVentaRepository registroVentaRepository;
    private InventarioService inventarioService;

    @BeforeEach
    void setUp() {
        productoRepository = mock(ProductoRepository.class);
        registroVentaRepository = mock(RegistroVentaRepository.class);
        inventarioService = new InventarioService(productoRepository, registroVentaRepository, new ModelMapper());
    }

    @Test
    void ventaExitosa() {
        // Arrange
        Producto producto = new Producto("P101", "Café Sello Rojo 250g", 20.0, 5000.0);
        when(productoRepository.findById("P101")).thenReturn(Optional.of(producto));
        RegistroVenta ventaGuardada = RegistroVenta.builder()
                .id(1L)
                .producto(producto)
                .cantidad(5)
                .build();
        when(registroVentaRepository.save(any())).thenReturn(ventaGuardada);

        RegistroVentaDTO dto = new RegistroVentaDTO();
        dto.setProductoId("P101");
        dto.setCantidad(5);

        // Act
        ApiResponse<RegistroVentaDTO> respuesta = inventarioService.registrarVenta(dto);

        // Assert
        assertEquals("Venta registrada. Stock actual del producto 'Café Sello Rojo 250g': 15", respuesta.getMessage());
        assertEquals(15.0, producto.getMontoTotalProducto());
        verify(productoRepository).save(producto);
        verify(registroVentaRepository).save(any(RegistroVenta.class));
    }

    @Test
    void ventaFallidaPorStockInsuficiente() {
        // Arrange
        Producto producto = new Producto("P102", "Leche Alquería 1L", 10.0, 4500.0);
        when(productoRepository.findById("P102")).thenReturn(Optional.of(producto));

        RegistroVentaDTO dto = new RegistroVentaDTO();
        dto.setProductoId("P102");
        dto.setCantidad(11);

        // Act
        BusinessException ex = assertThrows(BusinessException.class, () ->
                inventarioService.registrarVenta(dto)
        );

        // Assert
        assertEquals(STOCK_INSUFICIENTE.getMessage(), ex.getMessage());
        assertEquals(10.0, producto.getMontoTotalProducto());
        verify(productoRepository, never()).save(producto);
        verify(registroVentaRepository, never()).save(any(RegistroVenta.class));
    }

    @Test
    void ventaQueAgotaStockExacto() {
        // Arrange
        Producto producto = new Producto("P103", "Pan Bimbo Artesano", 1.0, 4000.0);
        when(productoRepository.findById("P103")).thenReturn(Optional.of(producto));
        RegistroVenta ventaGuardada = RegistroVenta.builder()
                .id(2L)
                .producto(producto)
                .cantidad(1)
                .build();
        when(registroVentaRepository.save(any())).thenReturn(ventaGuardada);

        RegistroVentaDTO dto = new RegistroVentaDTO();
        dto.setProductoId("P103");
        dto.setCantidad(1);

        // Act
        ApiResponse<RegistroVentaDTO> respuesta = inventarioService.registrarVenta(dto);

        // Assert
        assertEquals("Venta registrada. Stock actual del producto 'Pan Bimbo Artesano': 0", respuesta.getMessage());
        assertEquals(0.0, producto.getMontoTotalProducto());
        verify(productoRepository).save(producto);
        verify(registroVentaRepository).save(any(RegistroVenta.class));
    }
}
