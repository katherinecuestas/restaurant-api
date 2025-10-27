package com.saborespacifico.restaurant_api.repository;

import com.saborespacifico.restaurant_api.domain.entity.MenuDetalle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MenuDetalleRepository extends JpaRepository<MenuDetalle, Long> {

    // Obtener todos los productos de un menú
    List<MenuDetalle> findByMenuIdMenu(Long idMenu);

    // Eliminar todos los detalles de un menú
    void deleteByMenuIdMenu(Long idMenu);
}