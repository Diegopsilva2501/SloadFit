
package api

data class ExecucaoExercicioResponse(
    val idExecucaoExercicio: Int,
    val idTreinoExercicio: Int,
    val idExercicio: Int,
    val nomeExercicio: String,
    val descricao: String?,
    val series: Int,
    val repeticoes: Int?,
    val duracaoSegundos: Int?,
    val ordemExercicio: Int,
    val observacaoCarga: String?,
    val concluido: Boolean,
    val dataConclusao: String?
)
