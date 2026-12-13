
package com.sloadfit.sloadfit.api.dto;

import java.util.List;

public class TreinoDiaResponse {

    private Integer idTreino;
    private String nomeTreino;
    private String diaSemana;
    private List<TreinoExercicioResponse> exercicios;

    public TreinoDiaResponse(
            Integer idTreino,
            String nomeTreino,
            String diaSemana,
            List<TreinoExercicioResponse> exercicios) {

        this.idTreino = idTreino;
        this.nomeTreino = nomeTreino;
        this.diaSemana = diaSemana;
        this.exercicios = exercicios;
    }

    public Integer getIdTreino() {
        return idTreino;
    }

    public String getNomeTreino() {
        return nomeTreino;
    }

    public String getDiaSemana() {
        return diaSemana;
    }

    public List<TreinoExercicioResponse> getExercicios() {
        return exercicios;
    }
}
