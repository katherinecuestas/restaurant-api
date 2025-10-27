package com.saborespacifico.restaurant_api.domain.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "MENU")

public class Menu {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "menu_seq")
    @SequenceGenerator(name = "menu_seq", sequenceName = "SEQ_MENU", allocationSize = 10)
    @Column(name = "ID_MENU")
    private Long idMenu;

    @Column(name = "FECHA_FIN_VIGENCIA")
    private LocalDate fechaFinVigencia;

    @Column(name = "FECHA_INICIO_VIGENCIA")
    private LocalDate fechaInicioVigencia;

    @Column(name = "NOMBRE_MENU", nullable = false, length = 50)
    private String nombreMenu;

    @Column(name = "DESCRIPCION_MENU", nullable = false, length = 200)
    private String descripcionMenu;

    @Column(name = "PRECIO_MENU", nullable = false)
    private Long precioMenu;

    public Menu() {
    }

    public Menu(Long idMenu, LocalDate fechaFinVigencia, LocalDate fechaInicioVigencia, String nombreMenu, String descripcionMenu, Long precioMenu) {
        this.idMenu = idMenu;
        this.fechaFinVigencia = fechaFinVigencia;
        this.fechaInicioVigencia = fechaInicioVigencia;
        this.nombreMenu = nombreMenu;
        this.descripcionMenu = descripcionMenu;
        this.precioMenu = precioMenu;
    }

    public Long getIdMenu() {
        return idMenu;
    }

    public void setIdMenu(Long idMenu) {
        this.idMenu = idMenu;
    }

    public LocalDate getFechaFinVigencia() {
        return fechaFinVigencia;
    }

    public void setFechaFinVigencia(LocalDate fechaFinVigencia) {
        this.fechaFinVigencia = fechaFinVigencia;
    }

    public LocalDate getFechaInicioVigencia() {
        return fechaInicioVigencia;
    }

    public void setFechaInicioVigencia(LocalDate fechaInicioVigencia) {
        this.fechaInicioVigencia = fechaInicioVigencia;
    }

    public String getNombreMenu() {
        return nombreMenu;
    }

    public void setNombreMenu(String nombreMenu) {
        this.nombreMenu = nombreMenu;
    }

    public String getDescripcionMenu() {
        return descripcionMenu;
    }

    public void setDescripcionMenu(String descripcionMenu) {
        this.descripcionMenu = descripcionMenu;
    }

    public Long getPrecioMenu() {
        return precioMenu;
    }

    public void setPrecioMenu(Long precioMenu) {
        this.precioMenu = precioMenu;
    }

    public static MenuBuilder builder() {
        return new MenuBuilder();
    }

    public static class MenuBuilder {
        private Long idMenu;
        private LocalDate fechaFinVigencia;
        private LocalDate fechaInicioVigencia;
        private String nombreMenu;
        private String descripcionMenu;
        private Long precioMenu;

        public MenuBuilder idMenu(Long idMenu) {
            this.idMenu = idMenu;
            return this;
        }

        public MenuBuilder fechaFinVigencia(LocalDate fechaFinVigencia) {
            this.fechaFinVigencia = fechaFinVigencia;
            return this;
        }

        public MenuBuilder fechaInicioVigencia(LocalDate fechaInicioVigencia) {
            this.fechaInicioVigencia = fechaInicioVigencia;
            return this;
        }

        public MenuBuilder nombreMenu(String nombreMenu) {
            this.nombreMenu = nombreMenu;
            return this;
        }

        public MenuBuilder descripcionMenu(String descripcionMenu) {
            this.descripcionMenu = descripcionMenu;
            return this;
        }

        public MenuBuilder precioMenu(Long precioMenu) {
            this.precioMenu = precioMenu;
            return this;
        }

        public Menu build() {
            return new Menu(idMenu, fechaFinVigencia, fechaInicioVigencia,
                    nombreMenu, descripcionMenu, precioMenu);
        }
    }
}