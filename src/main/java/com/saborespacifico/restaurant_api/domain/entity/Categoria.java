package com.saborespacifico.restaurant_api.domain.entity;

import jakarta.persistence.*;


@Entity
@Table(name = "CATEGORIA")

public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "categoria_seq")
    @SequenceGenerator(name = "categoria_seq", sequenceName = "SEQ_CATEGORIA", allocationSize = 10)
    @Column(name = "ID_CATEGORIA")
    private Long idCategoria;

    @Column(name = "NOMBRE_CATEGORIA", nullable = false, length = 30)
    private String nombreCategoria;

    @Column(name = "DESCRIPCION_CATEGORIA", nullable = false, length = 200)
    private String descripcionCategoria;

    public Categoria() {
    }

    public Categoria(Long idCategoria, String nombreCategoria, String descripcionCategoria) {
        this.idCategoria = idCategoria;
        this.nombreCategoria = nombreCategoria;
        this.descripcionCategoria = descripcionCategoria;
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

    public String getDescripcionCategoria() {
        return descripcionCategoria;
    }

    public void setDescripcionCategoria(String descripcionCategoria) {
        this.descripcionCategoria = descripcionCategoria;
    }


    public static CategoriaBuilder builder() {
        return new CategoriaBuilder();
    }

    public static class CategoriaBuilder {
        private Long idCategoria;
        private String nombreCategoria;
        private String descripcionCategoria;

        public CategoriaBuilder idCategoria(Long idCategoria) {
            this.idCategoria = idCategoria;
            return this;
        }

        public CategoriaBuilder nombreCategoria(String nombreCategoria) {
            this.nombreCategoria = nombreCategoria;
            return this;
        }

        public CategoriaBuilder descripcionCategoria(String descripcionCategoria) {
            this.descripcionCategoria = descripcionCategoria;
            return this;
        }

        public Categoria build() {
            return new Categoria(idCategoria, nombreCategoria, descripcionCategoria);
        }
    }
}
