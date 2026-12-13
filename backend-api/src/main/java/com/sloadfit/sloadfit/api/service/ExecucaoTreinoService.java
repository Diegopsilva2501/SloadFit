
package com.sloadfit.sloadfit.api.service;

import com.sloadfit.sloadfit.api.dto.*;
import com.sloadfit.sloadfit.api.entity.*;
import com.sloadfit.sloadfit.api.repository.*;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class ExecucaoTreinoService {

    private final UsuarioRepository usuarioRepository;
    private final TreinoRepository treinoRepository;
    private final TreinoExercicioRepository treinoExercicioRepository;
    private final ExecucaoTreinoRepository execucaoTreinoRepository;
    private final ExecucaoTreinoExercicioRepository execucaoTreinoExercicioRepository;

    public ExecucaoTreinoService(
            UsuarioRepository usuarioRepository,
            TreinoRepository treinoRepository,
            TreinoExercicioRepository treinoExercicioRepository,
            ExecucaoTreinoRepository execucaoTreinoRepository,
            ExecucaoTreinoExercicioRepository execucaoTreinoExercicioRepository) {

        this.usuarioRepository = usuarioRepository;
        this.treinoRepository = treinoRepository;
        this.treinoExercicioRepository = treinoExercicioRepository;
        this.execucaoTreinoRepository = execucaoTreinoRepository;
        this.execucaoTreinoExercicioRepository = execucaoTreinoExercicioRepository;
    }

    // =========================================================
    // INICIAR OU RECUPERAR EXECUÇÃO DO TREINO
    // =========================================================

    @Transactional
    public ExecucaoDetalhadaResponse iniciarTreino(
            Integer idUsuario,
            Integer idTreino) {

        if (idUsuario == null || idUsuario <= 0 ||
                idTreino == null || idTreino <= 0) {

            throw new IllegalArgumentException(
                    "ID do usuário ou do treino inválido."
            );
        }

        usuarioRepository.findById(idUsuario)
                .orElseThrow(() -> new IllegalStateException(
                        "Usuário não encontrado."
                ));

        Treino treino = treinoRepository.findById(idTreino)
                .orElseThrow(() -> new IllegalStateException(
                        "Treino não encontrado."
                ));

        if (treino.getUsuario() == null ||
                !idUsuario.equals(treino.getUsuario().getIdUsuario())) {

            throw new IllegalStateException(
                    "Este treino não pertence ao usuário informado."
            );
        }

        Optional<ExecucaoTreino> execucaoExistente =
                execucaoTreinoRepository
                        .findFirstByTreino_IdTreinoAndTreino_Usuario_IdUsuarioOrderByDataInicioDesc(
                                idTreino,
                                idUsuario
                        );

        if (execucaoExistente.isPresent()) {

            ExecucaoTreino execucao = execucaoExistente.get();

            List<ExecucaoTreinoExercicio> exerciciosSalvos =
                    execucaoTreinoExercicioRepository
                            .findByExecucaoTreino_IdExecucao(
                                    execucao.getIdExecucao()
                            );

            return montarExecucaoDetalhada(
                    execucao,
                    exerciciosSalvos
            );
        }

        List<TreinoExercicio> exercicios =
                treinoExercicioRepository
                        .findByTreino_IdTreinoOrderByOrdemExercicioAsc(
                                idTreino
                        );

        if (exercicios == null || exercicios.isEmpty()) {

            throw new IllegalStateException(
                    "Este treino não possui exercícios cadastrados."
            );
        }

        ExecucaoTreino execucao = new ExecucaoTreino();

        execucao.setTreino(treino);
        execucao.setDataInicio(LocalDateTime.now());
        execucao.setStatus("EM_ANDAMENTO");

        ExecucaoTreino execucaoSalva =
                execucaoTreinoRepository.save(execucao);

        List<ExecucaoTreinoExercicio> exerciciosSalvos =
                new ArrayList<>();

        for (TreinoExercicio exercicio : exercicios) {

            ExecucaoTreinoExercicio execucaoExercicio =
                    new ExecucaoTreinoExercicio();

            execucaoExercicio.setExecucaoTreino(execucaoSalva);
            execucaoExercicio.setTreinoExercicio(exercicio);
            execucaoExercicio.setConcluido(false);

            ExecucaoTreinoExercicio salvo =
                    execucaoTreinoExercicioRepository.save(
                            execucaoExercicio
                    );

            exerciciosSalvos.add(salvo);
        }

        return montarExecucaoDetalhada(
                execucaoSalva,
                exerciciosSalvos
        );
    }

    // =========================================================
    // CONCLUIR EXERCÍCIO INDIVIDUAL
    // =========================================================

    @Transactional
    public ExecucaoExercicioResponse concluirExercicio(
            Integer idExecucao,
            Integer idTreinoExercicio) {

        if (idExecucao == null || idExecucao <= 0 ||
                idTreinoExercicio == null ||
                idTreinoExercicio <= 0) {

            throw new IllegalArgumentException(
                    "ID da execução ou do exercício inválido."
            );
        }

        ExecucaoTreino execucao = execucaoTreinoRepository
                .findById(idExecucao)
                .orElseThrow(() -> new IllegalStateException(
                        "Execução de treino não encontrada."
                ));

        if (!"EM_ANDAMENTO".equals(execucao.getStatus())) {

            throw new IllegalStateException(
                    "Esta execução já foi finalizada."
            );
        }

        ExecucaoTreinoExercicio execucaoExercicio =
                execucaoTreinoExercicioRepository
                        .findByExecucaoTreino_IdExecucaoAndTreinoExercicio_IdTreinoExercicio(
                                idExecucao,
                                idTreinoExercicio
                        )
                        .orElseThrow(() -> new IllegalStateException(
                                "Exercício não encontrado nesta execução."
                        ));

        if (!Boolean.TRUE.equals(execucaoExercicio.getConcluido())) {

            execucaoExercicio.setConcluido(true);
            execucaoExercicio.setDataConclusao(LocalDateTime.now());
        }

        ExecucaoTreinoExercicio salvo =
                execucaoTreinoExercicioRepository.save(
                        execucaoExercicio
                );

        return montarExercicioResponse(salvo);
    }

    // =========================================================
    // DESMARCAR EXERCÍCIO INDIVIDUAL
    // =========================================================

    @Transactional
    public ExecucaoExercicioResponse desmarcarExercicio(
            Integer idExecucao,
            Integer idTreinoExercicio) {

        if (idExecucao == null || idExecucao <= 0 ||
                idTreinoExercicio == null ||
                idTreinoExercicio <= 0) {

            throw new IllegalArgumentException(
                    "ID da execução ou do exercício inválido."
            );
        }

        ExecucaoTreino execucao = execucaoTreinoRepository
                .findById(idExecucao)
                .orElseThrow(() -> new IllegalStateException(
                        "Execução de treino não encontrada."
                ));

        ExecucaoTreinoExercicio execucaoExercicio =
                execucaoTreinoExercicioRepository
                        .findByExecucaoTreino_IdExecucaoAndTreinoExercicio_IdTreinoExercicio(
                                idExecucao,
                                idTreinoExercicio
                        )
                        .orElseThrow(() -> new IllegalStateException(
                                "Exercício não encontrado nesta execução."
                        ));

        execucaoExercicio.setConcluido(false);
        execucaoExercicio.setDataConclusao(null);

        ExecucaoTreinoExercicio salvo =
                execucaoTreinoExercicioRepository.save(
                        execucaoExercicio
                );

        if ("CONCLUIDO".equals(execucao.getStatus())) {

            execucao.setStatus("EM_ANDAMENTO");
            execucao.setDataConclusao(null);

            execucaoTreinoRepository.save(execucao);
        }

        return montarExercicioResponse(salvo);
    }

    // =========================================================
    // FINALIZAR EXECUÇÃO DO TREINO
    // =========================================================

    @Transactional
    public ExecucaoTreinoResponse finalizarTreino(Integer idExecucao) {

        if (idExecucao == null || idExecucao <= 0) {

            throw new IllegalArgumentException(
                    "ID da execução inválido."
            );
        }

        ExecucaoTreino execucao = execucaoTreinoRepository
                .findById(idExecucao)
                .orElseThrow(() -> new IllegalStateException(
                        "Execução de treino não encontrada."
                ));

        if (!"EM_ANDAMENTO".equals(execucao.getStatus())) {

            throw new IllegalStateException(
                    "Esta execução já foi finalizada."
            );
        }

        List<ExecucaoTreinoExercicio> exercicios =
                execucaoTreinoExercicioRepository
                        .findByExecucaoTreino_IdExecucao(idExecucao);

        if (exercicios == null || exercicios.isEmpty()) {

            throw new IllegalStateException(
                    "Esta execução não possui exercícios."
            );
        }

        boolean todosConcluidos = exercicios.stream()
                .allMatch(exercicio ->
                        Boolean.TRUE.equals(exercicio.getConcluido())
                );

        if (!todosConcluidos) {

            throw new IllegalStateException(
                    "Não é possível finalizar. Existem exercícios pendentes."
            );
        }

        execucao.setStatus("CONCLUIDO");
        execucao.setDataConclusao(LocalDateTime.now());

        ExecucaoTreino salva =
                execucaoTreinoRepository.save(execucao);

        return montarExecucaoResponse(salva);
    }

    // =========================================================
    // CONSULTAR DETALHES DE UMA EXECUÇÃO
    // =========================================================

    @Transactional(readOnly = true)
    public ExecucaoDetalhadaResponse consultarExecucao(
            Integer idExecucao) {

        if (idExecucao == null || idExecucao <= 0) {

            throw new IllegalArgumentException(
                    "ID da execução inválido."
            );
        }

        ExecucaoTreino execucao = execucaoTreinoRepository
                .findById(idExecucao)
                .orElseThrow(() -> new IllegalStateException(
                        "Execução de treino não encontrada."
                ));

        List<ExecucaoTreinoExercicio> exercicios =
                execucaoTreinoExercicioRepository
                        .findByExecucaoTreino_IdExecucao(idExecucao);

        return montarExecucaoDetalhada(execucao, exercicios);
    }

    // =========================================================
    // CONSULTAR PROGRESSO DE TODOS OS TREINOS DO USUÁRIO
    // =========================================================

    @Transactional(readOnly = true)
    public List<ProgressoTreinoResponse> consultarProgressoUsuario(
            Integer idUsuario) {

        if (idUsuario == null || idUsuario <= 0) {

            throw new IllegalArgumentException(
                    "ID do usuário inválido."
            );
        }

        usuarioRepository.findById(idUsuario)
                .orElseThrow(() -> new IllegalStateException(
                        "Usuário não encontrado."
                ));

        List<ExecucaoTreino> execucoes =
                execucaoTreinoRepository
                        .findByTreino_Usuario_IdUsuarioOrderByDataInicioDesc(
                                idUsuario
                        );

        List<ProgressoTreinoResponse> progresso =
                new ArrayList<>();

        Set<Integer> treinosProcessados = new HashSet<>();

        for (ExecucaoTreino execucao : execucoes) {

            Integer idTreino =
                    execucao.getTreino().getIdTreino();

            if (!treinosProcessados.add(idTreino)) {
                continue;
            }

            Integer idExecucao = execucao.getIdExecucao();

            long totalExercicios =
                    execucaoTreinoExercicioRepository
                            .countByExecucaoTreino_IdExecucao(
                                    idExecucao
                            );

            long exerciciosConcluidos =
                    execucaoTreinoExercicioRepository
                            .countByExecucaoTreino_IdExecucaoAndConcluidoTrue(
                                    idExecucao
                            );

            int percentual = totalExercicios > 0
                    ? (int) (
                    (exerciciosConcluidos * 100)
                            / totalExercicios
            )
                    : 0;

            progresso.add(new ProgressoTreinoResponse(
                    idTreino,
                    idExecucao,
                    totalExercicios,
                    exerciciosConcluidos,
                    percentual,
                    execucao.getStatus()
            ));
        }

        return progresso;
    }

    // =========================================================
    // CONSULTAR HISTÓRICO DE EXECUÇÕES DO USUÁRIO
    // =========================================================

    @Transactional(readOnly = true)
    public List<HistoricoTreinoResponse> consultarHistoricoUsuario(
            Integer idUsuario) {

        if (idUsuario == null || idUsuario <= 0) {

            throw new IllegalArgumentException(
                    "ID do usuário inválido."
            );
        }

        usuarioRepository.findById(idUsuario)
                .orElseThrow(() -> new IllegalStateException(
                        "Usuário não encontrado."
                ));

        List<ExecucaoTreino> execucoes =
                execucaoTreinoRepository
                        .findByTreino_Usuario_IdUsuarioOrderByDataInicioDesc(
                                idUsuario
                        );

        List<HistoricoTreinoResponse> historico =
                new ArrayList<>();

        for (ExecucaoTreino execucao : execucoes) {

            Integer idExecucao = execucao.getIdExecucao();

            long totalExercicios =
                    execucaoTreinoExercicioRepository
                            .countByExecucaoTreino_IdExecucao(
                                    idExecucao
                            );

            long exerciciosConcluidos =
                    execucaoTreinoExercicioRepository
                            .countByExecucaoTreino_IdExecucaoAndConcluidoTrue(
                                    idExecucao
                            );

            int percentual = totalExercicios > 0
                    ? (int) (
                    (exerciciosConcluidos * 100)
                            / totalExercicios
            )
                    : 0;

            historico.add(new HistoricoTreinoResponse(
                    idExecucao,
                    execucao.getTreino().getIdTreino(),
                    execucao.getTreino().getNomeTreino(),
                    execucao.getDataInicio(),
                    execucao.getDataConclusao(),
                    execucao.getStatus(),
                    totalExercicios,
                    exerciciosConcluidos,
                    percentual
            ));
        }

        return historico;
    }

    // =========================================================
    // CONVERTER EXECUÇÃO PARA DTO
    // =========================================================

    private ExecucaoTreinoResponse montarExecucaoResponse(
            ExecucaoTreino execucao) {

        return new ExecucaoTreinoResponse(
                execucao.getIdExecucao(),
                execucao.getTreino().getIdTreino(),
                execucao.getTreino().getNomeTreino(),
                execucao.getDataInicio(),
                execucao.getDataConclusao(),
                execucao.getStatus()
        );
    }

    // =========================================================
    // CONVERTER EXERCÍCIO PARA DTO
    // =========================================================

    private ExecucaoExercicioResponse montarExercicioResponse(
            ExecucaoTreinoExercicio execucaoExercicio) {

        TreinoExercicio treinoExercicio =
                execucaoExercicio.getTreinoExercicio();

        Exercicio exercicio = treinoExercicio.getExercicio();

        return new ExecucaoExercicioResponse(
                execucaoExercicio.getIdExecucaoExercicio(),
                treinoExercicio.getIdTreinoExercicio(),
                exercicio.getIdExercicio(),
                exercicio.getNomeExercicio(),
                exercicio.getDescricao(),
                treinoExercicio.getSeries(),
                treinoExercicio.getRepeticoes(),
                treinoExercicio.getDuracaoSegundos(),
                treinoExercicio.getOrdemExercicio(),
                treinoExercicio.getObservacaoCarga(),
                execucaoExercicio.getConcluido(),
                execucaoExercicio.getDataConclusao()
        );
    }

    // =========================================================
    // MONTAR RESPOSTA COMPLETA DA EXECUÇÃO
    // =========================================================

    private ExecucaoDetalhadaResponse montarExecucaoDetalhada(
            ExecucaoTreino execucao,
            List<ExecucaoTreinoExercicio> exercicios) {

        List<ExecucaoExercicioResponse> listaDTO =
                new ArrayList<>();

        for (ExecucaoTreinoExercicio exercicio : exercicios) {
            listaDTO.add(montarExercicioResponse(exercicio));
        }

        return new ExecucaoDetalhadaResponse(
                montarExecucaoResponse(execucao),
                listaDTO
        );
    }
}
