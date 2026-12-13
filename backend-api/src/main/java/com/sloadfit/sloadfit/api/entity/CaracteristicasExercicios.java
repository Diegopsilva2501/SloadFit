
package com.sloadfit.sloadfit.api.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "caracteristicas_exercicios")
public class CaracteristicasExercicios {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_caracteristica")
    private Integer idCaracteristica;

    @OneToOne
    @JoinColumn(name = "id_exercicio", nullable = false, unique = true)
    private Exercicio exercicio;

    @Column(name = "possui_impacto", nullable = false)
    private Boolean possuiImpacto;

    @Column(name = "possui_salto", nullable = false)
    private Boolean possuiSalto;

    @Column(name = "exige_equilibrio", nullable = false)
    private Boolean exigeEquilibrio;

    @Column(name = "posicao", length = 30)
    private String posicao;

    @Column(name = "observacao", length = 255)
    private String observacao;

    public Integer getIdCaracteristica() {
        return idCaracteristica;
    }

    public void setIdCaracteristica(Integer idCaracteristica) {
        this.idCaracteristica = idCaracteristica;
    }

    public Exercicio getExercicio() {
        return exercicio;
    }

    public void setExercicio(Exercicio exercicio) {
        this.exercicio = exercicio;
    }

    public Boolean getPossuiImpacto() {
        return possuiImpacto;
    }

    public void setPossuiImpacto(Boolean possuiImpacto) {
        this.possuiImpacto = possuiImpacto;
    }

    public Boolean getPossuiSalto() {
        return possuiSalto;
    }

    public void setPossuiSalto(Boolean possuiSalto) {
        this.possuiSalto = possuiSalto;
    }

    public Boolean getExigeEquilibrio() {
        return exigeEquilibrio;
    }

    public void setExigeEquilibrio(Boolean exigeEquilibrio) {
        this.exigeEquilibrio = exigeEquilibrio;
    }

    public String getPosicao() {
        return posicao;
    }

    public void setPosicao(String posicao) {
        this.posicao = posicao;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }
}
