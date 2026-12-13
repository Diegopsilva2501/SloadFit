
package com.example.sloadfit

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

import api.RetrofitClient
import api.RecuperacaoSenhaRequest

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class RecuperarSenhaActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_recuperar_senha)

        // Identificando os componentes
        val edtEmail = findViewById<EditText>(
            R.id.edtEmailRecuperacao
        )

        val btnEnviar = findViewById<Button>(
            R.id.btnEnviarRecuperacao
        )

        val btnVoltar = findViewById<Button>(
            R.id.btnVoltarLogin
        )

        // Botão voltar ao login
        btnVoltar.setOnClickListener {
            finish()
        }

        // Solicitar código de recuperação
        btnEnviar.setOnClickListener {

            val email = edtEmail.text.toString().trim()

            // Validar e-mail vazio
            if (email.isEmpty()) {
                edtEmail.error = "Informe seu e-mail"
                return@setOnClickListener
            }

            // Validar formato do e-mail
            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                edtEmail.error = "Digite um e-mail válido"
                return@setOnClickListener
            }

            btnEnviar.isEnabled = false

            CoroutineScope(Dispatchers.Main).launch {

                try {

                    val resposta = withContext(Dispatchers.IO) {
                        RetrofitClient.api.solicitarRecuperacaoSenha(
                            RecuperacaoSenhaRequest(
                                email = email
                            )
                        )
                    }

                    if (resposta.isSuccessful) {

                        Toast.makeText(
                            this@RecuperarSenhaActivity,
                            "Se o e-mail estiver cadastrado, você receberá um código de recuperação.",
                            Toast.LENGTH_LONG
                        ).show()

                        // Abrir tela de redefinição enviando o e-mail
                        val intent = Intent(
                            this@RecuperarSenhaActivity,
                            RedefinirSenhaActivity::class.java
                        )

                        intent.putExtra("emailRecuperacao", email)

                        startActivity(intent)

                    } else {

                        Toast.makeText(
                            this@RecuperarSenhaActivity,
                            "Não foi possível solicitar a recuperação. Código: ${resposta.code()}",
                            Toast.LENGTH_LONG
                        ).show()
                    }

                } catch (e: Exception) {

                    Toast.makeText(
                        this@RecuperarSenhaActivity,
                        "Não foi possível conectar ao servidor.",
                        Toast.LENGTH_LONG
                    ).show()

                } finally {

                    btnEnviar.isEnabled = true
                }
            }
        }
    }
}
