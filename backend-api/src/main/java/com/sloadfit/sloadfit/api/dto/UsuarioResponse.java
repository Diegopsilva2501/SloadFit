package com.sloadfit.sloadfit.api.dto;

public class UsuarioResponse {

    private Integer idUsuario;
    private String nome;
    private String email;

    public UsuarioResponse(Integer idUsuario, String nome, String email) {
        this.idUsuario = idUsuario;
        this.nome = nome;
        this.email = email;
    }

    public Integer getIdUsuario() {
        return idUsuario;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }
}