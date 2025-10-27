package com.saborespacifico.restaurant_api.domain.entity;

import com.saborespacifico.restaurant_api.domain.enums.EstadoProducto;
import jakarta.persistence.*;

@Entity
@Table(name = "PRODUCTO")
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "producto_seq")
    @SequenceGenerator(name = "producto_seq", sequenceName = "SEQ_PRODUCTO", allocationSize = 10)
    @Column(name = "ID_PRODUCTO")
    private Long idProducto;

    @Column(name = "NOMBRE_PRODUCTO", nullable = false, length = 30)
    private String nombreProducto;

    @Column(name = "DESCRIPCION_PRODUCTO", nullable = false, length = 200)
    private String descripcionProducto;

    @Column(name = "PRECIO_VENTA", nullable = false)
    private Long precioVenta;

    @Column(name = "COSTO_PRODUCTO", nullable = false)
    private Long costoProducto;

    @Enumerated(EnumType.STRING)
    @Column(name = "ESTADO_PRODUCTO", nullable = false, length = 20)
    private EstadoProducto estadoProducto;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "ID_CATEGORIA", nullable = false)
    private Categoria categoria;

    // Constructores
    public Producto() {
    }

    public Producto(Long idProducto, String nombreProducto, String descripcionProducto,
                    Long precioVenta, Long costoProducto, EstadoProducto estadoProducto,
                    Categoria categoria) {
        this.idProducto = idProducto;
        this.nombreProducto = nombreProducto;
        this.descripcionProducto = descripcionProducto;
        this.precioVenta = precioVenta;
        this.costoProducto = costoProducto;
        this.estadoProducto = estadoProducto;
        this.categoria = categoria;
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

    public EstadoProducto getEstadoProducto() {
        return estadoProducto;
    }

    public void setEstadoProducto(EstadoProducto estadoProducto) {
        this.estadoProducto = estadoProducto;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    // Builder Pattern
    public static ProductoBuilder builder() {
        return new ProductoBuilder();
    }

    public static class ProductoBuilder {
        private Long idProducto;
        private String nombreProducto;
        private String descripcionProducto;
        private Long precioVenta;
        private Long costoProducto;
        private EstadoProducto estadoProducto;
        private Categoria categoria;

        public ProductoBuilder idProducto(Long idProducto) {
            this.idProducto = idProducto;
            return this;
        }

        public ProductoBuilder nombreProducto(String nombreProducto) {
            this.nombreProducto = nombreProducto;
            return this;
        }

        public ProductoBuilder descripcionProducto(String descripcionProducto) {
            this.descripcionProducto = descripcionProducto;
            return this;
        }

        public ProductoBuilder precioVenta(Long precioVenta) {
            this.precioVenta = precioVenta;
            return this;
        }

        public ProductoBuilder costoProducto(Long costoProducto) {
            this.costoProducto = costoProducto;
            return this;
        }

        public ProductoBuilder estadoProducto(EstadoProducto estadoProducto) {
            this.estadoProducto = estadoProducto;
            return this;
        }

        public ProductoBuilder categoria(Categoria categoria) {
            this.categoria = categoria;
            return this;
        }

        public Producto build() {
            return new Producto(idProducto, nombreProducto, descripcionProducto,
                    precioVenta, costoProducto, estadoProducto, categoria);
        }
    }
}
