
package com.sloadfit.sloadfit.api.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "exercicios")
public class Exercicio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_exercicio")
    private Integer idExercicio;

    @Column(name = "id_grupo", nullable = false)
    private Integer idGrupo;

    @Column(name = "nome_exercicio", nullable = false, length = 100)
    private String nomeExercicio;

    @Column(name = "descricao", columnDefinition = "TEXT")
    private String descricao;

    public Integer getIdExercicio() {
        return idExercicio;
    }

    public Integer getIdGrupo() {
        return idGrupo;
    }

    public void setIdGrupo(Integer idGrupo) {
        this.idGrupo = idGrupo;
    }

    public String getNomeExercicio() {
        return nomeExercicio;
    }

    public void setNomeExercicio(String nomeExercicio) {
        this.nomeExercicio = nomeExercicio;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}
