
package com.sloadfit.sloadfit.api.dto;

import java.time.LocalDateTime;

public class ExecucaoTreinoResponse {

    private Integer idExecucao;
    private Integer idTreino;
    private String nomeTreino;
    private LocalDateTime dataInicio;
    private LocalDateTime dataConclusao;
    private String status;

    public ExecucaoTreinoResponse(
            Integer idExecucao,
            Integer idTreino,
            String nomeTreino,
            LocalDateTime dataInicio,
            LocalDateTime dataConclusao,
            String status) {

        this.idExecucao = idExecucao;
        this.idTreino = idTreino;
        this.nomeTreino = nomeTreino;
        this.dataInicio = dataInicio;
        this.dataConclusao = dataConclusao;
        this.status = status;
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
}
