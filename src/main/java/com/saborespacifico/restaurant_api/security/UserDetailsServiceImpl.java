package com.saborespacifico.restaurant_api.service.impl;

import com.saborespacifico.restaurant_api.domain.entity.Persona;
import com.saborespacifico.restaurant_api.domain.enums.EstadoPersona;
import com.saborespacifico.restaurant_api.repository.PersonaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Collections;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    private PersonaRepository personaRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        System.out.println("═══════════════════════════════════");
        System.out.println("=== UserDetailsService ===");
        System.out.println("Buscando usuario: '" + username + "'");

        Persona persona = personaRepository
                .findByUsuarioAndEstadoPersona(username, EstadoPersona.ACTIVO)
                .orElseThrow(() -> {
                    System.out.println("✗ Usuario NO encontrado o no está ACTIVO");
                    return new UsernameNotFoundException("Usuario no encontrado: " + username);
                });

        System.out.println("✓ Usuario encontrado: " + persona.getUsuario());
        System.out.println("✓ Estado: " + persona.getEstadoPersona());
        System.out.println("✓ Rol: " + persona.getRol().getNombreRol());
        System.out.println("✓ Hash en BD: " + persona.getContrasenia().substring(0, 30) + "...");
        System.out.println("═══════════════════════════════════");

        Collection<? extends GrantedAuthority> authorities =
                Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + persona.getRol().getNombreRol()));

        return User.builder()
                .username(persona.getUsuario())
                .password(persona.getContrasenia())
                .authorities(authorities)
                .accountExpired(false)
                .accountLocked(false)
                .credentialsExpired(false)
                .disabled(false)
                .build();
    }
}