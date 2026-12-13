
package com.sloadfit.sloadfit.api.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "limitacoes_fisicas")
public class LimitacaoFisica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_limitacao")
    private Integer idLimitacao;

    @OneToOne
    @JoinColumn(name = "id_usuario", nullable = false, unique = true)
    private Usuario usuario;

    @Column(name = "deficiencia", nullable = false)
    private Boolean deficiencia;

    @Column(name = "mobilidade", nullable = false)
    private Boolean mobilidade;

    @Column(name = "restricao", nullable = false)
    private Boolean restricao;

    @Column(name = "outra_limitacao", length = 255)
    private String outraLimitacao;

    public Integer getIdLimitacao() {
        return idLimitacao;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Boolean getDeficiencia() {
        return deficiencia;
    }

    public void setDeficiencia(Boolean deficiencia) {
        this.deficiencia = deficiencia;
    }

    public Boolean getMobilidade() {
        return mobilidade;
    }

    public void setMobilidade(Boolean mobilidade) {
        this.mobilidade = mobilidade;
    }

    public Boolean getRestricao() {
        return restricao;
    }

    public void setRestricao(Boolean restricao) {
        this.restricao = restricao;
    }

    public String getOutraLimitacao() {
        return outraLimitacao;
    }

    public void setOutraLimitacao(String outraLimitacao) {
        this.outraLimitacao = outraLimitacao;
    }
}
