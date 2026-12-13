package api

data class UsuarioAlteracaoSenhaRequest(
    val senhaAtual: String,
    val novaSenha: String
)