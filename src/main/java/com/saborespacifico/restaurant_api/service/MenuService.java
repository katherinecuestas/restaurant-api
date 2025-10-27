package com.saborespacifico.restaurant_api.service;

import com.saborespacifico.restaurant_api.dto.request.MenuRequest;
import com.saborespacifico.restaurant_api.dto.response.ApiResponse;
import com.saborespacifico.restaurant_api.dto.response.MenuResponse;
import java.util.List;

public interface MenuService {

    ApiResponse<MenuResponse> crearMenu(MenuRequest request);

    ApiResponse<MenuResponse> actualizarMenu(Long id, MenuRequest request);

    ApiResponse<String> eliminarMenu(Long id);

    MenuResponse obtenerMenuPorId(Long id);

    List<MenuResponse> listarTodosLosMenus();

    List<MenuResponse> listarMenusVigentes();
}