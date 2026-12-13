
package com.sloadfit.sloadfit.api.controller;

import com.sloadfit.sloadfit.api.dto.*;
import com.sloadfit.sloadfit.api.service.ExecucaoTreinoService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/execucoes")
public class ExecucaoTreinoController {

    private final ExecucaoTreinoService execucaoTreinoService;

    public ExecucaoTreinoController(
            ExecucaoTreinoService execucaoTreinoService) {

        this.execucaoTreinoService = execucaoTreinoService;
    }

    @PostMapping("/usuario/{idUsuario}/treino/{idTreino}")
    public ResponseEntity<ExecucaoDetalhadaResponse> iniciarTreino(
            @PathVariable Integer idUsuario,
            @PathVariable Integer idTreino) {

        ExecucaoDetalhadaResponse resposta =
                execucaoTreinoService.iniciarTreino(
                        idUsuario,
                        idTreino
                );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(resposta);
    }

    @GetMapping("/usuario/{idUsuario}/progresso")
    public ResponseEntity<List<ProgressoTreinoResponse>> consultarProgressoUsuario(
            @PathVariable Integer idUsuario) {

        List<ProgressoTreinoResponse> resposta =
                execucaoTreinoService.consultarProgressoUsuario(
                        idUsuario
                );

        return ResponseEntity.ok(resposta);
    }

    // CONSULTAR HISTÓRICO DE EXECUÇÕES DO USUÁRIO
    @GetMapping("/usuario/{idUsuario}/historico")
    public ResponseEntity<List<HistoricoTreinoResponse>> consultarHistoricoUsuario(
            @PathVariable Integer idUsuario) {

        List<HistoricoTreinoResponse> resposta =
                execucaoTreinoService.consultarHistoricoUsuario(
                        idUsuario
                );

        return ResponseEntity.ok(resposta);
    }

    @PutMapping("/{idExecucao}/exercicios/{idTreinoExercicio}/concluir")
    public ResponseEntity<ExecucaoExercicioResponse> concluirExercicio(
            @PathVariable Integer idExecucao,
            @PathVariable Integer idTreinoExercicio) {

        ExecucaoExercicioResponse resposta =
                execucaoTreinoService.concluirExercicio(
                        idExecucao,
                        idTreinoExercicio
                );

        return ResponseEntity.ok(resposta);
    }

    @PutMapping("/{idExecucao}/exercicios/{idTreinoExercicio}/desmarcar")
    public ResponseEntity<ExecucaoExercicioResponse> desmarcarExercicio(
            @PathVariable Integer idExecucao,
            @PathVariable Integer idTreinoExercicio) {

        ExecucaoExercicioResponse resposta =
                execucaoTreinoService.desmarcarExercicio(
                        idExecucao,
                        idTreinoExercicio
                );

        return ResponseEntity.ok(resposta);
    }

    @PutMapping("/{idExecucao}/finalizar")
    public ResponseEntity<ExecucaoTreinoResponse> finalizarTreino(
            @PathVariable Integer idExecucao) {

        ExecucaoTreinoResponse resposta =
                execucaoTreinoService.finalizarTreino(idExecucao);

        return ResponseEntity.ok(resposta);
    }

    @GetMapping("/{idExecucao}")
    public ResponseEntity<ExecucaoDetalhadaResponse> consultarExecucao(
            @PathVariable Integer idExecucao) {

        ExecucaoDetalhadaResponse resposta =
                execucaoTreinoService.consultarExecucao(idExecucao);

        return ResponseEntity.ok(resposta);
    }
}
