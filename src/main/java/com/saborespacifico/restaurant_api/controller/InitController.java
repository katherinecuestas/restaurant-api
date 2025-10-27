package com.saborespacifico.restaurant_api.controller;

import com.saborespacifico.restaurant_api.domain.entity.Persona;
import com.saborespacifico.restaurant_api.domain.entity.Rol;
import com.saborespacifico.restaurant_api.domain.enums.EstadoPersona;
import com.saborespacifico.restaurant_api.repository.PersonaRepository;
import com.saborespacifico.restaurant_api.repository.RolRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * Controlador temporal para inicializar/encriptar contraseñas
 * ⚠️ IMPORTANTE: Eliminar o comentar después de usar en producción
 */
@RestController
@RequestMapping("/api/init")
@CrossOrigin(origins = "*")
public class InitController {

    @Autowired
    private PersonaRepository personaRepository;

    @Autowired
    private RolRepository rolRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    /**
     * Endpoint para verificar el estado de las contraseñas
     * URL: GET http://localhost:8080/api/init/check-passwords
     */
    @GetMapping("/check-passwords")
    public String checkPasswords() {
        try {
            List<Persona> personas = personaRepository.findAll();
            int encrypted = 0;
            int plainText = 0;
            StringBuilder details = new StringBuilder();

            for (Persona persona : personas) {
                String password = persona.getContrasenia();
                if (password != null && (password.startsWith("$2a$") ||
                        password.startsWith("$2b$") || password.startsWith("$2y$"))) {
                    encrypted++;
                    details.append("✓ ").append(persona.getUsuario())
                            .append(" - Encriptada (").append(password.length()).append(" chars)\n");
                } else {
                    plainText++;
                    details.append("✗ ").append(persona.getUsuario())
                            .append(" - SIN ENCRIPTAR (").append(password != null ? password.length() : 0).append(" chars)\n");
                }
            }

            return String.format(
                    "═══════════════════════════════════════\n" +
                            "   ESTADO DE CONTRASEÑAS\n" +
                            "═══════════════════════════════════════\n" +
                            "Total usuarios: %d\n" +
                            "✓ Contraseñas encriptadas: %d\n" +
                            "✗ Contraseñas sin encriptar: %d\n" +
                            "═══════════════════════════════════════\n\n" +
                            "DETALLE POR USUARIO:\n" +
                            "%s\n" +
                            "%s",
                    personas.size(),
                    encrypted,
                    plainText,
                    details.toString(),
                    plainText > 0 ? "⚠️  ACCIÓN REQUERIDA: Ejecuta POST /api/init/encrypt-passwords" : "✓ ¡Todas las contraseñas están seguras!"
            );

        } catch (Exception e) {
            return "✗ Error al verificar contraseñas: " + e.getMessage();
        }
    }

    /**
     * Endpoint para encriptar todas las contraseñas que no estén en formato BCrypt
     * URL: POST http://localhost:8080/api/init/encrypt-passwords
     */
    @PostMapping("/encrypt-passwords")
    public String encryptAllPasswords() {
        try {
            List<Persona> personas = personaRepository.findAll();
            int count = 0;
            StringBuilder log = new StringBuilder();
            log.append("═══════════════════════════════════════\n");
            log.append("   PROCESO DE ENCRIPTACIÓN\n");
            log.append("═══════════════════════════════════════\n\n");

            for (Persona persona : personas) {
                String password = persona.getContrasenia();

                // Verificar si la contraseña ya está encriptada
                if (password != null && !password.startsWith("$2a$") &&
                        !password.startsWith("$2b$") && !password.startsWith("$2y$")) {

                    String originalPassword = password;

                    // Encriptar la contraseña
                    String encryptedPassword = passwordEncoder.encode(password);
                    persona.setContrasenia(encryptedPassword);
                    personaRepository.save(persona);
                    count++;

                    log.append(String.format("✓ Usuario: %s\n", persona.getUsuario()));
                    log.append(String.format("  - Original: %s (%d chars)\n", originalPassword, originalPassword.length()));
                    log.append(String.format("  - Encriptada: %s... (%d chars)\n\n",
                            encryptedPassword.substring(0, 20), encryptedPassword.length()));
                }
            }

            log.append("═══════════════════════════════════════\n");
            log.append(String.format("✓ COMPLETADO: %d de %d contraseñas encriptadas\n", count, personas.size()));
            log.append("═══════════════════════════════════════\n");

            if (count == 0) {
                log.append("\n✓ Todas las contraseñas ya estaban encriptadas\n");
            } else {
                log.append("\n✓ Ya puedes hacer login con las contraseñas originales\n");
            }

            return log.toString();

        } catch (Exception e) {
            return "✗ Error al encriptar contraseñas: " + e.getMessage() +
                    "\n\nStack trace: " + e.getStackTrace()[0];
        }
    }

