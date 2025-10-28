package com.agendamento.agendamento.web.dto.agendamento;

import java.time.LocalDateTime;

public record AgendamentoResponse(
        Long id,
        Long usuarioId,
        LocalDateTime dataHora,
        String servico,
        String status
) {}