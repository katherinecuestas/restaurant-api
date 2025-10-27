package com.saborespacifico.restaurant_api.domain.entity;

import com.saborespacifico.restaurant_api.domain.enums.EstadoPedido;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "PEDIDO")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "pedido_seq")
    @SequenceGenerator(name = "pedido_seq", sequenceName = "SEQ_PEDIDO", allocationSize = 10)
    @Column(name = "ID_PEDIDO")
    private Long idPedido;

    @Column(name = "FECHA_PEDIDO", nullable = false)
    private LocalDateTime fechaPedido;

    @Enumerated(EnumType.STRING)
    @Column(name = "ESTADO_PEDIDO", nullable = false, length = 20)
    private EstadoPedido estadoPedido;

    @Column(name = "SUBTOTAL_PEDIDO", nullable = false)
    private Long subtotalPedido;

    @Column(name = "TOTAL_PEDIDO", nullable = false)
    private Long totalPedido;

    @Column(name = "DESCUENTO")
    private Long descuento;

    @Column(name = "OBSERVACIONES", length = 200)
    private String observaciones;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_PERSONA", nullable = false)
    private Persona persona;
}