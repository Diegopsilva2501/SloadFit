
package com.sloadfit.sloadfit.api.repository;

import com.sloadfit.sloadfit.api.entity.CaracteristicasExercicios;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CaracteristicasExerciciosRepository
        extends JpaRepository<CaracteristicasExercicios, Integer> {

    Optional<CaracteristicasExercicios> findByExercicio_IdExercicio(
            Integer idExercicio
    );
}
