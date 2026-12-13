
package com.sloadfit.sloadfit.api.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "treino_exercicios")
public class TreinoExercicio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_treino_exercicio")
    private Integer idTreinoExercicio;

    @ManyToOne
    @JoinColumn(name = "id_treino", nullable = false)
    private Treino treino;

    @ManyToOne
    @JoinColumn(name = "id_exercicio", nullable = false)
    private Exercicio exercicio;

    @Column(name = "series", nullable = false)
    private Integer series;

    @Column(name = "repeticoes")
    private Integer repeticoes;

    @Column(name = "carga", precision = 6, scale = 2)
    private BigDecimal carga;

    @Column(name = "observacao_carga", length = 100)
    private String observacaoCarga;

    @Column(name = "duracao_segundos")
    private Integer duracaoSegundos;

    @Column(name = "ordem_exercicio", nullable = false)
    private Integer ordemExercicio;

    public Integer getIdTreinoExercicio() {
        return idTreinoExercicio;
    }

    public Treino getTreino() {
        return treino;
    }

    public void setTreino(Treino treino) {
        this.treino = treino;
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

    public BigDecimal getCarga() {
        return carga;
    }

    public void setCarga(BigDecimal carga) {
        this.carga = carga;
    }

    public String getObservacaoCarga() {
        return observacaoCarga;
    }

    public void setObservacaoCarga(String observacaoCarga) {
        this.observacaoCarga = observacaoCarga;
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
}
