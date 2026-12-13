
package com.sloadfit.sloadfit.api.dto;

public class ProgressoTreinoResponse {

    private Integer idTreino;
    private Integer idExecucao;
    private long totalExercicios;
    private long exerciciosConcluidos;
    private Integer percentual;
    private String status;

    public ProgressoTreinoResponse(
            Integer idTreino,
            Integer idExecucao,
            long totalExercicios,
            long exerciciosConcluidos,
            Integer percentual,
            String status) {

        this.idTreino = idTreino;
        this.idExecucao = idExecucao;
        this.totalExercicios = totalExercicios;
        this.exerciciosConcluidos = exerciciosConcluidos;
        this.percentual = percentual;
        this.status = status;
    }

    public Integer getIdTreino() {
        return idTreino;
    }

    public Integer getIdExecucao() {
        return idExecucao;
    }

    public long getTotalExercicios() {
        return totalExercicios;
    }

    public long getExerciciosConcluidos() {
        return exerciciosConcluidos;
    }

    public Integer getPercentual() {
        return percentual;
    }

    public String getStatus() {
        return status;
    }
}
