
package com.sloadfit.sloadfit.api.dto;

import java.time.LocalDateTime;

public class HistoricoTreinoResponse {

    private Integer idExecucao;
    private Integer idTreino;
    private String nomeTreino;
    private LocalDateTime dataInicio;
    private LocalDateTime dataConclusao;
    private String status;
    private long totalExercicios;
    private long exerciciosConcluidos;
    private Integer percentual;

    public HistoricoTreinoResponse(
            Integer idExecucao,
            Integer idTreino,
            String nomeTreino,
            LocalDateTime dataInicio,
            LocalDateTime dataConclusao,
            String status,
            long totalExercicios,
            long exerciciosConcluidos,
            Integer percentual) {

        this.idExecucao = idExecucao;
        this.idTreino = idTreino;
        this.nomeTreino = nomeTreino;
        this.dataInicio = dataInicio;
        this.dataConclusao = dataConclusao;
        this.status = status;
        this.totalExercicios = totalExercicios;
        this.exerciciosConcluidos = exerciciosConcluidos;
        this.percentual = percentual;
    }

    public Integer getIdExecucao() {
        return idExecucao;
    }

    public Integer getIdTreino() {
        return idTreino;
    }

    public String getNomeTreino() {
        return nomeTreino;
    }

    public LocalDateTime getDataInicio() {
        return dataInicio;
    }

    public LocalDateTime getDataConclusao() {
        return dataConclusao;
    }

    public String getStatus() {
        return status;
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
}
