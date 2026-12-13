
package com.sloadfit.sloadfit.api.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "modelo_treino_dias")
public class ModeloTreinoDias {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_modelo_dia")
    private Integer idModeloDia;

    @ManyToOne
    @JoinColumn(name = "id_modelo", nullable = false)
    private ModelosTreino modeloTreino;

    @Column(name = "nome_treino", nullable = false, length = 50)
    private String nomeTreino;

    @Column(name = "dia_semana", nullable = false, length = 15)
    private String diaSemana;

    public Integer getIdModeloDia() {
        return idModeloDia;
    }

    public ModelosTreino getModeloTreino() {
        return modeloTreino;
    }

    public void setModeloTreino(ModelosTreino modeloTreino) {
        this.modeloTreino = modeloTreino;
    }

    public String getNomeTreino() {
        return nomeTreino;
    }

    public void setNomeTreino(String nomeTreino) {
        this.nomeTreino = nomeTreino;
    }

    public String getDiaSemana() {
        return diaSemana;
    }

    public void setDiaSemana(String diaSemana) {
        this.diaSemana = diaSemana;
    }
}
