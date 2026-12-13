
package api

data class ExecucaoTreinoResponse(
    val idExecucao: Int,
    val idTreino: Int,
    val nomeTreino: String,
    val dataInicio: String,
    val dataConclusao: String?,
    val status: String
)
