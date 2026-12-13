
package api

data class TreinoGeradoResponse(
    val idUsuario: Int,
    val nivelAtencao: String,
    val alertasSaude: List<String>,
    val observacoesExercicios: List<String>,
    val treinos: List<TreinoDiaResponse>
)

data class TreinoDiaResponse(
    val idTreino: Int,
    val nomeTreino: String,
    val diaSemana: String,
    val exercicios: List<TreinoExercicioResponse>
)

data class TreinoExercicioResponse(
    val idExercicio: Int,
    val nomeExercicio: String,
    val descricao: String?,
    val series: Int,
    val repeticoes: Int?,
    val duracaoSegundos: Int?,
    val ordemExercicio: Int,
    val observacaoCarga: String?
)
