
package com.sloadfit.sloadfit.api.service;

import com.sloadfit.sloadfit.api.dto.QuestionarioCompletoRequest;
import com.sloadfit.sloadfit.api.entity.DiasTreino;
import com.sloadfit.sloadfit.api.entity.HistoricoFisico;
import com.sloadfit.sloadfit.api.entity.LimitacaoFisica;
import com.sloadfit.sloadfit.api.entity.Objetivo;
import com.sloadfit.sloadfit.api.entity.QuestionarioSaude;
import com.sloadfit.sloadfit.api.entity.TipoObjetivo;
import com.sloadfit.sloadfit.api.entity.Usuario;
import com.sloadfit.sloadfit.api.repository.DiasTreinoRepository;
import com.sloadfit.sloadfit.api.repository.HistoricoFisicoRepository;
import com.sloadfit.sloadfit.api.repository.LimitacaoFisicaRepository;
import com.sloadfit.sloadfit.api.repository.ObjetivoRepository;
import com.sloadfit.sloadfit.api.repository.QuestionarioSaudeRepository;
import com.sloadfit.sloadfit.api.repository.TipoObjetivoRepository;
import com.sloadfit.sloadfit.api.repository.UsuarioRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class QuestionarioCompletoService {

    private final UsuarioRepository usuarioRepository;
    private final QuestionarioSaudeRepository questionarioSaudeRepository;
    private final HistoricoFisicoRepository historicoFisicoRepository;
    private final LimitacaoFisicaRepository limitacaoFisicaRepository;
    private final DiasTreinoRepository diasTreinoRepository;
    private final ObjetivoRepository objetivoRepository;
    private final TipoObjetivoRepository tipoObjetivoRepository;

    public QuestionarioCompletoService(
            UsuarioRepository usuarioRepository,
            QuestionarioSaudeRepository questionarioSaudeRepository,
            HistoricoFisicoRepository historicoFisicoRepository,
            LimitacaoFisicaRepository limitacaoFisicaRepository,
            DiasTreinoRepository diasTreinoRepository,
            ObjetivoRepository objetivoRepository,
            TipoObjetivoRepository tipoObjetivoRepository) {

        this.usuarioRepository = usuarioRepository;
        this.questionarioSaudeRepository = questionarioSaudeRepository;
        this.historicoFisicoRepository = historicoFisicoRepository;
        this.limitacaoFisicaRepository = limitacaoFisicaRepository;
        this.diasTreinoRepository = diasTreinoRepository;
        this.objetivoRepository = objetivoRepository;
        this.tipoObjetivoRepository = tipoObjetivoRepository;
    }

    @Transactional
    public void salvarQuestionarioCompleto(QuestionarioCompletoRequest request) {

        // Busca o usuário
        Usuario usuario = usuarioRepository.findById(request.getIdUsuario())
                .orElseThrow(() ->
                        new IllegalArgumentException("Usuário não encontrado."));

        // Busca o tipo de objetivo selecionado
        TipoObjetivo tipoObjetivo = tipoObjetivoRepository
                .findById(request.getIdTipoObjetivo())
                .orElseThrow(() ->
                        new IllegalArgumentException("Tipo de objetivo não encontrado."));

        // QUESTIONÁRIO DE SAÚDE
        QuestionarioSaude questionario = questionarioSaudeRepository
                .findByUsuario_IdUsuario(usuario.getIdUsuario())
                .orElseGet(QuestionarioSaude::new);

        questionario.setUsuario(usuario);
        questionario.setDiabetes(request.getDiabetes());
        questionario.setPressaoAlta(request.getPressaoAlta());
        questionario.setProblemasRespiratorios(request.getProblemasRespiratorios());
        questionario.setOutraCondicao(request.getOutraCondicao());
        questionario.setDescricaoOutraCondicao(request.getDescricaoOutraCondicao());

        questionarioSaudeRepository.save(questionario);

        // HISTÓRICO FÍSICO
        HistoricoFisico historico = historicoFisicoRepository
                .findByUsuario_IdUsuario(usuario.getIdUsuario())
                .orElseGet(HistoricoFisico::new);

        historico.setUsuario(usuario);
        historico.setFratura(request.getFratura());
        historico.setEscoliose(request.getEscoliose());
        historico.setLesao(request.getLesao());
        historico.setDores(request.getDores());

        historicoFisicoRepository.save(historico);

        // LIMITAÇÕES FÍSICAS
        LimitacaoFisica limitacao = limitacaoFisicaRepository
                .findByUsuario_IdUsuario(usuario.getIdUsuario())
                .orElseGet(LimitacaoFisica::new);

        limitacao.setUsuario(usuario);
        limitacao.setDeficiencia(request.getDeficiencia());
        limitacao.setMobilidade(request.getMobilidade());
        limitacao.setRestricao(request.getRestricao());
        limitacao.setOutraLimitacao(request.getOutraLimitacao());

        limitacaoFisicaRepository.save(limitacao);

        // DIAS DE TREINO
        DiasTreino dias = diasTreinoRepository
                .findByUsuario_IdUsuario(usuario.getIdUsuario())
                .orElseGet(DiasTreino::new);

        dias.setUsuario(usuario);
        dias.setQuantidadeDias(request.getDiasTreino());

        diasTreinoRepository.save(dias);

        // OBJETIVO
        Objetivo objetivo = objetivoRepository
                .findByUsuario_IdUsuario(usuario.getIdUsuario())
                .orElseGet(Objetivo::new);

        objetivo.setUsuario(usuario);
        objetivo.setTipoObjetivo(tipoObjetivo);
        objetivo.setObjetivo(tipoObjetivo.getNomeObjetivo());

        objetivoRepository.save(objetivo);
    }
}
