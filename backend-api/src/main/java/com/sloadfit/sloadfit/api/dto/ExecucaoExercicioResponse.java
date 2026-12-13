
package com.sloadfit.sloadfit.api.dto;

import java.time.LocalDateTime;

public class ExecucaoExercicioResponse {

    private Integer idExecucaoExercicio;
    private Integer idTreinoExercicio;
    private Integer idExercicio;
    private String nomeExercicio;
    private String descricao;
    private Integer series;
    private Integer repeticoes;
    private Integer duracaoSegundos;
    private Integer ordemExercicio;
    private String observacaoCarga;
    private Boolean concluido;
    private LocalDateTime dataConclusao;

    public ExecucaoExercicioResponse(
            Integer idExecucaoExercicio,
            Integer idTreinoExercicio,
            Integer idExercicio,
            String nomeExercicio,
            String descricao,
            Integer series,
            Integer repeticoes,
            Integer duracaoSegundos,
            Integer ordemExercicio,
            String observacaoCarga,
            Boolean concluido,
            LocalDateTime dataConclusao) {

        this.idExecucaoExercicio = idExecucaoExercicio;
        this.idTreinoExercicio = idTreinoExercicio;
        this.idExercicio = idExercicio;
        this.nomeExercicio = nomeExercicio;
        this.descricao = descricao;
        this.series = series;
        this.repeticoes = repeticoes;
        this.duracaoSegundos = duracaoSegundos;
        this.ordemExercicio = ordemExercicio;
        this.observacaoCarga = observacaoCarga;
        this.concluido = concluido;
        this.dataConclusao = dataConclusao;
    }

    public Integer getIdExecucaoExercicio() {
        return idExecucaoExercicio;
    }

    public Integer getIdTreinoExercicio() {
        return idTreinoExercicio;
    }

    public Integer getIdExercicio() {
        return idExercicio;
    }

    public String getNomeExercicio() {
        return nomeExercicio;
    }

    public String getDescricao() {
        return descricao;
    }

    public Integer getSeries() {
        return series;
    }

    public Integer getRepeticoes() {
        return repeticoes;
    }

    public Integer getDuracaoSegundos() {
        return duracaoSegundos;
    }

    public Integer getOrdemExercicio() {
        return ordemExercicio;
    }

    public String getObservacaoCarga() {
        return observacaoCarga;
    }

    public Boolean getConcluido() {
        return concluido;
    }

    public LocalDateTime getDataConclusao() {
        return dataConclusao;
    }
}
