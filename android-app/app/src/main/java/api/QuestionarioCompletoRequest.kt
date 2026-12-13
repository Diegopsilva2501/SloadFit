
package api

data class QuestionarioCompletoRequest(

    val idUsuario: Int,
    val diasTreino: Int,
    val idTipoObjetivo: Int,

    // Questionário de saúde
    val diabetes: Boolean,
    val pressaoAlta: Boolean,
    val problemasRespiratorios: Boolean,
    val outraCondicao: Boolean,
    val descricaoOutraCondicao: String?,

    // Histórico físico
    val fratura: Boolean,
    val escoliose: Boolean,
    val lesao: Boolean,
    val dores: Boolean,

    // Limitações físicas
    val deficiencia: Boolean,
    val mobilidade: Boolean,
    val restricao: Boolean,
    val outraLimitacao: String?
)
