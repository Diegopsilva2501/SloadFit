package com.sloadfit.sloadfit.api.repository;

import com.sloadfit.sloadfit.api.entity.Objetivo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ObjetivoRepository extends JpaRepository<Objetivo, Integer> {

    Optional<Objetivo> findByUsuario_IdUsuario(Integer idUsuario);

}
