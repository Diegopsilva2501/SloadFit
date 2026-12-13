
package com.sloadfit.sloadfit.api.repository;

import com.sloadfit.sloadfit.api.entity.DiasTreino;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DiasTreinoRepository
        extends JpaRepository<DiasTreino, Integer> {

    Optional<DiasTreino> findByUsuario_IdUsuario(Integer idUsuario);
}
