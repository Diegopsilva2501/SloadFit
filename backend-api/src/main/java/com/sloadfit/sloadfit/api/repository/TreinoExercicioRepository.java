
package com.sloadfit.sloadfit.api.repository;

import com.sloadfit.sloadfit.api.entity.TreinoExercicio;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TreinoExercicioRepository
        extends JpaRepository<TreinoExercicio, Integer> {

    List<TreinoExercicio>
    findByTreino_IdTreinoOrderByOrdemExercicioAsc(Integer idTreino);
}
