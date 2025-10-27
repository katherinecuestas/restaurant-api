package com.saborespacifico.restaurant_api.service.impl;

import com.saborespacifico.restaurant_api.domain.entity.Menu;
import com.saborespacifico.restaurant_api.domain.entity.MenuDetalle;
import com.saborespacifico.restaurant_api.domain.entity.Producto;
import com.saborespacifico.restaurant_api.dto.request.MenuRequest;
import com.saborespacifico.restaurant_api.dto.response.ApiResponse;
import com.saborespacifico.restaurant_api.dto.response.MenuResponse;
import com.saborespacifico.restaurant_api.exception.ResourceNotFoundException;
import com.saborespacifico.restaurant_api.repository.MenuDetalleRepository;
import com.saborespacifico.restaurant_api.repository.MenuRepository;
import com.saborespacifico.restaurant_api.repository.ProductoRepository;
import com.saborespacifico.restaurant_api.service.MenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MenuServiceImpl implements MenuService {

    @Autowired
    private MenuRepository menuRepository;

    @Autowired
    private MenuDetalleRepository menuDetalleRepository;

    @Autowired
    private ProductoRepository productoRepository;

    @Override
    @Transactional
    public ApiResponse<MenuResponse> crearMenu(MenuRequest request) {
        // Crear menú
        Menu menu = Menu.builder()
                .nombreMenu(request.getNombreMenu())
                .descripcionMenu(request.getDescripcionMenu())
                .precioMenu(request.getPrecioMenu())
                .fechaInicioVigencia(request.getFechaInicioVigencia())
                .fechaFinVigencia(request.getFechaFinVigencia())
                .build();

        Menu menuGuardado = menuRepository.save(menu);

        // Agregar productos al menú
        for (MenuRequest.MenuProductoRequest productoRequest : request.getProductos()) {
            Producto producto = productoRepository.findById(productoRequest.getIdProducto())
                    .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado: " + productoRequest.getIdProducto()));

            MenuDetalle detalle = MenuDetalle.builder()
                    .menu(menuGuardado)
                    .producto(producto)
                    .cantidadProducto(productoRequest.getCantidad())
                    .build();

            menuDetalleRepository.save(detalle);
        }

        return ApiResponse.success(
                "Menú creado exitosamente",
                obtenerMenuPorId(menuGuardado.getIdMenu())
        );
    }

    @Override
    @Transactional
    public ApiResponse<MenuResponse> actualizarMenu(Long id, MenuRequest request) {
        Menu menu = menuRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Menú no encontrado"));

        // Actualizar datos del menú
        menu.setNombreMenu(request.getNombreMenu());
        menu.setDescripcionMenu(request.getDescripcionMenu());
        menu.setPrecioMenu(request.getPrecioMenu());
        menu.setFechaInicioVigencia(request.getFechaInicioVigencia());
        menu.setFechaFinVigencia(request.getFechaFinVigencia());

        menuRepository.save(menu);

        // Eliminar productos antiguos
        menuDetalleRepository.deleteByMenuIdMenu(id);

        // Agregar nuevos productos
        for (MenuRequest.MenuProductoRequest productoRequest : request.getProductos()) {
            Producto producto = productoRepository.findById(productoRequest.getIdProducto())
                    .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado"));

            MenuDetalle detalle = MenuDetalle.builder()
                    .menu(menu)
                    .producto(producto)
                    .cantidadProducto(productoRequest.getCantidad())
                    .build();

            menuDetalleRepository.save(detalle);
        }

        return ApiResponse.success(
                "Menú actualizado exitosamente",
                obtenerMenuPorId(id)
        );
    }

    @Override
    @Transactional
    public ApiResponse<String> eliminarMenu(Long id) {
        Menu menu = menuRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Menú no encontrado"));

        menuDetalleRepository.deleteByMenuIdMenu(id);
        menuRepository.delete(menu);

        return ApiResponse.success("Menú eliminado exitosamente", null);
    }

    @Override
    @Transactional(readOnly = true)
    public MenuResponse obtenerMenuPorId(Long id) {
        Menu menu = menuRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Menú no encontrado"));

        return mapToResponse(menu);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MenuResponse> listarTodosLosMenus() {
        return menuRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<MenuResponse> listarMenusVigentes() {
        return menuRepository.findMenusVigentes().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // Método auxiliar para mapear
    private MenuResponse mapToResponse(Menu menu) {
        List<MenuDetalle> detalles = menuDetalleRepository.findByMenuIdMenu(menu.getIdMenu());

        List<MenuResponse.ProductoMenuResponse> productos = detalles.stream()
                .map(detalle -> MenuResponse.ProductoMenuResponse.builder()
                        .idProducto(detalle.getProducto().getIdProducto())
                        .nombreProducto(detalle.getProducto().getNombreProducto())
                        .cantidad(detalle.getCantidadProducto())
                        .build())
                .collect(Collectors.toList());

        LocalDate hoy = LocalDate.now();
        boolean vigente = menu.getFechaInicioVigencia() != null &&
                menu.getFechaFinVigencia() != null &&
                !hoy.isBefore(menu.getFechaInicioVigencia()) &&
                !hoy.isAfter(menu.getFechaFinVigencia());

        return MenuResponse.builder()
                .idMenu(menu.getIdMenu())
                .nombreMenu(menu.getNombreMenu())
                .descripcionMenu(menu.getDescripcionMenu())
                .precioMenu(menu.getPrecioMenu())
                .fechaInicioVigencia(menu.getFechaInicioVigencia())
                .fechaFinVigencia(menu.getFechaFinVigencia())
                .vigente(vigente)
                .productos(productos)
                .build();
    }
}
