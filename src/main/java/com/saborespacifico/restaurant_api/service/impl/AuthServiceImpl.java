package com.saborespacifico.restaurant_api.service.impl;

import com.saborespacifico.restaurant_api.domain.entity.Persona;
import com.saborespacifico.restaurant_api.domain.entity.Rol;
import com.saborespacifico.restaurant_api.domain.enums.EstadoPersona;
import com.saborespacifico.restaurant_api.dto.request.LoginRequest;
import com.saborespacifico.restaurant_api.dto.request.RegisterRequest;
import com.saborespacifico.restaurant_api.dto.response.ApiResponse;
import com.saborespacifico.restaurant_api.dto.response.LoginResponse;
import com.saborespacifico.restaurant_api.exception.BadRequestException;
import com.saborespacifico.restaurant_api.exception.ResourceNotFoundException;
import com.saborespacifico.restaurant_api.repository.PersonaRepository;
import com.saborespacifico.restaurant_api.repository.RolRepository;
import com.saborespacifico.restaurant_api.security.JwtTokenProvider;
import com.saborespacifico.restaurant_api.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private PersonaRepository personaRepository;

    @Autowired
    private RolRepository rolRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtTokenProvider tokenProvider;

    @Override
    @Transactional(readOnly = true)
    public LoginResponse login(LoginRequest request) {
        // ========== LOGS DE DEBUG ==========
        System.out.println("═══════════════════════════════════");
        System.out.println("=== INTENTO DE LOGIN ===");
        System.out.println("Usuario recibido: '" + request.getUsuario() + "'");
        System.out.println("Contraseña recibida: '" + request.getContrasenia() + "'");
        System.out.println("Longitud contraseña: " + request.getContrasenia().length());

        // Verificar que el usuario existe
        Optional<Persona> personaOpt = personaRepository.findByUsuarioAndEstadoPersona(
                request.getUsuario(),
                EstadoPersona.ACTIVO
        );

        System.out.println("Usuario encontrado: " + personaOpt.isPresent());
        if (personaOpt.isPresent()) {
            Persona p = personaOpt.get();
            System.out.println("Hash en BD: " + p.getContrasenia().substring(0, 20) + "...");
            System.out.println("Verificando contraseña manualmente...");
            boolean matches = passwordEncoder.matches(request.getContrasenia(), p.getContrasenia());
            System.out.println("¿Coincide manualmente?: " + matches);
        }
        System.out.println("═══════════════════════════════════");

        try {
            // Autenticar con Spring Security
            System.out.println("Intentando autenticar con Spring Security...");
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.getUsuario(),
                            request.getContrasenia()
                    )
            );

            System.out.println("✓ Autenticación exitosa");

            SecurityContextHolder.getContext().setAuthentication(authentication);

            // Generar token JWT
            String token = tokenProvider.generateToken(authentication);

            // Obtener datos del usuario
            Persona persona = personaRepository.findByUsuario(request.getUsuario())
                    .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));

            // Construir respuesta
            return LoginResponse.builder()
                    .token(token)
                    .tipo("Bearer")
                    .idPersona(persona.getIdPersona())
                    .usuario(persona.getUsuario())
                    .nombreCompleto(persona.getNombres() + " " + persona.getApellidoPaterno())
                    .email(persona.getEmail())
                    .rol(persona.getRol().getNombreRol())
                    .build();

        } catch (Exception e) {
            System.out.println("✗ Error en autenticación: " + e.getClass().getSimpleName());
            System.out.println("✗ Mensaje: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }

    @Override
    @Transactional
    public ApiResponse<String> register(RegisterRequest request) {
        // Validar que el usuario no exista
        if (personaRepository.existsByUsuario(request.getUsuario())) {
            throw new BadRequestException("El usuario ya existe");
        }

        // Validar que el email no exista
        if (personaRepository.existsByEmail(request.getEmail())) {
            throw new BadRequestException("El email ya está registrado");
        }

        // Validar que el RUT no exista
        if (personaRepository.existsByRut(request.getRut())) {
            throw new BadRequestException("El RUT ya está registrado");
        }

        // Obtener rol de CLIENTE por defecto (puedes cambiarlo a ADMIN para pruebas)
        Rol rolCliente = rolRepository.findByNombreRol("CLIENTE")
                .orElseThrow(() -> new ResourceNotFoundException("Rol CLIENTE no encontrado"));

        // Crear nueva persona
        Persona persona = Persona.builder()
                .rut(request.getRut())
                .dv(request.getDv())
                .nombres(request.getNombres())
                .apellidoPaterno(request.getApellidoPaterno())
                .apellidoMaterno(request.getApellidoMaterno())
                .email(request.getEmail())
                .telefono(request.getTelefono())
                .usuario(request.getUsuario())
                .contrasenia(passwordEncoder.encode(request.getContrasenia())) // Encriptar contraseña
                .estadoPersona(EstadoPersona.ACTIVO)
                .rol(rolCliente)
                .build();

        personaRepository.save(persona);

        return ApiResponse.success("Usuario registrado exitosamente", "Usuario: " + persona.getUsuario());
    }

    @Override
    public ApiResponse<String> logout(String token) {
        SecurityContextHolder.clearContext();
        return ApiResponse.success("Sesión cerrada exitosamente", null);
    }
}