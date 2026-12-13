package com.example.sloadfit

data class HistoricoTreinoResponse(
    val idExecucao: Int,
    val idTreino: Int,
    val nomeTreino: String,
    val dataInicio: String,
    val dataConclusao: String?,
    val status: String,
    val totalExercicios: Long,
    val exerciciosConcluidos: Long,
    val percentual: Int
)
