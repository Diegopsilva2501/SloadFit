
package com.sloadfit.sloadfit.api.repository;

import com.sloadfit.sloadfit.api.entity.ModelosTreino;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ModelosTreinoRepository
        extends JpaRepository<ModelosTreino, Integer> {

    Optional<ModelosTreino> findByTipoObjetivo_IdTipoObjetivoAndQuantidadeDias(
            Integer idTipoObjetivo,
            Integer quantidadeDias
    );
}
