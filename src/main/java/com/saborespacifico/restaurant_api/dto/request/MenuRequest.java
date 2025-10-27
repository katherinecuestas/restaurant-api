package com.saborespacifico.restaurant_api.dto.request;

import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.util.List;

public class MenuRequest {

    @NotBlank(message = "El nombre del menú es requerido")
    @Size(max = 50)
    private String nombreMenu;

    @NotBlank(message = "La descripción es requerida")
    @Size(max = 200)
    private String descripcionMenu;

    @NotNull(message = "El precio es requerido")
    @Min(value = 0)
    private Long precioMenu;

    private LocalDate fechaInicioVigencia;

    private LocalDate fechaFinVigencia;

    @NotEmpty(message = "Debe incluir al menos un producto")
    private List<MenuProductoRequest> productos;

    // Constructores
    public MenuRequest() {
    }

    public MenuRequest(String nombreMenu, String descripcionMenu, Long precioMenu,
                       LocalDate fechaInicioVigencia, LocalDate fechaFinVigencia,
                       List<MenuProductoRequest> productos) {
        this.nombreMenu = nombreMenu;
        this.descripcionMenu = descripcionMenu;
        this.precioMenu = precioMenu;
        this.fechaInicioVigencia = fechaInicioVigencia;
        this.fechaFinVigencia = fechaFinVigencia;
        this.productos = productos;
    }

    // Getters y Setters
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

    public LocalDate getFechaInicioVigencia() {
        return fechaInicioVigencia;
    }

    public void setFechaInicioVigencia(LocalDate fechaInicioVigencia) {
        this.fechaInicioVigencia = fechaInicioVigencia;
    }

    public LocalDate getFechaFinVigencia() {
        return fechaFinVigencia;
    }

    public void setFechaFinVigencia(LocalDate fechaFinVigencia) {
        this.fechaFinVigencia = fechaFinVigencia;
    }

    public List<MenuProductoRequest> getProductos() {
        return productos;
    }

    public void setProductos(List<MenuProductoRequest> productos) {
        this.productos = productos;
    }

    // Clase interna para productos del menú
    public static class MenuProductoRequest {

        @NotNull
        private Long idProducto;

        @NotNull
        @Min(1)
        private Integer cantidad;

        public MenuProductoRequest() {
        }

        public MenuProductoRequest(Long idProducto, Integer cantidad) {
            this.idProducto = idProducto;
            this.cantidad = cantidad;
        }

        public Long getIdProducto() {
            return idProducto;
        }

        public void setIdProducto(Long idProducto) {
            this.idProducto = idProducto;
        }

        public Integer getCantidad() {
            return cantidad;
        }

        public void setCantidad(Integer cantidad) {
            this.cantidad = cantidad;
        }
    }
}