package com.projetoBarbearia.Barbearia.projeto.DTO;

import jakarta.persistence.Id;
import org.antlr.v4.runtime.misc.NotNull;

import java.time.LocalDateTime;

public record AgendamentoRequestDTO(@NotNull Long clienteID,
                                    @NotNull Long barbeiroID,
                                    @NotNull Long servicoID,
                                    @NotNull  LocalDateTime dataHoraInicio) {
}
