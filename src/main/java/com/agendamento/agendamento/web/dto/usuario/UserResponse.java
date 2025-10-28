package com.agendamento.agendamento.web.dto.usuario;

public record UserResponse(
        Long id,
        String nome,
        String email,
        String telefone
) {}
