package com.agendamento.agendamento.web.dto.usuario;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
        @NotBlank(message = "O nome é obrigatório.")
        @Size(min = 2, max = 80, message = "O nome deve ter entre 2 e 80 caracteres.")
        String nome,

        @NotBlank(message = "O CPF é obrigatório.")
        @org.hibernate.validator.constraints.br.CPF(message = "CPF inválido.")
        String cpf,

        @NotBlank(message = "O e-mail é obrigatório.")
        @Email(message = "E-mail inválido.")
        @Size(min = 5, max = 100, message = "O e-mail deve ter entre 5 e 100 caracteres.")
        String email,

        @NotBlank(message = "A senha é obrigatória.")
        @Size(min = 6, max = 120, message = "A senha deve ter entre 6 e 120 caracteres.")
        String senha,

        @Pattern(regexp = "^\\(\\d{2}\\)\\s\\d{4,5}-\\d{4}$", message = "Telefone no formato (XX) XXXX-XXXX ou (XX) XXXXX-XXXX.")
        String telefone
) {}
