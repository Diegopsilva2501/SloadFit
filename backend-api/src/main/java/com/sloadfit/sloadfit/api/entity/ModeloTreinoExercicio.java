
package com.sloadfit.sloadfit.api.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "modelo_treino_exercicios")
public class ModeloTreinoExercicio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_modelo_exercicio")
    private Integer idModeloExercicio;

    @ManyToOne
    @JoinColumn(name = "id_modelo_dia", nullable = false)
    private ModeloTreinoDias modeloTreinoDia;

    @ManyToOne
    @JoinColumn(name = "id_exercicio", nullable = false)
    private Exercicio exercicio;

    @Column(name = "series", nullable = false)
    private Integer series;

    @Column(name = "repeticoes")
    private Integer repeticoes;

    @Column(name = "duracao_segundos")
    private Integer duracaoSegundos;

    @Column(name = "ordem_exercicio", nullable = false)
    private Integer ordemExercicio;

    @Column(name = "observacao_carga", length = 100)
    private String observacaoCarga;

    public Integer getIdModeloExercicio() {
        return idModeloExercicio;
    }

    public ModeloTreinoDias getModeloTreinoDia() {
        return modeloTreinoDia;
    }

    public void setModeloTreinoDia(ModeloTreinoDias modeloTreinoDia) {
        this.modeloTreinoDia = modeloTreinoDia;
    }

    public Exercicio getExercicio() {
        return exercicio;
    }

    public void setExercicio(Exercicio exercicio) {
        this.exercicio = exercicio;
    }

    public Integer getSeries() {
        return series;
    }

    public void setSeries(Integer series) {
        this.series = series;
    }

    public Integer getRepeticoes() {
        return repeticoes;
    }

    public void setRepeticoes(Integer repeticoes) {
        this.repeticoes = repeticoes;
    }

    public Integer getDuracaoSegundos() {
        return duracaoSegundos;
    }

    public void setDuracaoSegundos(Integer duracaoSegundos) {
        this.duracaoSegundos = duracaoSegundos;
    }

    public Integer getOrdemExercicio() {
        return ordemExercicio;
    }

    public void setOrdemExercicio(Integer ordemExercicio) {
        this.ordemExercicio = ordemExercicio;
    }

    public String getObservacaoCarga() {
        return observacaoCarga;
    }

    public void setObservacaoCarga(String observacaoCarga) {
        this.observacaoCarga = observacaoCarga;
    }
}
