
package com.sloadfit.sloadfit.api.controller;

import com.sloadfit.sloadfit.api.dto.QuestionarioCompletoRequest;
import com.sloadfit.sloadfit.api.service.QuestionarioCompletoService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/questionario")
public class QuestionarioCompletoController {

    private final QuestionarioCompletoService questionarioCompletoService;

    public QuestionarioCompletoController(
            QuestionarioCompletoService questionarioCompletoService) {

        this.questionarioCompletoService = questionarioCompletoService;
    }

    @PostMapping("/completo")
    public ResponseEntity<String> salvarQuestionarioCompleto(
            @Valid @RequestBody QuestionarioCompletoRequest request) {

        questionarioCompletoService.salvarQuestionarioCompleto(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("Questionário completo salvo com sucesso!");
    }
}
