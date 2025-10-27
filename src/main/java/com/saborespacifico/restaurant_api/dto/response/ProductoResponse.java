package com.saborespacifico.restaurant_api.dto.response;

public class ProductoResponse {

    private Long idProducto;
    private String nombreProducto;
    private String descripcionProducto;
    private Long precioVenta;
    private Long costoProducto;
    private String estadoProducto;
    private Long idCategoria;
    private String nombreCategoria;

    // Constructores
    public ProductoResponse() {
    }

    public ProductoResponse(Long idProducto, String nombreProducto, String descripcionProducto,
                            Long precioVenta, Long costoProducto, String estadoProducto,
                            Long idCategoria, String nombreCategoria) {
        this.idProducto = idProducto;
        this.nombreProducto = nombreProducto;
        this.descripcionProducto = descripcionProducto;
        this.precioVenta = precioVenta;
        this.costoProducto = costoProducto;
        this.estadoProducto = estadoProducto;
        this.idCategoria = idCategoria;
        this.nombreCategoria = nombreCategoria;
    }

    // Getters y Setters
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

    public String getDescripcionProducto() {
        return descripcionProducto;
    }

    public void setDescripcionProducto(String descripcionProducto) {
        this.descripcionProducto = descripcionProducto;
    }

    public Long getPrecioVenta() {
        return precioVenta;
    }

    public void setPrecioVenta(Long precioVenta) {
        this.precioVenta = precioVenta;
    }

    public Long getCostoProducto() {
        return costoProducto;
    }

    public void setCostoProducto(Long costoProducto) {
        this.costoProducto = costoProducto;
    }

    public String getEstadoProducto() {
        return estadoProducto;
    }

    public void setEstadoProducto(String estadoProducto) {
        this.estadoProducto = estadoProducto;
    }

    public Long getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(Long idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getNombreCategoria() {
        return nombreCategoria;
    }

    public void setNombreCategoria(String nombreCategoria) {
        this.nombreCategoria = nombreCategoria;
    }

    // Builder
    public static ProductoResponseBuilder builder() {
        return new ProductoResponseBuilder();
    }

    public static class ProductoResponseBuilder {
        private Long idProducto;
        private String nombreProducto;
        private String descripcionProducto;
        private Long precioVenta;
        private Long costoProducto;
        private String estadoProducto;
        private Long idCategoria;
        private String nombreCategoria;

        public ProductoResponseBuilder idProducto(Long idProducto) {
            this.idProducto = idProducto;
            return this;
        }

        public ProductoResponseBuilder nombreProducto(String nombreProducto) {
            this.nombreProducto = nombreProducto;
            return this;
        }

        public ProductoResponseBuilder descripcionProducto(String descripcionProducto) {
            this.descripcionProducto = descripcionProducto;
            return this;
        }

        public ProductoResponseBuilder precioVenta(Long precioVenta) {
            this.precioVenta = precioVenta;
            return this;
        }

        public ProductoResponseBuilder costoProducto(Long costoProducto) {
            this.costoProducto = costoProducto;
            return this;
        }

        public ProductoResponseBuilder estadoProducto(String estadoProducto) {
            this.estadoProducto = estadoProducto;
            return this;
        }

        public ProductoResponseBuilder idCategoria(Long idCategoria) {
            this.idCategoria = idCategoria;
            return this;
        }

        public ProductoResponseBuilder nombreCategoria(String nombreCategoria) {
            this.nombreCategoria = nombreCategoria;
            return this;
        }

        public ProductoResponse build() {
            return new ProductoResponse(idProducto, nombreProducto, descripcionProducto,
                    precioVenta, costoProducto, estadoProducto,
                    idCategoria, nombreCategoria);
        }
    }
}