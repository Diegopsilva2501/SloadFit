
package com.sloadfit.sloadfit.api.repository;

import com.sloadfit.sloadfit.api.entity.ExecucaoTreinoExercicio;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ExecucaoTreinoExercicioRepository
        extends JpaRepository<ExecucaoTreinoExercicio, Integer> {

    List<ExecucaoTreinoExercicio>
    findByExecucaoTreino_IdExecucao(Integer idExecucao);

    Optional<ExecucaoTreinoExercicio>
    findByExecucaoTreino_IdExecucaoAndTreinoExercicio_IdTreinoExercicio(
            Integer idExecucao,
            Integer idTreinoExercicio
    );

    // Conta todos os exercícios de uma execução.
    long countByExecucaoTreino_IdExecucao(Integer idExecucao);

    // Conta somente os exercícios concluídos.
    long countByExecucaoTreino_IdExecucaoAndConcluidoTrue(
            Integer idExecucao
    );
}
