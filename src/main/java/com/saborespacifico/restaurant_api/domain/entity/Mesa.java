package com.saborespacifico.restaurant_api.domain.entity;

import com.saborespacifico.restaurant_api.domain.enums.EstadoMesa;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "MESA")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Mesa {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "mesa_seq")
    @SequenceGenerator(name = "mesa_seq", sequenceName = "SEQ_MESA", allocationSize = 10)
    @Column(name = "ID_MESA")
    private Long idMesa;

    @Column(name = "NOMBRE_MESA", nullable = false, length = 30)
    private String nombreMesa;

    @Column(name = "CAPACIDAD_MESA", nullable = false)
    private Integer capacidadMesa;

    @Enumerated(EnumType.STRING)
    @Column(name = "ESTADO_MESA", nullable = false, length = 20)
    private EstadoMesa estadoMesa;
}
