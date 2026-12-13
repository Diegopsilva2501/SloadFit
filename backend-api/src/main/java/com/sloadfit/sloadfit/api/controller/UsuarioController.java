
package com.sloadfit.sloadfit.api.controller;

import com.sloadfit.sloadfit.api.dto.UsuarioCadastroRequest;
import com.sloadfit.sloadfit.api.dto.UsuarioResponse;
import com.sloadfit.sloadfit.api.dto.UsuarioLoginRequest;
import com.sloadfit.sloadfit.api.dto.UsuarioLoginResponse;
import com.sloadfit.sloadfit.api.dto.MinhaContaResponse;
import com.sloadfit.sloadfit.api.dto.UsuarioAtualizacaoRequest;
import com.sloadfit.sloadfit.api.dto.UsuarioAlteracaoSenhaRequest;
import com.sloadfit.sloadfit.api.dto.RecuperacaoSenhaRequest;
import com.sloadfit.sloadfit.api.dto.RedefinicaoSenhaRequest;
import com.sloadfit.sloadfit.api.dto.ExcluirContaRequest;

import com.sloadfit.sloadfit.api.entity.Usuario;
import com.sloadfit.sloadfit.api.service.UsuarioService;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    // Cadastro de usuário
    @PostMapping("/cadastro")
    public ResponseEntity<UsuarioResponse> cadastrar(
            @Valid @RequestBody UsuarioCadastroRequest dados) {

        Usuario usuario = new Usuario();

        usuario.setNome(dados.getNome());
        usuario.setDataNascimento(dados.getDataNascimento());
        usuario.setEmail(dados.getEmail());
        usuario.setTelefone(dados.getTelefone());
        usuario.setSenha(dados.getSenha());

        Usuario usuarioSalvo = usuarioService.cadastrarUsuario(
                usuario,
                Boolean.TRUE.equals(dados.getAceitouTermos()),
                Boolean.TRUE.equals(dados.getLeuAvisoPrivacidade())
        );

        UsuarioResponse resposta = new UsuarioResponse(
                usuarioSalvo.getIdUsuario(),
                usuarioSalvo.getNome(),
                usuarioSalvo.getEmail()
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(resposta);
    }

    // Autenticação de usuário
    @PostMapping("/login")
    public ResponseEntity<?> login(
            @Valid @RequestBody UsuarioLoginRequest dados) {

        try {
            Usuario usuario = usuarioService.autenticarUsuario(
                    dados.getEmail(),
                    dados.getSenha()
            );

            UsuarioLoginResponse resposta = new UsuarioLoginResponse(
                    usuario.getIdUsuario(),
                    usuario.getNome(),
                    usuario.getEmail()
            );

            return ResponseEntity.ok(resposta);

        } catch (IllegalArgumentException e) {
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body("E-mail ou senha inválidos.");
        }
    }

    // Consultar dados cadastrais da Minha Conta
    @GetMapping("/{idUsuario:\\d+}")
    public ResponseEntity<?> consultarMinhaConta(
            @PathVariable Integer idUsuario) {

        try {
            MinhaContaResponse resposta =
                    usuarioService.consultarMinhaConta(idUsuario);

            return ResponseEntity.ok(resposta);

        } catch (IllegalArgumentException e) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Usuário não encontrado.");
        }
    }

    // Atualizar dados cadastrais da Minha Conta
    @PutMapping("/{idUsuario}")
    public ResponseEntity<?> atualizarDadosUsuario(
            @PathVariable Integer idUsuario,
            @Valid @RequestBody UsuarioAtualizacaoRequest dados) {

        try {
            MinhaContaResponse resposta =
                    usuarioService.atualizarDadosUsuario(idUsuario, dados);

            return ResponseEntity.ok(resposta);

        } catch (IllegalArgumentException e) {

            if ("Usuário não encontrado.".equals(e.getMessage())) {
                return ResponseEntity
                        .status(HttpStatus.NOT_FOUND)
                        .body(e.getMessage());
            }

            return ResponseEntity
                    .status(HttpStatus.CONFLICT)
                    .body(e.getMessage());
        }
    }

    // Alterar senha do usuário
    @PutMapping("/{idUsuario}/senha")
    public ResponseEntity<?> alterarSenha(
            @PathVariable Integer idUsuario,
            @Valid @RequestBody UsuarioAlteracaoSenhaRequest dados) {

        try {
            usuarioService.alterarSenha(idUsuario, dados);

            return ResponseEntity.ok(
                    "Senha alterada com sucesso."
            );

        } catch (IllegalArgumentException e) {

            if ("Usuário não encontrado.".equals(e.getMessage())) {
                return ResponseEntity
                        .status(HttpStatus.NOT_FOUND)
                        .body(e.getMessage());
            }

            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(e.getMessage());
        }
    }

    // Excluir conta permanentemente
    @DeleteMapping("/{idUsuario}")
    public ResponseEntity<?> excluirConta(
            @PathVariable Integer idUsuario,
            @Valid @RequestBody ExcluirContaRequest dados) {

        try {
            usuarioService.excluirConta(
                    idUsuario,
                    dados.getSenhaAtual()
            );

            return ResponseEntity.ok(
                    "Conta excluída com sucesso."
            );

        } catch (IllegalArgumentException e) {

            if ("Usuário não encontrado.".equals(e.getMessage())) {
                return ResponseEntity
                        .status(HttpStatus.NOT_FOUND)
                        .body(e.getMessage());
            }

            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(e.getMessage());
        }
    }

    // Solicitar recuperação de senha
    @PostMapping("/recuperar-senha")
    public ResponseEntity<?> solicitarRecuperacaoSenha(
            @Valid @RequestBody RecuperacaoSenhaRequest dados) {

        usuarioService.solicitarRecuperacaoSenha(dados.getEmail());

        return ResponseEntity.ok(
                "Se o e-mail estiver cadastrado, você receberá "
                        + "um código de recuperação."
        );
    }

    // Redefinir senha com o código recebido por e-mail
    @PostMapping("/redefinir-senha")
    public ResponseEntity<?> redefinirSenha(
            @Valid @RequestBody RedefinicaoSenhaRequest dados) {

        boolean sucesso = usuarioService.redefinirSenha(dados);

        if (!sucesso) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Código inválido, expirado ou não disponível. "
                            + "Verifique os dados ou solicite um novo código.");
        }

        return ResponseEntity.ok(
                "Senha redefinida com sucesso."
        );
    }
}
