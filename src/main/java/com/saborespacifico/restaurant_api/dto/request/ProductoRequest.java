package com.saborespacifico.restaurant_api.dto.request;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
public class ProductoRequest {

    @NotBlank(message = "El nombre del producto es requerido")
    @Size(max = 30)
    private String nombreProducto;

    @NotBlank(message = "La descripción es requerida")
    @Size(max = 200)
    private String descripcionProducto;

    @NotNull(message = "El precio de venta es requerido")
    @Min(value = 0, message = "El precio debe ser mayor a 0")
    private Long precioVenta;

    @NotNull(message = "El costo es requerido")
    @Min(value = 0, message = "El costo debe ser mayor a 0")
    private Long costoProducto;

    @NotNull(message = "La categoría es requerida")
    private Long idCategoria;

    public ProductoRequest() {
    }

    public ProductoRequest(String nombreProducto, String descripcionProducto, Long precioVenta, Long costoProducto, Long idCategoria) {
        this.nombreProducto = nombreProducto;
        this.descripcionProducto = descripcionProducto;
        this.precioVenta = precioVenta;
        this.costoProducto = costoProducto;
        this.idCategoria = idCategoria;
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

    public Long getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(Long idCategoria) {
        this.idCategoria = idCategoria;
    }
}