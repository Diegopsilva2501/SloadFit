
package api

data class ExecucaoDetalhadaResponse(
    val execucao: ExecucaoTreinoResponse,
    val exercicios: List<ExecucaoExercicioResponse>
)
