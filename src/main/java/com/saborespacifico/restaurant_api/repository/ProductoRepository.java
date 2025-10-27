package com.saborespacifico.restaurant_api.repository;

import com.saborespacifico.restaurant_api.domain.entity.Producto;
import com.saborespacifico.restaurant_api.domain.enums.EstadoProducto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    // Buscar productos por categoría
    List<Producto> findByCategoriaIdCategoria(Long idCategoria);

    // Buscar productos por estado
    List<Producto> findByEstadoProducto(EstadoProducto estadoProducto);

    // Buscar productos disponibles
    @Query("SELECT p FROM Producto p WHERE p.estadoProducto = 'DISPONIBLE'")
    List<Producto> findAllDisponibles();

    // Buscar por nombre (búsqueda parcial)
    @Query("SELECT p FROM Producto p WHERE LOWER(p.nombreProducto) LIKE LOWER(CONCAT('%', :nombre, '%'))")
    List<Producto> buscarPorNombre(@Param("nombre") String nombre);

    // Buscar por categoría y estado
    List<Producto> findByCategoriaIdCategoriaAndEstadoProducto(Long idCategoria, EstadoProducto estadoProducto);
}
