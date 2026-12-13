
package com.sloadfit.sloadfit.api.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class QuestionarioCompletoRequest {

    @NotNull(message = "O ID do usuário é obrigatório.")
    @Positive(message = "O ID do usuário deve ser positivo.")
    private Integer idUsuario;

    @NotNull(message = "A quantidade de dias de treino é obrigatória.")
    @Min(value = 1, message = "A quantidade mínima de dias é 1.")
    @Max(value = 7, message = "A quantidade máxima de dias é 7.")
    private Integer diasTreino;

    @NotNull(message = "O tipo de objetivo é obrigatório.")
    @Positive(message = "O ID do tipo de objetivo deve ser positivo.")
    private Integer idTipoObjetivo;

    // Questionário de saúde
    @NotNull(message = "Informe se possui diabetes.")
    private Boolean diabetes;

    @NotNull(message = "Informe se possui pressão alta.")
    private Boolean pressaoAlta;

    @NotNull(message = "Informe se possui problemas respiratórios.")
    private Boolean problemasRespiratorios;

    @NotNull(message = "Informe se possui outra condição de saúde.")
    private Boolean outraCondicao;

    @Size(max = 255, message = "A descrição da condição deve ter no máximo 255 caracteres.")
    private String descricaoOutraCondicao;

    // Histórico físico
    @NotNull(message = "Informe se possui histórico de fratura.")
    private Boolean fratura;

    @NotNull(message = "Informe se possui escoliose.")
    private Boolean escoliose;

    @NotNull(message = "Informe se possui histórico de lesão.")
    private Boolean lesao;

    @NotNull(message = "Informe se possui dores.")
    private Boolean dores;

    // Limitações físicas
    @NotNull(message = "Informe se possui deficiência.")
    private Boolean deficiencia;

    @NotNull(message = "Informe se possui dificuldade de mobilidade.")
    private Boolean mobilidade;

    @NotNull(message = "Informe se possui restrição física.")
    private Boolean restricao;

    @Size(max = 255, message = "A descrição da limitação deve ter no máximo 255 caracteres.")
    private String outraLimitacao;

    // Getters e Setters

    public Integer getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Integer idUsuario) {
        this.idUsuario = idUsuario;
    }

    public Integer getDiasTreino() {
        return diasTreino;
    }

    public void setDiasTreino(Integer diasTreino) {
        this.diasTreino = diasTreino;
    }

    public Integer getIdTipoObjetivo() {
        return idTipoObjetivo;
    }

    public void setIdTipoObjetivo(Integer idTipoObjetivo) {
        this.idTipoObjetivo = idTipoObjetivo;
    }

    public Boolean getDiabetes() {
        return diabetes;
    }

    public void setDiabetes(Boolean diabetes) {
        this.diabetes = diabetes;
    }

    public Boolean getPressaoAlta() {
        return pressaoAlta;
    }

    public void setPressaoAlta(Boolean pressaoAlta) {
        this.pressaoAlta = pressaoAlta;
    }

    public Boolean getProblemasRespiratorios() {
        return problemasRespiratorios;
    }

    public void setProblemasRespiratorios(Boolean problemasRespiratorios) {
        this.problemasRespiratorios = problemasRespiratorios;
    }

    public Boolean getOutraCondicao() {
        return outraCondicao;
    }

    public void setOutraCondicao(Boolean outraCondicao) {
        this.outraCondicao = outraCondicao;
    }

    public String getDescricaoOutraCondicao() {
        return descricaoOutraCondicao;
    }

    public void setDescricaoOutraCondicao(String descricaoOutraCondicao) {
        this.descricaoOutraCondicao = descricaoOutraCondicao;
    }

    public Boolean getFratura() {
        return fratura;
    }

    public void setFratura(Boolean fratura) {
        this.fratura = fratura;
    }

    public Boolean getEscoliose() {
        return escoliose;
    }

    public void setEscoliose(Boolean escoliose) {
        this.escoliose = escoliose;
    }

    public Boolean getLesao() {
        return lesao;
    }

    public void setLesao(Boolean lesao) {
        this.lesao = lesao;
    }

    public Boolean getDores() {
        return dores;
    }

    public void setDores(Boolean dores) {
        this.dores = dores;
    }

    public Boolean getDeficiencia() {
        return deficiencia;
    }

    public void setDeficiencia(Boolean deficiencia) {
        this.deficiencia = deficiencia;
    }

    public Boolean getMobilidade() {
        return mobilidade;
    }

    public void setMobilidade(Boolean mobilidade) {
        this.mobilidade = mobilidade;
    }

    public Boolean getRestricao() {
        return restricao;
    }

    public void setRestricao(Boolean restricao) {
        this.restricao = restricao;
    }

    public String getOutraLimitacao() {
        return outraLimitacao;
    }

    public void setOutraLimitacao(String outraLimitacao) {
        this.outraLimitacao = outraLimitacao;
    }
}
