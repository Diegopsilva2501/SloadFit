
package com.sloadfit.sloadfit.api.service;

import com.sloadfit.sloadfit.api.repository.UsuarioRepository;
import com.sloadfit.sloadfit.api.repository.AceiteDocumentoRepository;
import com.sloadfit.sloadfit.api.repository.TokenRecuperacaoSenhaRepository;

import com.sloadfit.sloadfit.api.entity.Usuario;
import com.sloadfit.sloadfit.api.entity.AceiteDocumento;
import com.sloadfit.sloadfit.api.entity.TokenRecuperacaoSenha;

import com.sloadfit.sloadfit.api.dto.MinhaContaResponse;
import com.sloadfit.sloadfit.api.dto.UsuarioAtualizacaoRequest;
import com.sloadfit.sloadfit.api.dto.UsuarioAlteracaoSenhaRequest;
import com.sloadfit.sloadfit.api.dto.RedefinicaoSenhaRequest;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final AceiteDocumentoRepository aceiteDocumentoRepository;
    private final TokenRecuperacaoSenhaRepository tokenRepository;
    private final EmailService emailService;
    private final JdbcTemplate jdbcTemplate;

    private final BCryptPasswordEncoder passwordEncoder =
            new BCryptPasswordEncoder();

    private static final String VERSAO_TERMOS = "1.0";
    private static final String VERSAO_PRIVACIDADE = "1.0";

    private static final SecureRandom RANDOM = new SecureRandom();

    private static final int TEMPO_EXPIRACAO_MINUTOS = 10;
    private static final int INTERVALO_SOLICITACAO_MINUTOS = 2;
    private static final int MAX_TENTATIVAS = 5;

    public UsuarioService(
            UsuarioRepository usuarioRepository,
            AceiteDocumentoRepository aceiteDocumentoRepository,
            TokenRecuperacaoSenhaRepository tokenRepository,
            EmailService emailService,
            JdbcTemplate jdbcTemplate) {

        this.usuarioRepository = usuarioRepository;
        this.aceiteDocumentoRepository = aceiteDocumentoRepository;
        this.tokenRepository = tokenRepository;
        this.emailService = emailService;
        this.jdbcTemplate = jdbcTemplate;
    }

    public boolean emailJaCadastrado(String email) {
        return usuarioRepository.existsByEmail(email);
    }

    public String criptografarSenha(String senha) {
        return passwordEncoder.encode(senha);
    }

    @Transactional
    public Usuario cadastrarUsuario(
            Usuario usuario,
            boolean aceitouTermos,
            boolean leuAvisoPrivacidade) {

        if (!aceitouTermos || !leuAvisoPrivacidade) {
            throw new IllegalArgumentException(
                    "É necessário aceitar os documentos obrigatórios."
            );
        }

        if (emailJaCadastrado(usuario.getEmail())) {
            throw new IllegalArgumentException(
                    "Este e-mail já está cadastrado."
            );
        }

        usuario.setSenha(criptografarSenha(usuario.getSenha()));
        usuario.setDataCadastro(LocalDateTime.now());

        Usuario usuarioSalvo = usuarioRepository.save(usuario);

        // Registrar aceite dos Termos de Serviço
        AceiteDocumento aceiteTermos = new AceiteDocumento();

        aceiteTermos.setUsuario(usuarioSalvo);
        aceiteTermos.setTipoDocumento("TERMOS_SERVICO");
        aceiteTermos.setVersaoDocumento(VERSAO_TERMOS);

        aceiteDocumentoRepository.save(aceiteTermos);

        // Registrar leitura do Aviso de Privacidade
        AceiteDocumento aceitePrivacidade = new AceiteDocumento();

        aceitePrivacidade.setUsuario(usuarioSalvo);
        aceitePrivacidade.setTipoDocumento("AVISO_PRIVACIDADE");
        aceitePrivacidade.setVersaoDocumento(VERSAO_PRIVACIDADE);

        aceiteDocumentoRepository.save(aceitePrivacidade);

        return usuarioSalvo;
    }

    // Autenticação do usuário
    public Usuario autenticarUsuario(String email, String senha) {

        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "E-mail ou senha inválidos."
                        )
                );

        if (!passwordEncoder.matches(senha, usuario.getSenha())) {
            throw new IllegalArgumentException(
                    "E-mail ou senha inválidos."
            );
        }

        return usuario;
    }

    // Consultar dados cadastrais da Minha Conta
    public MinhaContaResponse consultarMinhaConta(Integer idUsuario) {

        Usuario usuario = usuarioRepository.findById(idUsuario)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Usuário não encontrado."
                        )
                );

        return new MinhaContaResponse(
                usuario.getIdUsuario(),
                usuario.getNome(),
                usuario.getDataNascimento(),
                usuario.getEmail(),
                usuario.getTelefone()
        );
    }

    // Atualizar dados cadastrais da Minha Conta
    @Transactional
    public MinhaContaResponse atualizarDadosUsuario(
            Integer idUsuario,
            UsuarioAtualizacaoRequest dados) {

        Usuario usuario = usuarioRepository.findById(idUsuario)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Usuário não encontrado."
                        )
                );

        // Verificar se o e-mail pertence a outro usuário
        usuarioRepository.findByEmail(dados.getEmail())
                .ifPresent(usuarioEncontrado -> {

                    if (!usuarioEncontrado.getIdUsuario()
                            .equals(idUsuario)) {

                        throw new IllegalArgumentException(
                                "Este e-mail já está cadastrado."
                        );
                    }
                });

        usuario.setNome(dados.getNome());
        usuario.setDataNascimento(dados.getDataNascimento());
        usuario.setEmail(dados.getEmail());
        usuario.setTelefone(dados.getTelefone());

        Usuario usuarioAtualizado = usuarioRepository.save(usuario);

        return new MinhaContaResponse(
                usuarioAtualizado.getIdUsuario(),
                usuarioAtualizado.getNome(),
                usuarioAtualizado.getDataNascimento(),
                usuarioAtualizado.getEmail(),
                usuarioAtualizado.getTelefone()
        );
    }

    // Alterar senha do usuário
    @Transactional
    public void alterarSenha(
            Integer idUsuario,
            UsuarioAlteracaoSenhaRequest dados) {

        Usuario usuario = usuarioRepository.findById(idUsuario)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Usuário não encontrado."
                        )
                );

        if (!passwordEncoder.matches(
                dados.getSenhaAtual(),
                usuario.getSenha())) {

            throw new IllegalArgumentException(
                    "A senha atual está incorreta."
            );
        }

        if (passwordEncoder.matches(
                dados.getNovaSenha(),
                usuario.getSenha())) {

            throw new IllegalArgumentException(
                    "A nova senha deve ser diferente da senha atual."
            );
        }

        usuario.setSenha(
                passwordEncoder.encode(dados.getNovaSenha())
        );

        usuarioRepository.save(usuario);
    }

    // Excluir conta permanentemente
    @Transactional
    public void excluirConta(Integer idUsuario, String senhaAtual) {

        Usuario usuario = usuarioRepository.findById(idUsuario)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Usuário não encontrado."
                        )
                );

        // Confirmar a senha atual antes de excluir
        if (!passwordEncoder.matches(
                senhaAtual,
                usuario.getSenha())) {

            throw new IllegalArgumentException(
                    "A senha atual está incorreta."
            );
        }

        // 1. Excluir exercícios concluídos das execuções
        jdbcTemplate.update("""
                DELETE FROM execucao_treino_exercicios
                WHERE id_execucao IN (
                    SELECT id_execucao
                    FROM execucoes_treino
                    WHERE id_treino IN (
                        SELECT id_treino
                        FROM treinos
                        WHERE id_usuario = ?
                    )
                )
                OR id_treino_exercicio IN (
                    SELECT id_treino_exercicio
                    FROM treino_exercicios
                    WHERE id_treino IN (
                        SELECT id_treino
                        FROM treinos
                        WHERE id_usuario = ?
                    )
                )
                """, idUsuario, idUsuario);

        // 2. Excluir execuções dos treinos
        jdbcTemplate.update("""
                DELETE FROM execucoes_treino
                WHERE id_treino IN (
                    SELECT id_treino
                    FROM treinos
                    WHERE id_usuario = ?
                )
                """, idUsuario);

        // 3. Excluir exercícios associados aos treinos
        jdbcTemplate.update("""
                DELETE FROM treino_exercicios
                WHERE id_treino IN (
                    SELECT id_treino
                    FROM treinos
                    WHERE id_usuario = ?
                )
                """, idUsuario);

        // 4. Excluir os treinos do usuário
        jdbcTemplate.update(
                "DELETE FROM treinos WHERE id_usuario = ?",
                idUsuario
        );

        // 5. Excluir dados pessoais e questionários
        jdbcTemplate.update(
                "DELETE FROM aceites_documentos WHERE id_usuario = ?",
                idUsuario
        );

        jdbcTemplate.update(
                "DELETE FROM dias_treino WHERE id_usuario = ?",
                idUsuario
        );

        jdbcTemplate.update(
                "DELETE FROM historico_fisico WHERE id_usuario = ?",
                idUsuario
        );

        jdbcTemplate.update(
                "DELETE FROM limitacoes_fisicas WHERE id_usuario = ?",
                idUsuario
        );

        jdbcTemplate.update(
                "DELETE FROM objetivos WHERE id_usuario = ?",
                idUsuario
        );

        jdbcTemplate.update(
                "DELETE FROM questionario_saude WHERE id_usuario = ?",
                idUsuario
        );

        // 6. Excluir o usuário por último.
        // Os tokens de recuperação são removidos pelo CASCADE.
        usuarioRepository.delete(usuario);
    }

    // Solicitar recuperação de senha
    @Transactional
    public void solicitarRecuperacaoSenha(String email) {

        // Não revelar se o e-mail está cadastrado
        usuarioRepository.findByEmail(email).ifPresent(usuario -> {

            LocalDateTime agora = LocalDateTime.now();

            // Consultar a solicitação mais recente
            tokenRepository
                    .findTopByUsuarioOrderByDataCriacaoDesc(usuario)
                    .ifPresent(ultimaSolicitacao -> {

                        LocalDateTime limite =
                                agora.minusMinutes(
                                        INTERVALO_SOLICITACAO_MINUTOS
                                );

                        if (ultimaSolicitacao.getDataCriacao()
                                .isAfter(limite)) {
                            return;
                        }
                    });

            // Verificar novamente se existe solicitação recente
            TokenRecuperacaoSenha ultimaSolicitacao =
                    tokenRepository
                            .findTopByUsuarioOrderByDataCriacaoDesc(usuario)
                            .orElse(null);

            if (ultimaSolicitacao != null) {

                LocalDateTime limite =
                        agora.minusMinutes(
                                INTERVALO_SOLICITACAO_MINUTOS
                        );

                if (ultimaSolicitacao.getDataCriacao()
                        .isAfter(limite)) {
                    return;
                }
            }

            // Invalidar códigos anteriores ainda não utilizados
            List<TokenRecuperacaoSenha> tokensAtivos =
                    tokenRepository.findAllByUsuarioAndUtilizadoFalse(usuario);

            for (TokenRecuperacaoSenha token : tokensAtivos) {
                token.setUtilizado(true);
            }

            tokenRepository.saveAll(tokensAtivos);

            // Gerar código aleatório de 8 dígitos
            String codigo = String.format(
                    "%08d",
                    RANDOM.nextInt(100_000_000)
            );

            // Criar token de recuperação
            TokenRecuperacaoSenha novoToken =
                    new TokenRecuperacaoSenha();

            novoToken.setUsuario(usuario);
            novoToken.setCodigoHash(
                    passwordEncoder.encode(codigo)
            );
            novoToken.setDataCriacao(agora);
            novoToken.setDataExpiracao(
                    agora.plusMinutes(TEMPO_EXPIRACAO_MINUTOS)
            );
            novoToken.setUtilizado(false);
            novoToken.setTentativas(0);

            tokenRepository.save(novoToken);

            // Enviar código por e-mail
            emailService.enviarEmail(
                    usuario.getEmail(),
                    "Recuperação de senha - SLOADFIT",
                    "Olá, " + usuario.getNome() + "!\n\n"
                            + "Recebemos uma solicitação para redefinir "
                            + "sua senha no SLOADFIT.\n\n"
                            + "Seu código de recuperação é: "
                            + codigo + "\n\n"
                            + "O código é válido por 10 minutos e "
                            + "pode ser utilizado uma única vez.\n\n"
                            + "Se você não solicitou essa alteração, "
                            + "ignore este e-mail.\n\n"
                            + "Equipe SLOADFIT."
            );
        });
    }

    // Redefinir senha utilizando o código recebido
    @Transactional
    public boolean redefinirSenha(RedefinicaoSenhaRequest dados) {

        Usuario usuario = usuarioRepository
                .findByEmail(dados.getEmail())
                .orElse(null);

        if (usuario == null) {
            return false;
        }

        List<TokenRecuperacaoSenha> tokensAtivos =
                tokenRepository.findAllByUsuarioAndUtilizadoFalse(usuario);

        if (tokensAtivos.isEmpty()) {
            return false;
        }

        // Localizar o código mais recente
        TokenRecuperacaoSenha token = tokensAtivos.stream()
                .max(Comparator.comparing(
                        TokenRecuperacaoSenha::getDataCriacao
                ))
                .orElse(null);

        if (token == null) {
            return false;
        }

        // Verificar limite de tentativas
        if (token.getTentativas() >= MAX_TENTATIVAS) {
            token.setUtilizado(true);
            tokenRepository.save(token);
            return false;
        }

        // Verificar expiração
        if (LocalDateTime.now().isAfter(token.getDataExpiracao())) {
            token.setUtilizado(true);
            tokenRepository.save(token);
            return false;
        }

        // Conferir o código recebido
        if (!passwordEncoder.matches(
                dados.getCodigo(),
                token.getCodigoHash())) {

            token.setTentativas(token.getTentativas() + 1);

            if (token.getTentativas() >= MAX_TENTATIVAS) {
                token.setUtilizado(true);
            }

            tokenRepository.save(token);
            return false;
        }

        // Atualizar a senha com BCrypt
        usuario.setSenha(
                passwordEncoder.encode(dados.getNovaSenha())
        );

        usuarioRepository.save(usuario);

        // Invalidar todos os códigos ativos após a redefinição
        for (TokenRecuperacaoSenha tokenAtivo : tokensAtivos) {
            tokenAtivo.setUtilizado(true);
        }

        tokenRepository.saveAll(tokensAtivos);

        return true;
    }
}
