
package com.sloadfit.sloadfit.api.service;

import com.sloadfit.sloadfit.api.dto.TreinoDiaResponse;
import com.sloadfit.sloadfit.api.dto.TreinoExercicioResponse;
import com.sloadfit.sloadfit.api.dto.TreinoGeradoResponse;

import com.sloadfit.sloadfit.api.entity.*;
import com.sloadfit.sloadfit.api.repository.*;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@Service
public class GeradorTreinoService {

    private final ObjetivoRepository objetivoRepository;
    private final DiasTreinoRepository diasTreinoRepository;
    private final QuestionarioSaudeRepository questionarioSaudeRepository;
    private final HistoricoFisicoRepository historicoFisicoRepository;
    private final LimitacaoFisicaRepository limitacaoFisicaRepository;
    private final ModelosTreinoRepository modelosTreinoRepository;
    private final ModeloTreinoDiasRepository modeloTreinoDiasRepository;
    private final ModeloTreinoExercicioRepository modeloTreinoExercicioRepository;
    private final TreinoRepository treinoRepository;
    private final TreinoExercicioRepository treinoExercicioRepository;
    private final CaracteristicasExerciciosRepository caracteristicasExerciciosRepository;

    public GeradorTreinoService(
            ObjetivoRepository objetivoRepository,
            DiasTreinoRepository diasTreinoRepository,
            QuestionarioSaudeRepository questionarioSaudeRepository,
            HistoricoFisicoRepository historicoFisicoRepository,
            LimitacaoFisicaRepository limitacaoFisicaRepository,
            ModelosTreinoRepository modelosTreinoRepository,
            ModeloTreinoDiasRepository modeloTreinoDiasRepository,
            ModeloTreinoExercicioRepository modeloTreinoExercicioRepository,
            TreinoRepository treinoRepository,
            TreinoExercicioRepository treinoExercicioRepository,
            CaracteristicasExerciciosRepository caracteristicasExerciciosRepository) {

        this.objetivoRepository = objetivoRepository;
        this.diasTreinoRepository = diasTreinoRepository;
        this.questionarioSaudeRepository = questionarioSaudeRepository;
        this.historicoFisicoRepository = historicoFisicoRepository;
        this.limitacaoFisicaRepository = limitacaoFisicaRepository;
        this.modelosTreinoRepository = modelosTreinoRepository;
        this.modeloTreinoDiasRepository = modeloTreinoDiasRepository;
        this.modeloTreinoExercicioRepository = modeloTreinoExercicioRepository;
        this.treinoRepository = treinoRepository;
        this.treinoExercicioRepository = treinoExercicioRepository;
        this.caracteristicasExerciciosRepository = caracteristicasExerciciosRepository;
    }

    // =========================================================
    // GERAÇÃO DE TREINO
    // =========================================================

