package com.projetoBarbearia.Barbearia.projeto.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalTime;

@Entity
@Table(name = "tb_jornadaTrabalho")
@Getter
@Setter
@Data
@NoArgsConstructor
@AllArgsConstructor
public class JornadaTrabalho {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "barbeiroID", nullable = false)
    private Usuario barbeiro;

    @Column(name = "dia_semana", nullable = false)
    private Integer diaSemana; // 1 = Domingo, 2 = Segunda, etc.

    @Column(name = "hora_inicio", nullable = false)
    private LocalTime horaInicio;

    @Column(name = "hora_fim", nullable = false)
    private LocalTime horaFim;
}