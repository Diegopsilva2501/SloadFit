package com.example.sloadfit

data class ProgressoTreinoResponse(
    val idTreino: Int,
    val idExecucao: Int,
    val totalExercicios: Long,
    val exerciciosConcluidos: Long,
    val percentual: Int,
    val status: String
)
