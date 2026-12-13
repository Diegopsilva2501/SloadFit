
package com.sloadfit.sloadfit.api.dto;

import java.util.List;

public class ExecucaoDetalhadaResponse {

    private ExecucaoTreinoResponse execucao;
    private List<ExecucaoExercicioResponse> exercicios;

    public ExecucaoDetalhadaResponse(
            ExecucaoTreinoResponse execucao,
            List<ExecucaoExercicioResponse> exercicios) {

        this.execucao = execucao;
        this.exercicios = exercicios;
    }

    public ExecucaoTreinoResponse getExecucao() {
        return execucao;
    }

    public List<ExecucaoExercicioResponse> getExercicios() {
        return exercicios;
    }
}
