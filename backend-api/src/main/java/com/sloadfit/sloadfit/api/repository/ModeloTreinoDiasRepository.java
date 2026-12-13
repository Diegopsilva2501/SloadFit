
package com.sloadfit.sloadfit.api.repository;

import com.sloadfit.sloadfit.api.entity.ModeloTreinoDias;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ModeloTreinoDiasRepository
        extends JpaRepository<ModeloTreinoDias, Integer> {

    List<ModeloTreinoDias> findByModeloTreino_IdModelo(Integer idModelo);
}
