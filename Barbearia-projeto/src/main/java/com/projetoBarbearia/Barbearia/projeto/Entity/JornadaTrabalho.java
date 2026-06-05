package com.projetoBarbearia.Barbearia.projeto.Entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalTime;

@Entity
@Table(name = "tb_jornadaTrabalho")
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