    @Transactional
    public TreinoGeradoResponse gerarTreino(Integer idUsuario) {

        if (idUsuario == null || idUsuario <= 0) {
            throw new IllegalArgumentException("ID do usuário inválido.");
        }

        // 1. Impede a geração duplicada de treinos.
        if (!treinoRepository.findByUsuario_IdUsuario(idUsuario).isEmpty()) {
            throw new IllegalStateException(
                    "Este usuário já possui um treino cadastrado."
            );
        }

        // 2. Busca o objetivo do usuário.
        Objetivo objetivo = objetivoRepository
                .findByUsuario_IdUsuario(idUsuario)
                .orElseThrow(() -> new IllegalStateException(
                        "Objetivo do usuário não encontrado."
                ));

        if (objetivo.getTipoObjetivo() == null) {
            throw new IllegalStateException(
                    "O tipo de objetivo do usuário não foi definido."
            );
        }

        // 3. Busca a quantidade de dias de treino.
        DiasTreino diasTreino = diasTreinoRepository
                .findByUsuario_IdUsuario(idUsuario)
                .orElseThrow(() -> new IllegalStateException(
                        "Dias de treino do usuário não encontrados."
                ));

        Integer quantidadeDias = diasTreino.getQuantidadeDias();

        if (quantidadeDias == null || quantidadeDias <= 0) {
            throw new IllegalStateException(
                    "A quantidade de dias de treino é inválida."
            );
        }

        // 4. Localiza o modelo correspondente ao objetivo e aos dias.
        Integer idTipoObjetivo =
                objetivo.getTipoObjetivo().getIdTipoObjetivo();

        ModelosTreino modelo = modelosTreinoRepository
                .findByTipoObjetivo_IdTipoObjetivoAndQuantidadeDias(
                        idTipoObjetivo,
                        quantidadeDias
                )
                .orElseThrow(() -> new IllegalStateException(
                        "Não foi encontrado um modelo de treino para o objetivo e a quantidade de dias selecionados."
                ));

        // 5. Busca as informações do questionário.
        QuestionarioSaude questionario = questionarioSaudeRepository
                .findByUsuario_IdUsuario(idUsuario)
                .orElseThrow(() -> new IllegalStateException(
                        "Questionário de saúde não encontrado."
                ));

        HistoricoFisico historico = historicoFisicoRepository
                .findByUsuario_IdUsuario(idUsuario)
                .orElseThrow(() -> new IllegalStateException(
                        "Histórico físico não encontrado."
                ));

        LimitacaoFisica limitacoes = limitacaoFisicaRepository
                .findByUsuario_IdUsuario(idUsuario)
                .orElseThrow(() -> new IllegalStateException(
                        "Informações de limitações físicas não encontradas."
                ));

        // 6. Verifica se existem respostas que merecem atenção individualizada.
        boolean possuiIndicadoresAtencao =
                possuiIndicadoresAtencao(questionario, historico, limitacoes);

        Set<String> alertasSaude = new LinkedHashSet<>();
        Set<String> observacoesExercicios = new LinkedHashSet<>();

        if (possuiIndicadoresAtencao) {
            alertasSaude.add(
                    "Suas respostas ao questionário indicam condições de saúde, histórico ou limitações que merecem atenção individualizada. Considere discutir a adequação do treino com um profissional qualificado."
            );
        }

        // 7. Busca os dias que compõem o modelo.
        List<ModeloTreinoDias> diasModelo =
                modeloTreinoDiasRepository
                        .findByModeloTreino_IdModelo(modelo.getIdModelo());

        if (diasModelo == null || diasModelo.isEmpty()) {
            throw new IllegalStateException(
                    "O modelo selecionado não possui dias de treino cadastrados."
            );
        }

        List<TreinoDiaResponse> treinosGerados = new ArrayList<>();

        // 8. Percorre cada dia do modelo.
        for (ModeloTreinoDias diaModelo : diasModelo) {

            List<ModeloTreinoExercicio> exerciciosModelo =
                    modeloTreinoExercicioRepository
                            .findByModeloTreinoDia_IdModeloDiaOrderByOrdemExercicioAsc(
                                    diaModelo.getIdModeloDia()
                            );

            if (exerciciosModelo == null || exerciciosModelo.isEmpty()) {
                throw new IllegalStateException(
                        "O dia " + diaModelo.getNomeTreino()
                                + " não possui exercícios cadastrados."
                );
            }

            // Cria o treino correspondente ao dia.
            Treino treino = new Treino();

            treino.setUsuario(objetivo.getUsuario());
            treino.setTipoObjetivo(objetivo.getTipoObjetivo());
            treino.setNomeTreino(diaModelo.getNomeTreino());
            treino.setDiaSemana(diaModelo.getDiaSemana());

            Treino treinoSalvo = treinoRepository.save(treino);

            List<TreinoExercicioResponse> exerciciosResposta =
                    new ArrayList<>();

            // 9. Percorre os exercícios do dia.
            for (ModeloTreinoExercicio exercicioModelo : exerciciosModelo) {

                Exercicio exercicio = exercicioModelo.getExercicio();

                if (exercicio == null) {
                    throw new IllegalStateException(
                            "Foi encontrado um exercício inválido no modelo."
                    );
                }

                // Busca as características cadastradas para o exercício.
                CaracteristicasExercicios caracteristicas =
                        caracteristicasExerciciosRepository
                                .findByExercicio_IdExercicio(
                                        exercicio.getIdExercicio()
                                )
                                .orElseThrow(() -> new IllegalStateException(
                                        "Características não encontradas para o exercício: "
                                                + exercicio.getNomeExercicio()
                                ));

                // Registra observações informativas sobre o exercício.
                adicionarAlertasCaracteristicas(
                        observacoesExercicios,
                        exercicio,
                        caracteristicas
                );

                // Cria o exercício dentro do treino do usuário.
                TreinoExercicio treinoExercicio = new TreinoExercicio();

                treinoExercicio.setTreino(treinoSalvo);
                treinoExercicio.setExercicio(exercicio);
                treinoExercicio.setSeries(exercicioModelo.getSeries());
                treinoExercicio.setRepeticoes(exercicioModelo.getRepeticoes());

                // A carga real será definida pelo usuário posteriormente.
                treinoExercicio.setCarga(null);

                treinoExercicio.setObservacaoCarga(
                        exercicioModelo.getObservacaoCarga()
                );

                treinoExercicio.setDuracaoSegundos(
                        exercicioModelo.getDuracaoSegundos()
                );

                treinoExercicio.setOrdemExercicio(
                        exercicioModelo.getOrdemExercicio()
                );

                TreinoExercicio exercicioSalvo =
                        treinoExercicioRepository.save(treinoExercicio);

                // Monta a resposta que será enviada ao Android.
                TreinoExercicioResponse exercicioResponse =
                        new TreinoExercicioResponse(
                                exercicioSalvo.getExercicio().getIdExercicio(),
                                exercicioSalvo.getExercicio().getNomeExercicio(),
                                exercicioSalvo.getExercicio().getDescricao(),
                                exercicioSalvo.getSeries(),
                                exercicioSalvo.getRepeticoes(),
                                exercicioSalvo.getDuracaoSegundos(),
                                exercicioSalvo.getOrdemExercicio(),
                                exercicioSalvo.getObservacaoCarga()
                        );

                exerciciosResposta.add(exercicioResponse);
            }

            // 10. Monta o dia de treino.
            TreinoDiaResponse diaResponse = new TreinoDiaResponse(
                    treinoSalvo.getIdTreino(),
                    treinoSalvo.getNomeTreino(),
                    treinoSalvo.getDiaSemana(),
                    exerciciosResposta
            );

            treinosGerados.add(diaResponse);
        }

        // 11. Define o nível de atenção para a resposta.
        String nivelAtencao = possuiIndicadoresAtencao
                ? "ATENCAO_INDIVIDUALIZADA"
                : "SEM_ALERTA_IDENTIFICADO";

        // 12. Retorna o treino completo.
        return new TreinoGeradoResponse(
                idUsuario,
                nivelAtencao,
                new ArrayList<>(alertasSaude),
                new ArrayList<>(observacoesExercicios),
                treinosGerados
        );
    }

