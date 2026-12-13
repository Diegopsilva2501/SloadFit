
package com.sloadfit.sloadfit.api.dto;

public class TreinoExercicioResponse {

    private Integer idExercicio;
    private String nomeExercicio;
    private String descricao;
    private Integer series;
    private Integer repeticoes;
    private Integer duracaoSegundos;
    private Integer ordemExercicio;
    private String observacaoCarga;

    public TreinoExercicioResponse(
            Integer idExercicio,
            String nomeExercicio,
            String descricao,
            Integer series,
            Integer repeticoes,
            Integer duracaoSegundos,
            Integer ordemExercicio,
            String observacaoCarga) {

        this.idExercicio = idExercicio;
        this.nomeExercicio = nomeExercicio;
        this.descricao = descricao;
        this.series = series;
        this.repeticoes = repeticoes;
        this.duracaoSegundos = duracaoSegundos;
        this.ordemExercicio = ordemExercicio;
        this.observacaoCarga = observacaoCarga;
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
}
