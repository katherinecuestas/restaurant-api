package com.saborespacifico.restaurant_api.domain.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "CONTACTO")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Contacto {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "contacto_seq")
    @SequenceGenerator(name = "contacto_seq", sequenceName = "SEQ_CONTACTO", allocationSize = 10)
    @Column(name = "ID_CONTACTO")
    private Long idContacto;

    @Column(name = "FECHA_CONTACTO", nullable = false)
    private LocalDateTime fechaContacto;

    @Column(name = "ASUNTO", nullable = false, length = 50)
    private String asunto;

    @Column(name = "MENSAJE", nullable = false, length = 500)
    private String mensaje;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_PERSONA", nullable = false)
    private Persona persona;
}