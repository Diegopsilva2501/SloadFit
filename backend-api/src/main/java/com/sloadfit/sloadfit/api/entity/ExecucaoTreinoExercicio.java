
package com.sloadfit.sloadfit.api.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(
        name = "execucao_treino_exercicios",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_execucao_treino_exercicio",
                        columnNames = {"id_execucao", "id_treino_exercicio"}
                )
        }
)
public class ExecucaoTreinoExercicio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_execucao_exercicio")
    private Integer idExecucaoExercicio;

    @ManyToOne
    @JoinColumn(name = "id_execucao", nullable = false)
    private ExecucaoTreino execucaoTreino;

    @ManyToOne
    @JoinColumn(name = "id_treino_exercicio", nullable = false)
    private TreinoExercicio treinoExercicio;

    @Column(name = "concluido", nullable = false)
    private Boolean concluido = false;

    @Column(name = "data_conclusao")
    private LocalDateTime dataConclusao;

    public Integer getIdExecucaoExercicio() {
        return idExecucaoExercicio;
    }

    public ExecucaoTreino getExecucaoTreino() {
        return execucaoTreino;
    }

    public void setExecucaoTreino(ExecucaoTreino execucaoTreino) {
        this.execucaoTreino = execucaoTreino;
    }

    public TreinoExercicio getTreinoExercicio() {
        return treinoExercicio;
    }

    public void setTreinoExercicio(TreinoExercicio treinoExercicio) {
        this.treinoExercicio = treinoExercicio;
    }

    public Boolean getConcluido() {
        return concluido;
    }

    public void setConcluido(Boolean concluido) {
        this.concluido = concluido;
    }

    public LocalDateTime getDataConclusao() {
        return dataConclusao;
    }

    public void setDataConclusao(LocalDateTime dataConclusao) {
        this.dataConclusao = dataConclusao;
    }
}
