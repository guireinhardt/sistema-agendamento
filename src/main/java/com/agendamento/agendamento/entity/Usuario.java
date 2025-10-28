package com.agendamento.agendamento.entity;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import jakarta.validation.constraints.*;
import org.hibernate.validator.constraints.br.CPF;

@Entity
@Table(name = "usuarios",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_usuario_email", columnNames = "email"),
                @UniqueConstraint(name = "uk_usuario_cpf", columnNames = "cpf")
        })
public class Usuario {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @NotBlank(message = "O nome é obrigatório.")
        @Size(min = 2, max = 80, message = "O nome deve ter entre 2 e 80 caracteres.")
        private String nome;

        @NotBlank(message = "O CPF é obrigatório.")
        @CPF(message = "CPF inválido.")
        private String cpf;

        @Pattern(
                regexp = "^\\(\\d{2}\\)\\s\\d{4,5}-\\d{4}$",
                message = "O telefone deve estar no formato (XX) XXXX-XXXX ou (XX) XXXXX-XXXX."
        )
        private String telefone;

        @NotBlank(message = "O e-mail é obrigatório.")
        @Email(message = "E-mail inválido.")
        @Size(min = 5, max = 100, message = "O e-mail deve ter entre 5 e 100 caracteres.")
        private String email;

        @NotBlank(message = "A senha é obrigatória.")
        @Size(min = 6, max = 120, message = "A senha deve ter entre 6 e 120 caracteres.")
        @JsonIgnore // nunca retorna o hash no JSON
        private String senhaHash;

        // Construtores
        public Usuario() {}

        public Usuario(String nome, String cpf, String telefone, String email, String senhaHash) {
                this.nome = nome;
                this.cpf = cpf;
                this.telefone = telefone;
                this.email = email;
                this.senhaHash = senhaHash;
        }

        // Getters e Setters
        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }

        public String getNome() { return nome; }
        public void setNome(String nome) { this.nome = nome; }

        public String getCpf() { return cpf; }
        public void setCpf(String cpf) { this.cpf = cpf; }

        public String getTelefone() { return telefone; }
        public void setTelefone(String telefone) { this.telefone = telefone; }

        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }

        public String getSenhaHash() { return senhaHash; }
        public void setSenhaHash(String senhaHash) { this.senhaHash = senhaHash; }
}
