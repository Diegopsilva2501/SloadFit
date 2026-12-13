
package com.sloadfit.sloadfit.api.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "tipos_objetivo")
public class TipoObjetivo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_tipo_objetivo")
    private Integer idTipoObjetivo;

    @Column(name = "nome_objetivo", nullable = false, unique = true, length = 30)
    private String nomeObjetivo;

    public Integer getIdTipoObjetivo() {
        return idTipoObjetivo;
    }

    public String getNomeObjetivo() {
        return nomeObjetivo;
    }

    public void setNomeObjetivo(String nomeObjetivo) {
        this.nomeObjetivo = nomeObjetivo;
    }
}
