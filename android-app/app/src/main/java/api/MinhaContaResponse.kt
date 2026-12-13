
package api

data class MinhaContaResponse(
    val idUsuario: Int,
    val nome: String,
    val dataNascimento: String,
    val email: String,
    val telefone: String
)
