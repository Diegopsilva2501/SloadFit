
package com.sloadfit.sloadfit.api.dto;

public class UsuarioLoginResponse {

    private Integer idUsuario;
    private String nome;
    private String email;

    public UsuarioLoginResponse(
            Integer idUsuario,
            String nome,
            String email
    ) {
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
