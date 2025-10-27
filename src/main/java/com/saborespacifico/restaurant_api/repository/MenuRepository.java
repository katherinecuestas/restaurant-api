package com.saborespacifico.restaurant_api.repository;

import com.saborespacifico.restaurant_api.domain.entity.Menu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface MenuRepository extends JpaRepository<Menu, Long> {

    // Buscar menús vigentes
    @Query("SELECT m FROM Menu m WHERE CURRENT_DATE BETWEEN m.fechaInicioVigencia AND m.fechaFinVigencia")
    List<Menu> findMenusVigentes();

    // Buscar por nombre
    List<Menu> findByNombreMenuContainingIgnoreCase(String nombreMenu);

    // Buscar menús por rango de fechas
    @Query("SELECT m FROM Menu m WHERE m.fechaInicioVigencia >= :fechaInicio AND m.fechaFinVigencia <= :fechaFin")
    List<Menu> findByRangoFechas(LocalDate fechaInicio, LocalDate fechaFin);
}