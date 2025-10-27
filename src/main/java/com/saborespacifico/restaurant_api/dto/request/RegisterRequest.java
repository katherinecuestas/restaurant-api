package com.saborespacifico.restaurant_api.dto.request;

import jakarta.validation.constraints.*;

public class RegisterRequest {

    @NotNull(message = "El RUT es requerido")
    private Integer rut;

    @NotBlank(message = "El dígito verificador es requerido")
    @Size(max = 1)
    private String dv;

    @NotBlank(message = "El nombre es requerido")
    @Size(max = 100)
    private String nombres;

    @NotBlank(message = "El apellido paterno es requerido")
    @Size(max = 50)
    private String apellidoPaterno;

    @Size(max = 50)
    private String apellidoMaterno;

    @NotBlank(message = "El email es requerido")
    @Email(message = "Email inválido")
    private String email;

    @NotNull(message = "El teléfono es requerido")
    private Long telefono;

    @NotBlank(message = "El usuario es requerido")
    @Size(min = 4, max = 25, message = "El usuario debe tener entre 4 y 25 caracteres")
    private String usuario;

    @NotBlank(message = "La contraseña es requerida")
    @Size(min = 6, max = 25, message = "La contraseña debe tener entre 6 y 25 caracteres")
    private String contrasenia;

    // Constructor vacío
    public RegisterRequest() {
    }

    // Constructor completo
    public RegisterRequest(Integer rut, String dv, String nombres, String apellidoPaterno,
                           String apellidoMaterno, String email, Long telefono,
                           String usuario, String contrasenia) {
        this.rut = rut;
        this.dv = dv;
        this.nombres = nombres;
        this.apellidoPaterno = apellidoPaterno;
        this.apellidoMaterno = apellidoMaterno;
        this.email = email;
        this.telefono = telefono;
        this.usuario = usuario;
        this.contrasenia = contrasenia;
    }

    // Getters y Setters
    public Integer getRut() {
        return rut;
    }

    public void setRut(Integer rut) {
        this.rut = rut;
    }

    public String getDv() {
        return dv;
    }

    public void setDv(String dv) {
        this.dv = dv;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidoPaterno() {
        return apellidoPaterno;
    }

    public void setApellidoPaterno(String apellidoPaterno) {
        this.apellidoPaterno = apellidoPaterno;
    }

    public String getApellidoMaterno() {
        return apellidoMaterno;
    }

    public void setApellidoMaterno(String apellidoMaterno) {
        this.apellidoMaterno = apellidoMaterno;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Long getTelefono() {
        return telefono;
    }

    public void setTelefono(Long telefono) {
        this.telefono = telefono;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getContrasenia() {
        return contrasenia;
    }

    public void setContrasenia(String contrasenia) {
        this.contrasenia = contrasenia;
    }
}