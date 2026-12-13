
package com.example.sloadfit

import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

import api.RetrofitClient
import api.RedefinicaoSenhaRequest

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class RedefinirSenhaActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_redefinir_senha)

        // Identificando os componentes
        val edtEmail = findViewById<EditText>(
            R.id.edtEmailRedefinicao
        )

        val edtCodigo = findViewById<EditText>(
            R.id.edtCodigoRecuperacao
        )

        val edtNovaSenha = findViewById<EditText>(
            R.id.edtNovaSenhaRecuperacao
        )

        val btnRedefinir = findViewById<Button>(
            R.id.btnRedefinirSenha
        )

        val btnVoltar = findViewById<Button>(
            R.id.btnVoltarRecuperacao
        )

        // Receber e preencher o e-mail da tela anterior
        val emailRecebido = intent.getStringExtra("emailRecuperacao")

        if (!emailRecebido.isNullOrBlank()) {
            edtEmail.setText(emailRecebido)
        }

        // Voltar para a tela anterior
        btnVoltar.setOnClickListener {
            finish()
        }

        // Redefinir senha
        btnRedefinir.setOnClickListener {

            val email = edtEmail.text.toString().trim()
            val codigo = edtCodigo.text.toString().trim()
            val novaSenha = edtNovaSenha.text.toString()

            // Validar e-mail
            if (email.isEmpty()) {
                edtEmail.error = "Informe seu e-mail"
                return@setOnClickListener
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                edtEmail.error = "Digite um e-mail válido"
                return@setOnClickListener
            }

            // Validar código
            if (!codigo.matches(Regex("^\\d{8}$"))) {
                edtCodigo.error = "Informe o código de 8 dígitos"
                return@setOnClickListener
            }

            // Validar tamanho da senha
            if (novaSenha.length < 8 || novaSenha.length > 100) {
                edtNovaSenha.error =
                    "A senha deve ter entre 8 e 100 caracteres"
                return@setOnClickListener
            }

            // Validar complexidade da senha
            val senhaValida = novaSenha.matches(
                Regex("^(?=.*[a-z])(?=.*[A-Z])(?=.*[^A-Za-z0-9]).{8,100}$")
            )

            if (!senhaValida) {
                edtNovaSenha.error =
                    "Use letras maiúsculas, minúsculas e caractere especial"
                return@setOnClickListener
            }

            btnRedefinir.isEnabled = false

            CoroutineScope(Dispatchers.Main).launch {

                try {

                    val resposta = withContext(Dispatchers.IO) {

                        RetrofitClient.api.redefinirSenha(
                            RedefinicaoSenhaRequest(
                                email = email,
                                codigo = codigo,
                                novaSenha = novaSenha
                            )
                        )
                    }

                    if (resposta.isSuccessful) {

                        Toast.makeText(
                            this@RedefinirSenhaActivity,
                            "Senha redefinida com sucesso!",
                            Toast.LENGTH_LONG
                        ).show()

                        finish()

                    } else {

                        Toast.makeText(
                            this@RedefinirSenhaActivity,
                            "Não foi possível redefinir a senha. Código: ${resposta.code()}",
                            Toast.LENGTH_LONG
                        ).show()
                    }

                } catch (e: Exception) {

                    Toast.makeText(
                        this@RedefinirSenhaActivity,
                        "Não foi possível conectar ao servidor.",
                        Toast.LENGTH_LONG
                    ).show()

                } finally {

                    btnRedefinir.isEnabled = true
                }
            }
        }
    }
}
