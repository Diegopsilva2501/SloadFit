
package com.sloadfit.sloadfit.api.repository;

import com.sloadfit.sloadfit.api.entity.ExecucaoTreino;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ExecucaoTreinoRepository
        extends JpaRepository<ExecucaoTreino, Integer> {

    // Consultar todas as execuções de um treino.
    List<ExecucaoTreino> findByTreino_IdTreino(Integer idTreino);

    // Buscar a execução mais recente de um treino pertencente ao usuário.
    Optional<ExecucaoTreino>
    findFirstByTreino_IdTreinoAndTreino_Usuario_IdUsuarioOrderByDataInicioDesc(
            Integer idTreino,
            Integer idUsuario
    );

    // Consultar todas as execuções de um usuário,
    // começando pelas mais recentes.
    List<ExecucaoTreino>
    findByTreino_Usuario_IdUsuarioOrderByDataInicioDesc(Integer idUsuario);
}
