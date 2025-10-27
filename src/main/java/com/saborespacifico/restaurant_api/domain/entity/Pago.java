package com.saborespacifico.restaurant_api.domain.entity;

import com.saborespacifico.restaurant_api.domain.enums.EstadoPago;
import com.saborespacifico.restaurant_api.domain.enums.MedioPago;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "PAGO")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Pago {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "pago_seq")
    @SequenceGenerator(name = "pago_seq", sequenceName = "SEQ_PAGO", allocationSize = 10)
    @Column(name = "ID_PAGO")
    private Long idPago;

    @Column(name = "MONTO_PAGO", nullable = false)
    private Long montoPago;

    @Enumerated(EnumType.STRING)
    @Column(name = "ESTADO_PAGO", nullable = false, length = 20)
    private EstadoPago estadoPago;

    @Enumerated(EnumType.STRING)
    @Column(name = "MEDIO_PAGO", nullable = false, length = 20)
    private MedioPago medioPago;

    @Column(name = "FECHA_PAGO", nullable = false)
    private LocalDateTime fechaPago;

    @Column(name = "NUM_TRANSACCION", length = 10)
    private String numTransaccion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_PEDIDO", nullable = false)
    private Pedido pedido;
}