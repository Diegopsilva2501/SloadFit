
package com.sloadfit.sloadfit.api.dto;

import java.util.List;

public class TreinoGeradoResponse {

    private Integer idUsuario;
    private String nivelAtencao;
    private List<String> alertasSaude;
    private List<String> observacoesExercicios;
    private List<TreinoDiaResponse> treinos;

    public TreinoGeradoResponse(
            Integer idUsuario,
            String nivelAtencao,
            List<String> alertasSaude,
            List<String> observacoesExercicios,
            List<TreinoDiaResponse> treinos) {

        this.idUsuario = idUsuario;
        this.nivelAtencao = nivelAtencao;
        this.alertasSaude = alertasSaude;
        this.observacoesExercicios = observacoesExercicios;
        this.treinos = treinos;
    }

    public Integer getIdUsuario() {
        return idUsuario;
    }

    public String getNivelAtencao() {
        return nivelAtencao;
    }

    public List<String> getAlertasSaude() {
        return alertasSaude;
    }

    public List<String> getObservacoesExercicios() {
        return observacoesExercicios;
    }

    public List<TreinoDiaResponse> getTreinos() {
        return treinos;
    }
}
