package com.saborespacifico.restaurant_api.domain.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "MENU_DETALLE")
public class MenuDetalle {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "menu_detalle_seq")
    @SequenceGenerator(name = "menu_detalle_seq", sequenceName = "SEQ_MENU_DETALLE", allocationSize = 10)
    @Column(name = "ID_MENU_DETALLE")
    private Long idMenuDetalle;

    @Column(name = "CANTIDAD_PRODUCTO", nullable = false)
    private Integer cantidadProducto;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_MENU", nullable = false)
    private Menu menu;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_PRODUCTO", nullable = false)
    private Producto producto;

    // Constructores
    public MenuDetalle() {
    }

    public MenuDetalle(Long idMenuDetalle, Integer cantidadProducto, Menu menu, Producto producto) {
        this.idMenuDetalle = idMenuDetalle;
        this.cantidadProducto = cantidadProducto;
        this.menu = menu;
        this.producto = producto;
    }

    // Getters y Setters
    public Long getIdMenuDetalle() {
        return idMenuDetalle;
    }

    public void setIdMenuDetalle(Long idMenuDetalle) {
        this.idMenuDetalle = idMenuDetalle;
    }

    public Integer getCantidadProducto() {
        return cantidadProducto;
    }

    public void setCantidadProducto(Integer cantidadProducto) {
        this.cantidadProducto = cantidadProducto;
    }

    public Menu getMenu() {
        return menu;
    }

    public void setMenu(Menu menu) {
        this.menu = menu;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    // Builder
    public static MenuDetalleBuilder builder() {
        return new MenuDetalleBuilder();
    }

    public static class MenuDetalleBuilder {
        private Long idMenuDetalle;
        private Integer cantidadProducto;
        private Menu menu;
        private Producto producto;

        public MenuDetalleBuilder idMenuDetalle(Long idMenuDetalle) {
            this.idMenuDetalle = idMenuDetalle;
            return this;
        }

        public MenuDetalleBuilder cantidadProducto(Integer cantidadProducto) {
            this.cantidadProducto = cantidadProducto;
            return this;
        }

        public MenuDetalleBuilder menu(Menu menu) {
            this.menu = menu;
            return this;
        }

        public MenuDetalleBuilder producto(Producto producto) {
            this.producto = producto;
            return this;
        }

        public MenuDetalle build() {
            return new MenuDetalle(idMenuDetalle, cantidadProducto, menu, producto);
        }
    }
}