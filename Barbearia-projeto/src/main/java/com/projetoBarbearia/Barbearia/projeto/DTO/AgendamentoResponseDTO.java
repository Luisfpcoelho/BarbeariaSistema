package com.projetoBarbearia.Barbearia.projeto.DTO;

import com.projetoBarbearia.Barbearia.projeto.Entity.StatusAgendamento;

import java.time.LocalDateTime;

public record AgendamentoResponseDTO(Long id,
                                    String nomeCliente,
                                    String nomeBarbeiro,
                                    String nomeServico,
                                    LocalDateTime dataHoraInicio,
                                    LocalDateTime dataHoraFim,
                                    StatusAgendamento status) {
}
