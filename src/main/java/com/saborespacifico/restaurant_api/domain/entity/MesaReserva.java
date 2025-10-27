package com.saborespacifico.restaurant_api.domain.entity;

import jakarta.persistence.*;
import lombok.*;
import java.io.Serializable;

@Entity
@Table(name = "MESA_RESERVA")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MesaReserva {

    @EmbeddedId
    private MesaReservaId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("idReserva")
    @JoinColumn(name = "ID_RESERVA")
    private Reserva reserva;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("idMesa")
    @JoinColumn(name = "ID_MESA")
    private Mesa mesa;

    @Column(name = "ESTADO", nullable = false, length = 20)
    private String estado;

    // Clase interna para la clave compuesta
    @Embeddable
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @EqualsAndHashCode
    public static class MesaReservaId implements Serializable {

        @Column(name = "ID_RESERVA")
        private Long idReserva;

        @Column(name = "ID_MESA")
        private Long idMesa;
    }
}