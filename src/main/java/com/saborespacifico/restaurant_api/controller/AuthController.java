package com.saborespacifico.restaurant_api.controller;

import com.saborespacifico.restaurant_api.domain.entity.Persona;
import com.saborespacifico.restaurant_api.domain.enums.EstadoPersona;
import com.saborespacifico.restaurant_api.dto.request.LoginRequest;
import com.saborespacifico.restaurant_api.dto.request.RegisterRequest;
import com.saborespacifico.restaurant_api.dto.response.ApiResponse;
import com.saborespacifico.restaurant_api.dto.response.LoginResponse;
import com.saborespacifico.restaurant_api.repository.PersonaRepository;
import com.saborespacifico.restaurant_api.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private AuthService authService;

    // ⬇️ AGREGAR ESTAS DOS INYECCIONES
    @Autowired
    private PersonaRepository personaRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        LoginResponse response = authService.login(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<String>> register(@Valid @RequestBody RegisterRequest request) {
        ApiResponse<String> response = authService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/logout")
    public ResponseEntity<ApiResponse<String>> logout(@RequestHeader("Authorization") String token) {
        ApiResponse<String> response = authService.logout(token);
        return ResponseEntity.ok(response);
    }

    // ⬇️ MÉTODO DE DEBUG TEMPORAL
    @PostMapping("/debug-password")
    public ResponseEntity<?> debugPassword(@RequestBody LoginRequest request) {
        try {
            // Buscar usuario
            Optional<Persona> personaOpt = personaRepository.findByUsuarioAndEstadoPersona(
                    request.getUsuario(),
                    EstadoPersona.ACTIVO
            );

            if (personaOpt.isEmpty()) {
                Map<String, Object> response = new HashMap<>();
                response.put("error", "Usuario no encontrado o inactivo");
                response.put("usuario_buscado", request.getUsuario());
                return ResponseEntity.ok(response);
            }

            Persona persona = personaOpt.get();

            // Verificar contraseña manualmente
            boolean matches = passwordEncoder.matches(
                    request.getContrasenia(),
                    persona.getContrasenia()
            );

            Map<String, Object> response = new HashMap<>();
            response.put("usuario", persona.getUsuario());
            response.put("contraseña_ingresada", request.getContrasenia());
            response.put("contraseña_en_bd", persona.getContrasenia().substring(0, Math.min(30, persona.getContrasenia().length())) + "...");
            response.put("longitud_contraseña", persona.getContrasenia().length());
            response.put("es_bcrypt", persona.getContrasenia().startsWith("$2a$") || persona.getContrasenia().startsWith("$2b$"));
            response.put("contraseña_coincide", matches);
            response.put("rol", persona.getRol().getNombreRol());

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("error", e.getMessage());
            response.put("tipo_error", e.getClass().getSimpleName());
            return ResponseEntity.ok(response);
        }
    }
}