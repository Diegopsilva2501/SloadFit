package api

data class RecuperacaoSenhaRequest(
    val email: String
)

data class RedefinicaoSenhaRequest(
    val email: String,
    val codigo: String,
    val novaSenha: String
)