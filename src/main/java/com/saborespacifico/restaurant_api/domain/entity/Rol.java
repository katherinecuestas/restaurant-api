package com.saborespacifico.restaurant_api.domain.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "ROL")
@Getter
@Setter

@Builder

public class Rol {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "rol_seq")
    @SequenceGenerator(name = "rol_seq", sequenceName = "SEQ_ROL", allocationSize = 10)
    @Column(name = "ID_ROL")
    private Long idRol;

    @Column(name = "NOMBRE_ROL", nullable = false, length = 30)
    private String nombreRol;

    @Column(name = "DESCRIPCION_ROL", nullable = false, length = 200)
    private String descripcionRol;

    @Column(name = "ESTADO", nullable = false, length = 20)
    private String estado;

    public Rol() {
    }

    public Rol(Long idRol, String nombreRol, String descripcionRol, String estado) {
        this.idRol = idRol;
        this.nombreRol = nombreRol;
        this.descripcionRol = descripcionRol;
        this.estado = estado;
    }

    public Long getIdRol() {
        return idRol;
    }

    public void setIdRol(Long idRol) {
        this.idRol = idRol;
    }

    public String getNombreRol() {
        return nombreRol;
    }

    public void setNombreRol(String nombreRol) {
        this.nombreRol = nombreRol;
    }

    public String getDescripcionRol() {
        return descripcionRol;
    }

    public void setDescripcionRol(String descripcionRol) {
        this.descripcionRol = descripcionRol;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
