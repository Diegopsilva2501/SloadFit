
package com.sloadfit.sloadfit.api.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class RedefinicaoSenhaRequest {

    @NotBlank(message = "O e-mail é obrigatório.")
    @Email(message = "Informe um e-mail válido.")
    private String email;

    @NotBlank(message = "O código de recuperação é obrigatório.")
    @Pattern(
            regexp = "^\\d{8}$",
            message = "O código deve conter exatamente 8 números."
    )
    private String codigo;

    @NotBlank(message = "A nova senha é obrigatória.")
    @Size(
            min = 8,
            max = 100,
            message = "A senha deve ter entre 8 e 100 caracteres."
    )
    @Pattern(
            regexp = "^(?=.*[A-Z])(?=.*[a-z])(?=.*[^a-zA-Z0-9\\s]).+$",
            message = "A senha deve conter pelo menos uma letra maiúscula, uma minúscula e um caractere especial."
    )
    private String novaSenha;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNovaSenha() {
        return novaSenha;
    }

    public void setNovaSenha(String novaSenha) {
        this.novaSenha = novaSenha;
    }
}
