package com.saborespacifico.restaurant_api.domain.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "DETALLE_PEDIDO")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DetallePedido {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "detalle_pedido_seq")
    @SequenceGenerator(name = "detalle_pedido_seq", sequenceName = "SEQ_DETALLE_PEDIDO", allocationSize = 10)
    @Column(name = "ID_DETALLE_PEDIDO")
    private Long idDetallePedido;

    @Column(name = "CANTIDAD_PRODUCTO", nullable = false)
    private Integer cantidadProducto;

    @Column(name = "PRECIO_UNITARIO", nullable = false)
    private Long precioUnitario;

    @Column(name = "SUBTOTAL_DETALLE", nullable = false)
    private Long subtotalDetalle;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_PEDIDO", nullable = false)
    private Pedido pedido;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_PRODUCTO", nullable = false)
    private Producto producto;
}