    // =========================================================
    // CONSULTA DE TREINOS JÁ SALVOS
    // =========================================================

    @Transactional(readOnly = true)
    public TreinoGeradoResponse consultarTreinos(Integer idUsuario) {

        if (idUsuario == null || idUsuario <= 0) {
            throw new IllegalArgumentException("ID do usuário inválido.");
        }

        // 1. Busca os treinos já cadastrados para o usuário.
        List<Treino> treinosSalvos =
                treinoRepository.findByUsuario_IdUsuario(idUsuario);

        // Se não houver treinos, retorna uma resposta vazia.
        // Isso permite que o Android abra o questionário.
        if (treinosSalvos == null || treinosSalvos.isEmpty()) {
            return new TreinoGeradoResponse(
                    idUsuario,
                    "SEM_ALERTA_IDENTIFICADO",
                    new ArrayList<>(),
                    new ArrayList<>(),
                    new ArrayList<>()
            );
        }

        // 2. Recupera as informações do questionário.
        QuestionarioSaude questionario = questionarioSaudeRepository
                .findByUsuario_IdUsuario(idUsuario)
                .orElseThrow(() -> new IllegalStateException(
                        "Questionário de saúde não encontrado."
                ));

        HistoricoFisico historico = historicoFisicoRepository
                .findByUsuario_IdUsuario(idUsuario)
                .orElseThrow(() -> new IllegalStateException(
                        "Histórico físico não encontrado."
                ));

        LimitacaoFisica limitacoes = limitacaoFisicaRepository
                .findByUsuario_IdUsuario(idUsuario)
                .orElseThrow(() -> new IllegalStateException(
                        "Informações de limitações físicas não encontradas."
                ));

        // 3. Recalcula o nível de atenção.
        boolean possuiAtencao =
                possuiIndicadoresAtencao(
                        questionario,
                        historico,
                        limitacoes
                );

        Set<String> alertasSaude = new LinkedHashSet<>();
        Set<String> observacoesExercicios = new LinkedHashSet<>();

        if (possuiAtencao) {
            alertasSaude.add(
                    "Suas respostas ao questionário indicam condições de saúde, histórico ou limitações que merecem atenção individualizada. Considere discutir a adequação do treino com um profissional qualificado."
            );
        }

        // 4. Reconstrói a lista de treinos salvos.
        List<TreinoDiaResponse> treinosResposta = new ArrayList<>();

        for (Treino treino : treinosSalvos) {

            List<TreinoExercicio> exerciciosSalvos =
                    treinoExercicioRepository
                            .findByTreino_IdTreinoOrderByOrdemExercicioAsc(
                                    treino.getIdTreino()
                            );

            List<TreinoExercicioResponse> exerciciosResposta =
                    new ArrayList<>();

            for (TreinoExercicio exercicioSalvo : exerciciosSalvos) {

                Exercicio exercicio = exercicioSalvo.getExercicio();

                if (exercicio == null) {
                    throw new IllegalStateException(
                            "Foi encontrado um exercício inválido no treino."
                    );
                }

                // Busca as características do exercício.
                CaracteristicasExercicios caracteristicas =
                        caracteristicasExerciciosRepository
                                .findByExercicio_IdExercicio(
                                        exercicio.getIdExercicio()
                                )
                                .orElseThrow(() -> new IllegalStateException(
                                        "Características não encontradas para o exercício: "
                                                + exercicio.getNomeExercicio()
                                ));

                // Reconstrói as observações dos exercícios.
                adicionarAlertasCaracteristicas(
                        observacoesExercicios,
                        exercicio,
                        caracteristicas
                );

                // Monta os dados do exercício salvo.
                TreinoExercicioResponse exercicioResponse =
                        new TreinoExercicioResponse(
                                exercicio.getIdExercicio(),
                                exercicio.getNomeExercicio(),
                                exercicio.getDescricao(),
                                exercicioSalvo.getSeries(),
                                exercicioSalvo.getRepeticoes(),
                                exercicioSalvo.getDuracaoSegundos(),
                                exercicioSalvo.getOrdemExercicio(),
                                exercicioSalvo.getObservacaoCarga()
                        );

                exerciciosResposta.add(exercicioResponse);
            }

            // Monta o dia de treino.
            TreinoDiaResponse diaResponse = new TreinoDiaResponse(
                    treino.getIdTreino(),
                    treino.getNomeTreino(),
                    treino.getDiaSemana(),
                    exerciciosResposta
            );

            treinosResposta.add(diaResponse);
        }

        // 5. Define o nível de atenção.
        String nivelAtencao = possuiAtencao
                ? "ATENCAO_INDIVIDUALIZADA"
                : "SEM_ALERTA_IDENTIFICADO";

        // 6. Retorna os treinos existentes.
        return new TreinoGeradoResponse(
                idUsuario,
                nivelAtencao,
                new ArrayList<>(alertasSaude),
                new ArrayList<>(observacoesExercicios),
                treinosResposta
        );
    }

