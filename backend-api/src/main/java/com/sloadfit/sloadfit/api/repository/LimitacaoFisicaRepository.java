
package com.sloadfit.sloadfit.api.repository;

import com.sloadfit.sloadfit.api.entity.LimitacaoFisica;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LimitacaoFisicaRepository
        extends JpaRepository<LimitacaoFisica, Integer> {

    Optional<LimitacaoFisica> findByUsuario_IdUsuario(Integer idUsuario);
}
