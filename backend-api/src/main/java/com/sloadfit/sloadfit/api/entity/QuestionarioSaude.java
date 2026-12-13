
package com.sloadfit.sloadfit.api.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "questionario_saude")
public class QuestionarioSaude {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_questionario")
    private Integer idQuestionario;

    @OneToOne
    @JoinColumn(name = "id_usuario", nullable = false, unique = true)
    private Usuario usuario;

    @Column(name = "diabetes", nullable = false)
    private Boolean diabetes;

    @Column(name = "pressao_alta", nullable = false)
    private Boolean pressaoAlta;

    @Column(name = "problemas_respiratorios", nullable = false)
    private Boolean problemasRespiratorios;

    @Column(name = "outra_condicao", nullable = false)
    private Boolean outraCondicao;

    @Column(name = "descricao_outra_condicao", length = 255)
    private String descricaoOutraCondicao;

    public Integer getIdQuestionario() {
        return idQuestionario;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Boolean getDiabetes() {
        return diabetes;
    }

    public void setDiabetes(Boolean diabetes) {
        this.diabetes = diabetes;
    }

    public Boolean getPressaoAlta() {
        return pressaoAlta;
    }

    public void setPressaoAlta(Boolean pressaoAlta) {
        this.pressaoAlta = pressaoAlta;
    }

    public Boolean getProblemasRespiratorios() {
        return problemasRespiratorios;
    }

    public void setProblemasRespiratorios(Boolean problemasRespiratorios) {
        this.problemasRespiratorios = problemasRespiratorios;
    }

    public Boolean getOutraCondicao() {
        return outraCondicao;
    }

    public void setOutraCondicao(Boolean outraCondicao) {
        this.outraCondicao = outraCondicao;
    }

    public String getDescricaoOutraCondicao() {
        return descricaoOutraCondicao;
    }

    public void setDescricaoOutraCondicao(String descricaoOutraCondicao) {
        this.descricaoOutraCondicao = descricaoOutraCondicao;
    }
}
