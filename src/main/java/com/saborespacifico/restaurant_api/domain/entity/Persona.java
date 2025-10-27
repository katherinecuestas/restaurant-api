package com.saborespacifico.restaurant_api.domain.entity;

import com.saborespacifico.restaurant_api.domain.enums.EstadoPersona;
import jakarta.persistence.*;

@Entity
@Table(name = "PERSONA")
public class Persona {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "persona_seq")
    @SequenceGenerator(name = "persona_seq", sequenceName = "SEQ_PERSONA", allocationSize = 10)
    @Column(name = "ID_PERSONA")
    private Long idPersona;

    @Column(name = "RUT")
    private Integer rut;

    @Column(name = "DV", length = 1)
    private String dv;

    @Column(name = "NOMBRES", nullable = false, length = 100)
    private String nombres;

    @Column(name = "APELLIDO_PATERNO", nullable = false, length = 50)
    private String apellidoPaterno;

    @Column(name = "APELLIDO_MATERNO", length = 50)
    private String apellidoMaterno;

    @Column(name = "EMAIL", length = 100)
    private String email;

    @Column(name = "TELEFONO")
    private Long telefono;

    @Column(name = "USUARIO", length = 25)
    private String usuario;

    // ✅ CORREGIDO: BCrypt necesita 60 caracteres mínimo
    @Column(name = "CONTRASENIA", length = 100)  // Era 25, ahora 100
    private String contrasenia;

    @Enumerated(EnumType.STRING)
    @Column(name = "ESTADO_PERSONA", nullable = false, length = 20)
    private EstadoPersona estadoPersona;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "ID_ROL", nullable = false)
    private Rol rol;

    // Constructores
    public Persona() {
    }

    public Persona(Long idPersona, Integer rut, String dv, String nombres, String apellidoPaterno,
                   String apellidoMaterno, String email, Long telefono, String usuario,
                   String contrasenia, EstadoPersona estadoPersona, Rol rol) {
        this.idPersona = idPersona;
        this.rut = rut;
        this.dv = dv;
        this.nombres = nombres;
        this.apellidoPaterno = apellidoPaterno;
        this.apellidoMaterno = apellidoMaterno;
        this.email = email;
        this.telefono = telefono;
        this.usuario = usuario;
        this.contrasenia = contrasenia;
        this.estadoPersona = estadoPersona;
        this.rol = rol;
    }

    // Getters y Setters
    public Long getIdPersona() {
        return idPersona;
    }

    public void setIdPersona(Long idPersona) {
        this.idPersona = idPersona;
    }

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

    public EstadoPersona getEstadoPersona() {
        return estadoPersona;
    }

    public void setEstadoPersona(EstadoPersona estadoPersona) {
        this.estadoPersona = estadoPersona;
    }

    public Rol getRol() {
        return rol;
    }

    public void setRol(Rol rol) {
        this.rol = rol;
    }

    // Builder Pattern (manual)
    public static PersonaBuilder builder() {
        return new PersonaBuilder();
    }

    public static class PersonaBuilder {
        private Long idPersona;
        private Integer rut;
        private String dv;
        private String nombres;
        private String apellidoPaterno;
        private String apellidoMaterno;
        private String email;
        private Long telefono;
        private String usuario;
        private String contrasenia;
        private EstadoPersona estadoPersona;
        private Rol rol;

        public PersonaBuilder idPersona(Long idPersona) {
            this.idPersona = idPersona;
            return this;
        }

        public PersonaBuilder rut(Integer rut) {
            this.rut = rut;
            return this;
        }

        public PersonaBuilder dv(String dv) {
            this.dv = dv;
            return this;
        }

        public PersonaBuilder nombres(String nombres) {
            this.nombres = nombres;
            return this;
        }

        public PersonaBuilder apellidoPaterno(String apellidoPaterno) {
            this.apellidoPaterno = apellidoPaterno;
            return this;
        }

        public PersonaBuilder apellidoMaterno(String apellidoMaterno) {
            this.apellidoMaterno = apellidoMaterno;
            return this;
        }

        public PersonaBuilder email(String email) {
            this.email = email;
            return this;
        }

        public PersonaBuilder telefono(Long telefono) {
            this.telefono = telefono;
            return this;
        }

        public PersonaBuilder usuario(String usuario) {
            this.usuario = usuario;
            return this;
        }

        public PersonaBuilder contrasenia(String contrasenia) {
            this.contrasenia = contrasenia;
            return this;
        }

        public PersonaBuilder estadoPersona(EstadoPersona estadoPersona) {
            this.estadoPersona = estadoPersona;
            return this;
        }

        public PersonaBuilder rol(Rol rol) {
            this.rol = rol;
            return this;
        }

        public Persona build() {
            return new Persona(idPersona, rut, dv, nombres, apellidoPaterno, apellidoMaterno,
                    email, telefono, usuario, contrasenia, estadoPersona, rol);
        }
    }
}