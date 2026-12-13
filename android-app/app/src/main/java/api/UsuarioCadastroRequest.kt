
package api

data class UsuarioCadastroRequest(
    val nome: String,
    val dataNascimento: String,
    val email: String,
    val telefone: String,
    val senha: String,
    val aceitouTermos: Boolean,
    val leuAvisoPrivacidade: Boolean
)
