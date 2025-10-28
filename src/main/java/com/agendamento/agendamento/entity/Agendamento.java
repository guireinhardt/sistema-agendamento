package com.agendamento.agendamento.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

@Entity
@Table(name = "agendamentos")
public class Agendamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // relação simples com o usuário (por enquanto via ID)
    @NotNull(message = "O ID do usuário é obrigatório.")
    private Long usuarioId;

    @NotNull(message = "A data e hora do agendamento são obrigatórias.")
    @Future(message = "A data/hora deve ser no futuro.")
    private LocalDateTime dataHora;

    @NotBlank(message = "O serviço é obrigatório.")
    private String servico;

    @NotBlank(message = "O status é obrigatório.")
    private String status; // pendente, confirmado, cancelado

    // ====== Getters e Setters ======
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUsuarioId() { return usuarioId; }
    public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }

    public LocalDateTime getDataHora() { return dataHora; }
    public void setDataHora(LocalDateTime dataHora) { this.dataHora = dataHora; }

    public String getServico() { return servico; }
    public void setServico(String servico) { this.servico = servico; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
