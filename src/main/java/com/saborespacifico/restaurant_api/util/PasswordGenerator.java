package com.saborespacifico.restaurant_api.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordGenerator {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        // Cambia "admin123" por la contraseña que quieras usar
        String password = "admin123";
        String encrypted = encoder.encode(password);

        System.out.println("Contraseña original: " + password);
        System.out.println("Contraseña encriptada: " + encrypted);
        System.out.println("\nCopia esta contraseña encriptada a tu BD:");
        System.out.println(encrypted);
    }
}
