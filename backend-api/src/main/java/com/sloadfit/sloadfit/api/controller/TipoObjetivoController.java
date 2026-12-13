
package com.sloadfit.sloadfit.api.controller;

import com.sloadfit.sloadfit.api.entity.TipoObjetivo;
import com.sloadfit.sloadfit.api.repository.TipoObjetivoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tipos-objetivo")
public class TipoObjetivoController {

    private final TipoObjetivoRepository tipoObjetivoRepository;

    public TipoObjetivoController(TipoObjetivoRepository tipoObjetivoRepository) {
        this.tipoObjetivoRepository = tipoObjetivoRepository;
    }

    @GetMapping
    public List<TipoObjetivo> listarTiposObjetivo() {
        return tipoObjetivoRepository.findAll();
    }
}
