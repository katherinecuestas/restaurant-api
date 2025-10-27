package com.saborespacifico.restaurant_api.domain.entity;

import com.saborespacifico.restaurant_api.domain.enums.EstadoReserva;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "RESERVA")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Reserva {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "reserva_seq")
    @SequenceGenerator(name = "reserva_seq", sequenceName = "SEQ_RESERVA", allocationSize = 10)
    @Column(name = "ID_RESERVA")
    private Long idReserva;

    @Column(name = "FECHA_RESERVA", nullable = false)
    private LocalDateTime fechaReserva;

    @Column(name = "CANTIDAD_PERSONAS", nullable = false)
    private Integer cantidadPersonas;

    @Enumerated(EnumType.STRING)
    @Column(name = "ESTADO_RESERVA", nullable = false, length = 20)
    private EstadoReserva estadoReserva;

    @Column(name = "CODIGO_CONFIRMACION", length = 10)
    private String codigoConfirmacion;

    @Column(name = "OBSERVACIONES", length = 500)
    private String observaciones;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_PERSONA", nullable = false)
    private Persona persona;

}