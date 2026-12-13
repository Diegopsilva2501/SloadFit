
package com.example.sloadfit

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import api.RetrofitClient
import api.UsuarioAtualizacaoRequest
import kotlinx.coroutines.launch

class EditarDadosActivity : AppCompatActivity() {

    private var idUsuario: Int = -1

    private lateinit var edtNome: EditText
    private lateinit var edtDataNascimento: EditText
    private lateinit var edtEmail: EditText
    private lateinit var edtTelefone: EditText

    private lateinit var btnSalvarAlteracoes: Button
    private lateinit var btnVoltarEditar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_editar_dados)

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

        edtNome = findViewById(R.id.edtNomeEditar)
        edtDataNascimento = findViewById(R.id.edtDataNascimentoEditar)
        edtEmail = findViewById(R.id.edtEmailEditar)
        edtTelefone = findViewById(R.id.edtTelefoneEditar)

        btnSalvarAlteracoes = findViewById(R.id.btnSalvarAlteracoes)
        btnVoltarEditar = findViewById(R.id.btnVoltarEditar)

        consultarDadosUsuario()

        btnSalvarAlteracoes.setOnClickListener {
            salvarAlteracoes()
        }

        btnVoltarEditar.setOnClickListener {
            finish()
        }
    }

    // Consultar dados atuais do usuário
    private fun consultarDadosUsuario() {

        lifecycleScope.launch {
            try {
                val resposta = RetrofitClient.api
                    .consultarMinhaConta(idUsuario)

                if (resposta.isSuccessful) {

                    val usuario = resposta.body()

                    if (usuario != null) {
                        edtNome.setText(usuario.nome)
                        edtDataNascimento.setText(usuario.dataNascimento)
                        edtEmail.setText(usuario.email)
                        edtTelefone.setText(usuario.telefone ?: "")
                    } else {
                        Toast.makeText(
                            this@EditarDadosActivity,
                            "Não foi possível carregar os dados.",
                            Toast.LENGTH_LONG
                        ).show()
                    }

                } else {
                    Toast.makeText(
                        this@EditarDadosActivity,
                        "Erro ao consultar os dados. Código: ${resposta.code()}",
                        Toast.LENGTH_LONG
                    ).show()
                }

            } catch (e: Exception) {
                Toast.makeText(
                    this@EditarDadosActivity,
                    "Falha na conexão com o servidor.",
                    Toast.LENGTH_LONG
                ).show()

                e.printStackTrace()
            }
        }
    }

    // Validar e enviar as alterações
    private fun salvarAlteracoes() {

        val nome = edtNome.text.toString().trim()
        val dataNascimento = edtDataNascimento.text.toString().trim()
        val email = edtEmail.text.toString().trim()
        val telefone = edtTelefone.text.toString().trim()

        if (nome.isEmpty() || dataNascimento.isEmpty() || email.isEmpty()) {
            Toast.makeText(
                this,
                "Preencha nome, data de nascimento e e-mail.",
                Toast.LENGTH_LONG
            ).show()
            return
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            Toast.makeText(
                this,
                "Informe um e-mail válido.",
                Toast.LENGTH_LONG
            ).show()
            return
        }

        if (telefone.isNotEmpty() &&
            !telefone.matches(Regex("^[0-9]{10,11}$"))
        ) {
            Toast.makeText(
                this,
                "O telefone deve conter DDD e ter 10 ou 11 números.",
                Toast.LENGTH_LONG
            ).show()
            return
        }

        val dados = UsuarioAtualizacaoRequest(
            nome = nome,
            dataNascimento = dataNascimento,
            email = email,
            telefone = telefone.ifEmpty { null }
        )

        lifecycleScope.launch {
            try {
                btnSalvarAlteracoes.isEnabled = false

                val resposta = RetrofitClient.api
                    .atualizarDadosUsuario(idUsuario, dados)

                if (resposta.isSuccessful) {

                    Toast.makeText(
                        this@EditarDadosActivity,
                        "Dados atualizados com sucesso!",
                        Toast.LENGTH_LONG
                    ).show()

                    setResult(RESULT_OK)
                    finish()

                } else {

                    val mensagem = resposta.errorBody()
                        ?.string()
                        ?: "Não foi possível atualizar os dados."

                    Toast.makeText(
                        this@EditarDadosActivity,
                        mensagem,
                        Toast.LENGTH_LONG
                    ).show()
                }

            } catch (e: Exception) {
                Toast.makeText(
                    this@EditarDadosActivity,
                    "Falha na conexão com o servidor.",
                    Toast.LENGTH_LONG
                ).show()

                e.printStackTrace()

            } finally {
                btnSalvarAlteracoes.isEnabled = true
            }
        }
    }
}
