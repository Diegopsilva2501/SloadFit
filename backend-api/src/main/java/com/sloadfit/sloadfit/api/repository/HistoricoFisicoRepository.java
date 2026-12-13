
package com.sloadfit.sloadfit.api.repository;

import com.sloadfit.sloadfit.api.entity.HistoricoFisico;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface HistoricoFisicoRepository
        extends JpaRepository<HistoricoFisico, Integer> {

    Optional<HistoricoFisico> findByUsuario_IdUsuario(Integer idUsuario);
}
