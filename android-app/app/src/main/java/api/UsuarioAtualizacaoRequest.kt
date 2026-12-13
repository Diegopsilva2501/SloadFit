
package api

data class UsuarioAtualizacaoRequest(
    val nome: String,
    val dataNascimento: String,
    val email: String,
    val telefone: String?
)
