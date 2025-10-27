package com.saborespacifico.restaurant_api.service.impl;

import com.saborespacifico.restaurant_api.domain.entity.Categoria;
import com.saborespacifico.restaurant_api.domain.entity.Producto;
import com.saborespacifico.restaurant_api.domain.enums.EstadoProducto;
import com.saborespacifico.restaurant_api.dto.request.ProductoRequest;
import com.saborespacifico.restaurant_api.dto.response.ApiResponse;
import com.saborespacifico.restaurant_api.dto.response.ProductoResponse;
import com.saborespacifico.restaurant_api.exception.ResourceNotFoundException;
import com.saborespacifico.restaurant_api.repository.CategoriaRepository;
import com.saborespacifico.restaurant_api.repository.ProductoRepository;
import com.saborespacifico.restaurant_api.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductoServiceImpl implements ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Override
    @Transactional
    public ApiResponse<ProductoResponse> crearProducto(ProductoRequest request) {
        // Validar que la categoría exista
        Categoria categoria = categoriaRepository.findById(request.getIdCategoria())
                .orElseThrow(() -> new ResourceNotFoundException("Categoría no encontrada"));

        // Crear producto
        Producto producto = Producto.builder()
                .nombreProducto(request.getNombreProducto())
                .descripcionProducto(request.getDescripcionProducto())
                .precioVenta(request.getPrecioVenta())
                .costoProducto(request.getCostoProducto())
                .estadoProducto(EstadoProducto.DISPONIBLE)
                .categoria(categoria)
                .build();

        Producto productoGuardado = productoRepository.save(producto);

        return ApiResponse.success(
                "Producto creado exitosamente",
                mapToResponse(productoGuardado)
        );
    }

    @Override
    @Transactional
    public ApiResponse<ProductoResponse> actualizarProducto(Long id, ProductoRequest request) {
        // Buscar producto existente
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado"));

        // Validar categoría
        Categoria categoria = categoriaRepository.findById(request.getIdCategoria())
                .orElseThrow(() -> new ResourceNotFoundException("Categoría no encontrada"));

        // Actualizar campos
        producto.setNombreProducto(request.getNombreProducto());
        producto.setDescripcionProducto(request.getDescripcionProducto());
        producto.setPrecioVenta(request.getPrecioVenta());
        producto.setCostoProducto(request.getCostoProducto());
        producto.setCategoria(categoria);

        Producto productoActualizado = productoRepository.save(producto);

        return ApiResponse.success(
                "Producto actualizado exitosamente",
                mapToResponse(productoActualizado)
        );
    }

    @Override
    @Transactional
    public ApiResponse<String> eliminarProducto(Long id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado"));

        // Cambiar estado en lugar de eliminar físicamente
        producto.setEstadoProducto(EstadoProducto.DESCONTINUADO);
        productoRepository.save(producto);

        return ApiResponse.success("Producto eliminado exitosamente", null);
    }

    @Override
    @Transactional(readOnly = true)
    public ProductoResponse obtenerProductoPorId(Long id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado"));

        return mapToResponse(producto);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductoResponse> listarTodosLosProductos() {
        return productoRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductoResponse> listarProductosDisponibles() {
        return productoRepository.findAllDisponibles().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductoResponse> listarProductosPorCategoria(Long idCategoria) {
        // Validar que la categoría exista
        categoriaRepository.findById(idCategoria)
                .orElseThrow(() -> new ResourceNotFoundException("Categoría no encontrada"));

        return productoRepository.findByCategoriaIdCategoria(idCategoria).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductoResponse> buscarProductosPorNombre(String nombre) {
        return productoRepository.buscarPorNombre(nombre).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // Método auxiliar para mapear Entidad → DTO
    private ProductoResponse mapToResponse(Producto producto) {
        return ProductoResponse.builder()
                .idProducto(producto.getIdProducto())
                .nombreProducto(producto.getNombreProducto())
                .descripcionProducto(producto.getDescripcionProducto())
                .precioVenta(producto.getPrecioVenta())
                .costoProducto(producto.getCostoProducto())
                .estadoProducto(producto.getEstadoProducto().name())
                .idCategoria(producto.getCategoria().getIdCategoria())
                .nombreCategoria(producto.getCategoria().getNombreCategoria())
                .build();
    }
}