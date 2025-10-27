package com.saborespacifico.restaurant_api.domain.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "RESENIA")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Resenia {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "resenia_seq")
    @SequenceGenerator(name = "resenia_seq", sequenceName = "SEQ_RESENIA", allocationSize = 10)
    @Column(name = "ID_RESENIA")
    private Long idResenia;

    @Column(name = "PUNTUACION", nullable = false)
    private Integer puntuacion;

    @Column(name = "COMENTARIO", length = 500)
    private String comentario;

    @Column(name = "FECHA_RESENIA", nullable = false)
    private LocalDate fechaResenia;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_PERSONA", nullable = false)
    private Persona persona;
}