    // =========================================================
    // VERIFICAÇÃO DE INDICADORES DE ATENÇÃO
    // =========================================================

    private boolean possuiIndicadoresAtencao(
            QuestionarioSaude questionario,
            HistoricoFisico historico,
            LimitacaoFisica limitacoes) {

        boolean condicaoSaude =
                Boolean.TRUE.equals(questionario.getDiabetes())
                        || Boolean.TRUE.equals(questionario.getPressaoAlta())
                        || Boolean.TRUE.equals(questionario.getProblemasRespiratorios())
                        || Boolean.TRUE.equals(questionario.getOutraCondicao());

        boolean historicoFisico =
                Boolean.TRUE.equals(historico.getFratura())
                        || Boolean.TRUE.equals(historico.getEscoliose())
                        || Boolean.TRUE.equals(historico.getLesao())
                        || Boolean.TRUE.equals(historico.getDores());

        boolean limitacaoFisica =
                Boolean.TRUE.equals(limitacoes.getDeficiencia())
                        || Boolean.TRUE.equals(limitacoes.getMobilidade())
                        || Boolean.TRUE.equals(limitacoes.getRestricao())
                        || (limitacoes.getOutraLimitacao() != null
                        && !limitacoes.getOutraLimitacao().isBlank());

        return condicaoSaude || historicoFisico || limitacaoFisica;
    }

    // =========================================================
    // OBSERVAÇÕES SOBRE AS CARACTERÍSTICAS DOS EXERCÍCIOS
    // =========================================================

    private void adicionarAlertasCaracteristicas(
            Set<String> observacoesExercicios,
            Exercicio exercicio,
            CaracteristicasExercicios caracteristicas) {

        String nome = exercicio.getNomeExercicio();

        if (Boolean.TRUE.equals(caracteristicas.getPossuiImpacto())) {
            observacoesExercicios.add(
                    "O exercício " + nome + " possui característica de impacto."
            );
        }

        if (Boolean.TRUE.equals(caracteristicas.getPossuiSalto())) {
            observacoesExercicios.add(
                    "O exercício " + nome + " envolve salto."
            );
        }

        if (Boolean.TRUE.equals(caracteristicas.getExigeEquilibrio())) {
            observacoesExercicios.add(
                    "O exercício " + nome + " exige equilíbrio."
            );
        }
    }
}
