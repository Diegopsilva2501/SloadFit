
package com.sloadfit.sloadfit.api.repository;

import com.sloadfit.sloadfit.api.entity.Treino;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TreinoRepository extends JpaRepository<Treino, Integer> {

    List<Treino> findByUsuario_IdUsuario(Integer idUsuario);
}
