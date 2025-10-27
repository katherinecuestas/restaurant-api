package com.saborespacifico.restaurant_api.dto.response;

public class LoginResponse {

    private String token;
    private String tipo = "Bearer";
    private Long idPersona;
    private String usuario;
    private String nombreCompleto;
    private String email;
    private String rol;

    public LoginResponse() {
    }

    public LoginResponse(String token, String tipo, Long idPersona, String usuario,
                         String nombreCompleto, String email, String rol) {
        this.token = token;
        this.tipo = tipo;
        this.idPersona = idPersona;
        this.usuario = usuario;
        this.nombreCompleto = nombreCompleto;
        this.email = email;
        this.rol = rol;
    }

    // Getters y Setters
    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Long getIdPersona() {
        return idPersona;
    }

    public void setIdPersona(Long idPersona) {
        this.idPersona = idPersona;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    // Builder
    public static LoginResponseBuilder builder() {
        return new LoginResponseBuilder();
    }

    public static class LoginResponseBuilder {
        private String token;
        private String tipo = "Bearer";
        private Long idPersona;
        private String usuario;
        private String nombreCompleto;
        private String email;
        private String rol;

        public LoginResponseBuilder token(String token) {
            this.token = token;
            return this;
        }

        public LoginResponseBuilder tipo(String tipo) {
            this.tipo = tipo;
            return this;
        }

        public LoginResponseBuilder idPersona(Long idPersona) {
            this.idPersona = idPersona;
            return this;
        }

        public LoginResponseBuilder usuario(String usuario) {
            this.usuario = usuario;
            return this;
        }

        public LoginResponseBuilder nombreCompleto(String nombreCompleto) {
            this.nombreCompleto = nombreCompleto;
            return this;
        }

        public LoginResponseBuilder email(String email) {
            this.email = email;
            return this;
        }

        public LoginResponseBuilder rol(String rol) {
            this.rol = rol;
            return this;
        }

        public LoginResponse build() {
            return new LoginResponse(token, tipo, idPersona, usuario, nombreCompleto, email, rol);
        }
    }
}