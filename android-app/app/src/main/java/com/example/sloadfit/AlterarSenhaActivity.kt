
package com.example.sloadfit

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import api.RetrofitClient
import api.UsuarioAlteracaoSenhaRequest
import kotlinx.coroutines.launch

class AlterarSenhaActivity : AppCompatActivity() {

    private var idUsuario: Int = -1

    private lateinit var edtSenhaAtual: EditText
    private lateinit var edtNovaSenha: EditText
    private lateinit var edtConfirmarSenha: EditText

    private lateinit var btnSalvarNovaSenha: Button
    private lateinit var btnVoltarAlterarSenha: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_alterar_senha)

        idUsuario = intent.getIntExtra("idUsuario", -1)

        if (idUsuario == -1) {
            Toast.makeText(
                this,
                "Não foi possível identificar o usuário.",
                Toast.LENGTH_LONG
            ).show()

            finish()
            return
        }

        edtSenhaAtual = findViewById(R.id.edtSenhaAtual)
        edtNovaSenha = findViewById(R.id.edtNovaSenha)
        edtConfirmarSenha = findViewById(R.id.edtConfirmarSenha)

        btnSalvarNovaSenha = findViewById(R.id.btnSalvarNovaSenha)
        btnVoltarAlterarSenha = findViewById(R.id.btnVoltarAlterarSenha)

        btnSalvarNovaSenha.setOnClickListener {
            alterarSenha()
        }

        btnVoltarAlterarSenha.setOnClickListener {
            finish()
        }
    }

    private fun alterarSenha() {

        val senhaAtual = edtSenhaAtual.text.toString()
        val novaSenha = edtNovaSenha.text.toString()
        val confirmarSenha = edtConfirmarSenha.text.toString()

        // Validar campos vazios
        if (senhaAtual.isBlank() ||
            novaSenha.isBlank() ||
            confirmarSenha.isBlank()
        ) {
            Toast.makeText(
                this,
                "Preencha todos os campos.",
                Toast.LENGTH_SHORT
            ).show()

            return
        }

        // Validar tamanho
        if (novaSenha.length < 8 || novaSenha.length > 100) {
            Toast.makeText(
                this,
                "A nova senha deve ter entre 8 e 100 caracteres.",
                Toast.LENGTH_LONG
            ).show()

            return
        }

        // Exigir letra maiúscula
        if (!novaSenha.any { it in 'A'..'Z' }) {
            Toast.makeText(
                this,
                "A senha deve conter pelo menos uma letra maiúscula.",
                Toast.LENGTH_LONG
            ).show()

            return
        }

        // Exigir letra minúscula
        if (!novaSenha.any { it in 'a'..'z' }) {
            Toast.makeText(
                this,
                "A senha deve conter pelo menos uma letra minúscula.",
                Toast.LENGTH_LONG
            ).show()

            return
        }

        // Exigir caractere especial
        if (!novaSenha.any {
                !it.isLetterOrDigit() && !it.isWhitespace()
            }) {
            Toast.makeText(
                this,
                "A senha deve conter pelo menos um caractere especial.",
                Toast.LENGTH_LONG
            ).show()

            return
        }

        // Confirmar se as senhas são iguais
        if (novaSenha != confirmarSenha) {
            Toast.makeText(
                this,
                "A confirmação da nova senha não corresponde.",
                Toast.LENGTH_LONG
            ).show()

            return
        }

        // Impedir nova senha igual à atual
        if (novaSenha == senhaAtual) {
            Toast.makeText(
                this,
                "A nova senha deve ser diferente da atual.",
                Toast.LENGTH_LONG
            ).show()

            return
        }

        btnSalvarNovaSenha.isEnabled = false

        lifecycleScope.launch {

            try {

                val dados = UsuarioAlteracaoSenhaRequest(
                    senhaAtual = senhaAtual,
                    novaSenha = novaSenha
                )

                val resposta = RetrofitClient.api.alterarSenha(
                    idUsuario,
                    dados
                )

                if (resposta.isSuccessful) {

                    Toast.makeText(
                        this@AlterarSenhaActivity,
                        "Senha alterada com sucesso!",
                        Toast.LENGTH_LONG
                    ).show()

                    finish()

                } else {

                    val mensagemErro = resposta.errorBody()
                        ?.string()
                        ?: "Não foi possível alterar a senha."

                    Toast.makeText(
                        this@AlterarSenhaActivity,
                        mensagemErro,
                        Toast.LENGTH_LONG
                    ).show()
                }

            } catch (e: Exception) {

                Toast.makeText(
                    this@AlterarSenhaActivity,
                    "Falha na conexão com o servidor.",
                    Toast.LENGTH_LONG
                ).show()

                e.printStackTrace()

            } finally {

                btnSalvarNovaSenha.isEnabled = true
            }
        }
    }
}
