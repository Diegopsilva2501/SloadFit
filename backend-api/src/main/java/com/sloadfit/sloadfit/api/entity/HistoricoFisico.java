
package com.sloadfit.sloadfit.api.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "historico_fisico")
public class HistoricoFisico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_historico")
    private Integer idHistorico;

    @OneToOne
    @JoinColumn(name = "id_usuario", nullable = false, unique = true)
    private Usuario usuario;

    @Column(name = "fratura", nullable = false)
    private Boolean fratura;

    @Column(name = "escoliose", nullable = false)
    private Boolean escoliose;

    @Column(name = "lesao", nullable = false)
    private Boolean lesao;

    @Column(name = "dores", nullable = false)
    private Boolean dores;

    public Integer getIdHistorico() {
        return idHistorico;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Boolean getFratura() {
        return fratura;
    }

    public void setFratura(Boolean fratura) {
        this.fratura = fratura;
    }

    public Boolean getEscoliose() {
        return escoliose;
    }

    public void setEscoliose(Boolean escoliose) {
        this.escoliose = escoliose;
    }

    public Boolean getLesao() {
        return lesao;
    }

    public void setLesao(Boolean lesao) {
        this.lesao = lesao;
    }

    public Boolean getDores() {
        return dores;
    }

    public void setDores(Boolean dores) {
        this.dores = dores;
    }
}
