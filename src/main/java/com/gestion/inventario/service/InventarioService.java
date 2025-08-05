package com.gestion.inventario.service;

import com.gestion.inventario.dto.ApiResponse;
import com.gestion.inventario.dto.ProductoDTO;
import com.gestion.inventario.dto.RegistroVentaDTO;
import com.gestion.inventario.exception.BusinessException;
import com.gestion.inventario.model.Producto;
import com.gestion.inventario.model.RegistroVenta;
import com.gestion.inventario.repository.ProductoRepository;
import com.gestion.inventario.repository.RegistroVentaRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import static com.gestion.inventario.exception.errors.InventarioErrores.*;

@Service
@RequiredArgsConstructor
public class InventarioService {

    private final ProductoRepository productoRepository;
    private final RegistroVentaRepository registroVentaRepository;
    private final ModelMapper modelMapper;

    public ApiResponse<ProductoDTO> guardarProducto(ProductoDTO productoDTO) {
        String idNormalizado = normalizarId(productoDTO.getId());
        if (productoRepository.existsById(idNormalizado)) {
            throw new BusinessException(PRODUCTO_YA_EXISTE);
        }

        productoDTO.setId(idNormalizado);
        Producto saved = productoRepository.save(mapToEntity(productoDTO));

        String mensaje = String.format(
                "Producto '%s' creado con stock inicial: %.0f",
                saved.getNombreProducto(),
                saved.getMontoTotalProducto()
        );

        return new ApiResponse<>(mensaje, mapToDTO(saved));
    }

    @Transactional
    public ApiResponse<RegistroVentaDTO> registrarVenta(RegistroVentaDTO registroVentaDTO) {
        validarCantidad(registroVentaDTO.getCantidad());

        Producto producto = obtenerProducto(registroVentaDTO.getProductoId());
        validarStockSuficiente(producto, registroVentaDTO.getCantidad());

        actualizarStock(producto, registroVentaDTO.getCantidad());
        RegistroVenta venta = crearYGuardarVenta(producto, registroVentaDTO.getCantidad());

        String mensaje = String.format(
                "Venta registrada. Stock actual del producto '%s': %.0f",
                producto.getNombreProducto(),
                producto.getMontoTotalProducto()
        );

        return new ApiResponse<>(mensaje, mapToDTO(venta));
    }


    private void validarCantidad(Integer cantidad) {
        if (cantidad == null || cantidad <= 0) {
            throw new BusinessException(CANTIDAD_INVALIDA);
        }
    }

    private Producto obtenerProducto(String productoId) {
        String idNormalizado = normalizarId(productoId);
        return productoRepository.findById(idNormalizado)
                .orElseThrow(() -> new BusinessException(PRODUCTO_NO_ENCONTRADO));
    }

    private void validarStockSuficiente(Producto producto, int cantidad) {
        if (producto.getMontoTotalProducto() < cantidad) {
            throw new BusinessException(STOCK_INSUFICIENTE);
        }
    }


    private void actualizarStock(Producto producto, int cantidadVendida) {
        int nuevoStock = (int) (producto.getMontoTotalProducto() - cantidadVendida);
        producto.setMontoTotalProducto((double) nuevoStock);
        productoRepository.save(producto);
    }

    private RegistroVenta crearYGuardarVenta(Producto producto, int cantidad) {
        RegistroVenta venta = RegistroVenta.builder()
                .producto(producto)
                .cantidad(cantidad)
                .build();
        return registroVentaRepository.save(venta);
    }


    private String normalizarId(String id) {
        if (id == null) throw new BusinessException(PRODUCTO_NO_ENCONTRADO);
        return id.trim();
    }

    private ProductoDTO mapToDTO(Producto producto) {
        return modelMapper.map(producto, ProductoDTO.class);
    }

    private RegistroVentaDTO mapToDTO(RegistroVenta venta) {
        return modelMapper.map(venta, RegistroVentaDTO.class);
    }

    private Producto mapToEntity(ProductoDTO dto) {
        return modelMapper.map(dto, Producto.class);
    }
}
