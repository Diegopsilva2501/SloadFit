
package com.sloadfit.sloadfit.api.controller;

import com.sloadfit.sloadfit.api.dto.TreinoGeradoResponse;
import com.sloadfit.sloadfit.api.service.GeradorTreinoService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/treinos")
public class TreinoController {

    private final GeradorTreinoService geradorTreinoService;

    public TreinoController(
            GeradorTreinoService geradorTreinoService) {

        this.geradorTreinoService = geradorTreinoService;
    }

    // Gera e salva um novo treino.
    @PostMapping("/gerar/{idUsuario}")
    public ResponseEntity<TreinoGeradoResponse> gerarTreino(
            @PathVariable Integer idUsuario) {

        TreinoGeradoResponse resposta =
                geradorTreinoService.gerarTreino(idUsuario);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(resposta);
    }

    // Consulta os treinos que já estão salvos.
    @GetMapping("/usuario/{idUsuario}")
    public ResponseEntity<TreinoGeradoResponse> consultarTreinos(
            @PathVariable Integer idUsuario) {

        TreinoGeradoResponse resposta =
                geradorTreinoService.consultarTreinos(idUsuario);

        return ResponseEntity.ok(resposta);
    }
}
