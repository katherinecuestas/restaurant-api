package com.saborespacifico.restaurant_api.controller;

import com.saborespacifico.restaurant_api.dto.request.MenuRequest;
import com.saborespacifico.restaurant_api.dto.response.ApiResponse;
import com.saborespacifico.restaurant_api.dto.response.MenuResponse;
import com.saborespacifico.restaurant_api.service.MenuService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/menus")
@CrossOrigin(origins = "*")
public class MenuController {

    @Autowired
    private MenuService menuService;

    @GetMapping
    public ResponseEntity<List<MenuResponse>> listarTodos() {
        List<MenuResponse> menus = menuService.listarTodosLosMenus();
        return ResponseEntity.ok(menus);
    }

    @GetMapping("/vigentes")
    public ResponseEntity<List<MenuResponse>> listarVigentes() {
        List<MenuResponse> menus = menuService.listarMenusVigentes();
        return ResponseEntity.ok(menus);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MenuResponse> obtenerPorId(@PathVariable Long id) {
        MenuResponse menu = menuService.obtenerMenuPorId(id);
        return ResponseEntity.ok(menu);
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<MenuResponse>> crear(@Valid @RequestBody MenuRequest request) {
        ApiResponse<MenuResponse> response = menuService.crearMenu(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<MenuResponse>> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody MenuRequest request) {
        ApiResponse<MenuResponse> response = menuService.actualizarMenu(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<String>> eliminar(@PathVariable Long id) {
        ApiResponse<String> response = menuService.eliminarMenu(id);
        return ResponseEntity.ok(response);
    }
}