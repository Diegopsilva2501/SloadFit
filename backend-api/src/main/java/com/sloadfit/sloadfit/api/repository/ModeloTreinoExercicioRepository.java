
package com.sloadfit.sloadfit.api.repository;

import com.sloadfit.sloadfit.api.entity.ModeloTreinoExercicio;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ModeloTreinoExercicioRepository
        extends JpaRepository<ModeloTreinoExercicio, Integer> {

    List<ModeloTreinoExercicio>
    findByModeloTreinoDia_IdModeloDiaOrderByOrdemExercicioAsc(Integer idModeloDia);
}
