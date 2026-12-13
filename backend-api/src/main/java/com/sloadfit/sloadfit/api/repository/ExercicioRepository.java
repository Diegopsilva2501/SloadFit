
package com.sloadfit.sloadfit.api.repository;

import com.sloadfit.sloadfit.api.entity.Exercicio;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExercicioRepository extends JpaRepository<Exercicio, Integer> {

    List<Exercicio> findByIdGrupo(Integer idGrupo);
}
