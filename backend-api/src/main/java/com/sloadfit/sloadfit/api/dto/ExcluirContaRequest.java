
package com.sloadfit.sloadfit.api.dto;

import jakarta.validation.constraints.NotBlank;

public class ExcluirContaRequest {

    @NotBlank(message = "Informe sua senha atual.")
    private String senhaAtual;

    public String getSenhaAtual() {
        return senhaAtual;
    }

    public void setSenhaAtual(String senhaAtual) {
        this.senhaAtual = senhaAtual;
    }
}
