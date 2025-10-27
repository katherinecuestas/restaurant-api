package com.saborespacifico.restaurant_api.dto.response;

import java.time.LocalDate;
import java.util.List;

public class MenuResponse {

    private Long idMenu;
    private String nombreMenu;
    private String descripcionMenu;
    private Long precioMenu;
    private LocalDate fechaInicioVigencia;
    private LocalDate fechaFinVigencia;
    private boolean vigente;
    private List<ProductoMenuResponse> productos;

    // Constructores
    public MenuResponse() {
    }

    public MenuResponse(Long idMenu, String nombreMenu, String descripcionMenu, Long precioMenu,
                        LocalDate fechaInicioVigencia, LocalDate fechaFinVigencia, boolean vigente,
                        List<ProductoMenuResponse> productos) {
        this.idMenu = idMenu;
        this.nombreMenu = nombreMenu;
        this.descripcionMenu = descripcionMenu;
        this.precioMenu = precioMenu;
        this.fechaInicioVigencia = fechaInicioVigencia;
        this.fechaFinVigencia = fechaFinVigencia;
        this.vigente = vigente;
        this.productos = productos;
    }

    // Getters y Setters
    public Long getIdMenu() {
        return idMenu;
    }

    public void setIdMenu(Long idMenu) {
        this.idMenu = idMenu;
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

    public boolean isVigente() {
        return vigente;
    }

    public void setVigente(boolean vigente) {
        this.vigente = vigente;
    }

    public List<ProductoMenuResponse> getProductos() {
        return productos;
    }

    public void setProductos(List<ProductoMenuResponse> productos) {
        this.productos = productos;
    }

    // Builder
    public static MenuResponseBuilder builder() {
        return new MenuResponseBuilder();
    }

    public static class MenuResponseBuilder {
        private Long idMenu;
        private String nombreMenu;
        private String descripcionMenu;
        private Long precioMenu;
        private LocalDate fechaInicioVigencia;
        private LocalDate fechaFinVigencia;
        private boolean vigente;
        private List<ProductoMenuResponse> productos;

        public MenuResponseBuilder idMenu(Long idMenu) {
            this.idMenu = idMenu;
            return this;
        }

        public MenuResponseBuilder nombreMenu(String nombreMenu) {
            this.nombreMenu = nombreMenu;
            return this;
        }

        public MenuResponseBuilder descripcionMenu(String descripcionMenu) {
            this.descripcionMenu = descripcionMenu;
            return this;
        }

        public MenuResponseBuilder precioMenu(Long precioMenu) {
            this.precioMenu = precioMenu;
            return this;
        }

        public MenuResponseBuilder fechaInicioVigencia(LocalDate fechaInicioVigencia) {
            this.fechaInicioVigencia = fechaInicioVigencia;
            return this;
        }

        public MenuResponseBuilder fechaFinVigencia(LocalDate fechaFinVigencia) {
            this.fechaFinVigencia = fechaFinVigencia;
            return this;
        }

        public MenuResponseBuilder vigente(boolean vigente) {
            this.vigente = vigente;
            return this;
        }

        public MenuResponseBuilder productos(List<ProductoMenuResponse> productos) {
            this.productos = productos;
            return this;
        }

        public MenuResponse build() {
            return new MenuResponse(idMenu, nombreMenu, descripcionMenu, precioMenu,
                    fechaInicioVigencia, fechaFinVigencia, vigente, productos);
        }
    }

    // Clase interna para productos en la respuesta
    public static class ProductoMenuResponse {

        private Long idProducto;
        private String nombreProducto;
        private Integer cantidad;

        public ProductoMenuResponse() {
        }

        public ProductoMenuResponse(Long idProducto, String nombreProducto, Integer cantidad) {
            this.idProducto = idProducto;
            this.nombreProducto = nombreProducto;
            this.cantidad = cantidad;
        }

        public Long getIdProducto() {
            return idProducto;
        }

        public void setIdProducto(Long idProducto) {
            this.idProducto = idProducto;
        }

        public String getNombreProducto() {
            return nombreProducto;
        }

        public void setNombreProducto(String nombreProducto) {
            this.nombreProducto = nombreProducto;
        }

        public Integer getCantidad() {
            return cantidad;
        }

        public void setCantidad(Integer cantidad) {
            this.cantidad = cantidad;
        }

        // Builder para ProductoMenuResponse
        public static ProductoMenuResponseBuilder builder() {
            return new ProductoMenuResponseBuilder();
        }

        public static class ProductoMenuResponseBuilder {
            private Long idProducto;
            private String nombreProducto;
            private Integer cantidad;

            public ProductoMenuResponseBuilder idProducto(Long idProducto) {
                this.idProducto = idProducto;
                return this;
            }

            public ProductoMenuResponseBuilder nombreProducto(String nombreProducto) {
                this.nombreProducto = nombreProducto;
                return this;
            }

            public ProductoMenuResponseBuilder cantidad(Integer cantidad) {
                this.cantidad = cantidad;
                return this;
            }

            public ProductoMenuResponse build() {
                return new ProductoMenuResponse(idProducto, nombreProducto, cantidad);
            }
        }
    }
}