    /**
     * Endpoint para crear un usuario de prueba con contraseña encriptada
     * URL: POST http://localhost:8080/api/init/create-test-user
     */
    @PostMapping("/create-test-user")
    public String createTestUser() {
        try {
            // Verificar si ya existe
            Optional<Persona> existingUser = personaRepository.findByUsuario("admin");
            if (existingUser.isPresent()) {
                return "⚠️  El usuario 'admin' ya existe\n" +
                        "Usuario: " + existingUser.get().getUsuario() + "\n" +
                        "Email: " + existingUser.get().getEmail();
            }

            // Buscar el rol ADMIN (asumiendo que existe con ID 1)
            Optional<Rol> rolAdmin = rolRepository.findById(1L);
            if (rolAdmin.isEmpty()) {
                return "✗ Error: No se encontró el rol ADMIN (ID: 1)\n" +
                        "Por favor, crea primero los roles en la base de datos";
            }

            Persona admin = new Persona();
            admin.setUsuario("admin");
            admin.setContrasenia(passwordEncoder.encode("admin123")); // Encriptado
            admin.setEmail("admin@restaurant.com");
            admin.setNombres("Administrador");
            admin.setApellidoPaterno("Sistema");
            admin.setApellidoMaterno("Test");
            admin.setEstadoPersona(EstadoPersona.ACTIVO);
            admin.setRol(rolAdmin.get());
            admin.setRut(11111111);
            admin.setDv("1");
            admin.setTelefono(999999999L);

            personaRepository.save(admin);

            return "═══════════════════════════════════════\n" +
                    "✓ USUARIO DE PRUEBA CREADO\n" +
                    "═══════════════════════════════════════\n" +
                    "Usuario: admin\n" +
                    "Contraseña: admin123\n" +
                    "Email: admin@restaurant.com\n" +
                    "Rol: " + rolAdmin.get().getNombreRol() + "\n" +
                    "═══════════════════════════════════════\n" +
                    "✓ Ya puedes hacer login con estas credenciales";

        } catch (Exception e) {
            return "✗ Error al crear usuario: " + e.getMessage() +
                    "\n\nDetalles: " + e.getClass().getSimpleName();
        }
    }

    /**
     * Endpoint para obtener información del sistema
     * URL: GET http://localhost:8080/api/init/info
     */
    @GetMapping("/info")
    public String getInfo() {
        try {
            long totalPersonas = personaRepository.count();
            long totalRoles = rolRepository.count();

            return "═══════════════════════════════════════\n" +
                    "   INFORMACIÓN DEL SISTEMA\n" +
                    "═══════════════════════════════════════\n" +
                    "Total de usuarios: " + totalPersonas + "\n" +
                    "Total de roles: " + totalRoles + "\n" +
                    "═══════════════════════════════════════\n" +
                    "\nENDPOINTS DISPONIBLES:\n" +
                    "GET  /api/init/info - Esta información\n" +
                    "GET  /api/init/check-passwords - Verificar estado\n" +
                    "POST /api/init/encrypt-passwords - Encriptar todas\n" +
                    "POST /api/init/create-test-user - Crear usuario admin\n" +
                    "═══════════════════════════════════════\n";
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
}