package com.projetoBarbearia.Barbearia.projeto.DTO;

import com.projetoBarbearia.Barbearia.projeto.Entity.StatusAgendamento;

import java.time.LocalDateTime;
import java.util.UUID;

public record AgendamentoResponseDTO(UUID id,
                                     String nomeCliente,
                                     String nomeBarbeiro,
                                     String nomeServico,
                                     LocalDateTime dataHoraInicio,
                                     LocalDateTime dataHoraFim,
                                     StatusAgendamento status) {
}
