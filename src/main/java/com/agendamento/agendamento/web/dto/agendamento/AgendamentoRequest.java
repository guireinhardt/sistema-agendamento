package com.agendamento.agendamento.web.dto.agendamento;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record AgendamentoRequest(
        @NotNull @Future(message = "A data/hora deve ser no futuro.") LocalDateTime dataHora,
        @NotBlank(message = "O serviço é obrigatório.") String servico,
        @NotBlank(message = "O status é obrigatório.") String status
) {}
