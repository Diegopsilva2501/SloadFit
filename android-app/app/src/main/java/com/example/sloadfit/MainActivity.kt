
package com.example.sloadfit

import android.content.Intent
import android.os.Bundle
import android.graphics.Paint
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

import androidx.appcompat.app.AppCompatActivity

import api.RetrofitClient
import api.UsuarioLoginRequest

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        // Identificando os componentes
        val txtCadastro = findViewById<TextView>(R.id.txtCadastro)
        val txtEsqueciSenha = findViewById<TextView>(R.id.txtEsqueciSenha)

        val btnEntrar = findViewById<Button>(R.id.btnEntrar)

        val edtEmail = findViewById<EditText>(R.id.edtEmail)
        val edtSenha = findViewById<EditText>(R.id.edtSenha)

        // Sublinhando os textos
        txtCadastro.paintFlags =
            txtCadastro.paintFlags or Paint.UNDERLINE_TEXT_FLAG

        txtEsqueciSenha.paintFlags =
            txtEsqueciSenha.paintFlags or Paint.UNDERLINE_TEXT_FLAG

        // Botão entrar: autenticação pela API
        btnEntrar.setOnClickListener {

            val email = edtEmail.text.toString().trim()
            val senha = edtSenha.text.toString()

            // Verificando campos vazios
            if (email.isEmpty() || senha.isEmpty()) {
                Toast.makeText(
                    this,
                    "Preencha o e-mail e a senha.",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            btnEntrar.isEnabled = false

            // Executando a chamada da API
            CoroutineScope(Dispatchers.Main).launch {

                try {

                    val resposta = withContext(Dispatchers.IO) {
                        RetrofitClient.api.loginUsuario(
                            UsuarioLoginRequest(
                                email = email,
                                senha = senha
                            )
                        )
                    }

                    if (resposta.isSuccessful) {

                        val usuario = resposta.body()

                        if (usuario != null) {

                            Toast.makeText(
                                this@MainActivity,
                                "Login realizado com sucesso!",
                                Toast.LENGTH_SHORT
                            ).show()

                            // Enviando os dados para a próxima tela
                            val intent = Intent(
                                this@MainActivity,
                                BoasVindasActivity::class.java
                            )

                            intent.putExtra(
                                "idUsuario",
                                usuario.idUsuario
                            )

                            intent.putExtra(
                                "nomeUsuario",
                                usuario.nome
                            )

                            intent.putExtra(
                                "emailUsuario",
                                usuario.email
                            )

                            startActivity(intent)

                        } else {

                            Toast.makeText(
                                this@MainActivity,
                                "Não foi possível obter os dados do usuário.",
                                Toast.LENGTH_SHORT
                            ).show()
                        }

                    } else if (resposta.code() == 401) {

                        Toast.makeText(
                            this@MainActivity,
                            "E-mail ou senha inválidos.",
                            Toast.LENGTH_SHORT
                        ).show()

                    } else {

                        Toast.makeText(
                            this@MainActivity,
                            "Erro ao realizar login. Código: ${resposta.code()}",
                            Toast.LENGTH_LONG
                        ).show()
                    }

                } catch (e: Exception) {

                    Toast.makeText(
                        this@MainActivity,
                        "Não foi possível conectar ao servidor.",
                        Toast.LENGTH_LONG
                    ).show()

                } finally {

                    btnEntrar.isEnabled = true
                }
            }
        }

        // Ir para cadastro
        txtCadastro.setOnClickListener {
            val intent = Intent(this, CadastroActivity::class.java)
            startActivity(intent)
        }

        // Recuperar senha
        txtEsqueciSenha.setOnClickListener {
            val intent = Intent(this, RecuperarSenhaActivity::class.java)
            startActivity(intent)
        }
    }
}
