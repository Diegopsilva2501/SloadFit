
package com.sloadfit.sloadfit.api.dto;

import java.time.LocalDate;

public class MinhaContaResponse {

    private Integer idUsuario;
    private String nome;
    private LocalDate dataNascimento;
    private String email;
    private String telefone;

    public MinhaContaResponse(
            Integer idUsuario,
            String nome,
            LocalDate dataNascimento,
            String email,
            String telefone) {

        this.idUsuario = idUsuario;
        this.nome = nome;
        this.dataNascimento = dataNascimento;
        this.email = email;
        this.telefone = telefone;
    }

    public Integer getIdUsuario() {
        return idUsuario;
    }

    public String getNome() {
        return nome;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public String getEmail() {
        return email;
    }

    public String getTelefone() {
        return telefone;
    }
}
