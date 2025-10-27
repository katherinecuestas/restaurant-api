package com.saborespacifico.restaurant_api.service;

import com.saborespacifico.restaurant_api.dto.request.ProductoRequest;
import com.saborespacifico.restaurant_api.dto.response.ProductoResponse;
import com.saborespacifico.restaurant_api.dto.response.ApiResponse;
import java.util.List;

public interface ProductoService {

    ApiResponse<ProductoResponse> crearProducto(ProductoRequest request);

    ApiResponse<ProductoResponse> actualizarProducto(Long id, ProductoRequest request);

    ApiResponse<String> eliminarProducto(Long id);

    ProductoResponse obtenerProductoPorId(Long id);

    List<ProductoResponse> listarTodosLosProductos();

    List<ProductoResponse> listarProductosDisponibles();

    List<ProductoResponse> listarProductosPorCategoria(Long idCategoria);

    List<ProductoResponse> buscarProductosPorNombre(String nombre);
}