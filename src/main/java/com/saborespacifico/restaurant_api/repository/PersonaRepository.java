package com.saborespacifico.restaurant_api.repository;

import com.saborespacifico.restaurant_api.domain.entity.Persona;
import com.saborespacifico.restaurant_api.domain.enums.EstadoPersona;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface PersonaRepository extends JpaRepository<Persona, Long> {

    // Para el login
    Optional<Persona> findByUsuario(String usuario);

    Optional<Persona> findByEmail(String email);

    // Para validaciones
    boolean existsByUsuario(String usuario);

    boolean existsByEmail(String email);

    boolean existsByRut(Integer rut);

    // Buscar por usuario y estado (para login)
    Optional<Persona> findByUsuarioAndEstadoPersona(String usuario, EstadoPersona estadoPersona);
}