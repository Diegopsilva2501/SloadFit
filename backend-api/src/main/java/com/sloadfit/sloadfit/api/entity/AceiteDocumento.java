
package com.sloadfit.sloadfit.api.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "aceites_documentos")
public class AceiteDocumento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_aceite")
    private Integer idAceite;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuario usuario;

    @Column(name = "tipo_documento", nullable = false, length = 50)
    private String tipoDocumento;

    @Column(name = "versao_documento", nullable = false, length = 20)
    private String versaoDocumento;

    @Column(name = "data_aceite", nullable = false, updatable = false)
    private LocalDateTime dataAceite;

    @PrePersist
    protected void antesDeSalvar() {
        if (dataAceite == null) {
            dataAceite = LocalDateTime.now();
        }
    }

    public Integer getIdAceite() {
        return idAceite;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public String getVersaoDocumento() {
        return versaoDocumento;
    }

    public void setVersaoDocumento(String versaoDocumento) {
        this.versaoDocumento = versaoDocumento;
    }

    public LocalDateTime getDataAceite() {
        return dataAceite;
    }
}
