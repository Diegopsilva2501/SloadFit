package com.example.sloadfit

import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope

import api.ExcluirContaRequest
import api.RetrofitClient

import kotlinx.coroutines.launch

class MinhaContaActivity : AppCompatActivity() {

    private var idUsuario: Int = -1

    private lateinit var txtNomeConta: TextView
    private lateinit var txtDataNascimentoConta: TextView
    private lateinit var txtEmailConta: TextView
    private lateinit var txtTelefoneConta: TextView

    private lateinit var btnEditarDados: Button
    private lateinit var btnAlterarSenha: Button
    private lateinit var btnExcluirConta: Button

    // Recebe o resultado da tela de edição
    private val editarDadosLauncher =
        registerForActivityResult(
            ActivityResultContracts.StartActivityForResult()
        ) { resultado ->
            if (resultado.resultCode == RESULT_OK) {
                consultarDadosUsuario()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_minha_conta)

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

        txtNomeConta = findViewById(R.id.txtNomeConta)
        txtDataNascimentoConta =
            findViewById(R.id.txtDataNascimentoConta)
        txtEmailConta = findViewById(R.id.txtEmailConta)
        txtTelefoneConta = findViewById(R.id.txtTelefoneConta)

        btnEditarDados = findViewById(R.id.btnEditarDados)
        btnAlterarSenha = findViewById(R.id.btnAlterarSenha)
        btnExcluirConta = findViewById(R.id.btnExcluirConta)

        // Abrir a tela de edição
        btnEditarDados.setOnClickListener {
            val intent = Intent(
                this,
                EditarDadosActivity::class.java
            )

            intent.putExtra("idUsuario", idUsuario)

            editarDadosLauncher.launch(intent)
        }

        // Abrir a tela de alteração de senha
        btnAlterarSenha.setOnClickListener {
            val intent = Intent(
                this,
                AlterarSenhaActivity::class.java
            )

            intent.putExtra("idUsuario", idUsuario)

            startActivity(intent)
        }

        // Solicitar exclusão da conta
        btnExcluirConta.setOnClickListener {
            confirmarExclusaoConta()
        }

        // Consultar os dados cadastrais
        consultarDadosUsuario()
    }

    private fun consultarDadosUsuario() {

        lifecycleScope.launch {
            try {
                val resposta = RetrofitClient.api
                    .consultarMinhaConta(idUsuario)

                if (resposta.isSuccessful) {

                    val usuario = resposta.body()

                    if (usuario != null) {
                        txtNomeConta.text = usuario.nome

                        txtDataNascimentoConta.text =
                            formatarData(usuario.dataNascimento)

                        txtEmailConta.text = usuario.email
                        txtTelefoneConta.text = usuario.telefone

                    } else {
                        Toast.makeText(
                            this@MinhaContaActivity,
                            "Não foi possível carregar os dados.",
                            Toast.LENGTH_LONG
                        ).show()
                    }

                } else {
                    Toast.makeText(
                        this@MinhaContaActivity,
                        "Erro ao consultar a conta. Código: ${resposta.code()}",
                        Toast.LENGTH_LONG
                    ).show()
                }

            } catch (e: Exception) {
                Toast.makeText(
                    this@MinhaContaActivity,
                    "Falha na conexão com o servidor.",
                    Toast.LENGTH_LONG
                ).show()

                e.printStackTrace()
            }
        }
    }

    // Primeira confirmação da exclusão
    private fun confirmarExclusaoConta() {

        AlertDialog.Builder(this)
            .setTitle("Excluir conta")
            .setMessage(
                "Tem certeza de que deseja excluir sua conta?\n\n" +
                        "Essa ação é permanente e todos os seus dados " +
                        "e históricos pessoais serão excluídos."
            )
            .setNegativeButton("Cancelar", null)
            .setPositiveButton("Continuar") { _, _ ->
                solicitarSenhaParaExclusao()
            }
            .show()
    }

    // Solicitar senha atual
    private fun solicitarSenhaParaExclusao() {

        val campoSenha = EditText(this).apply {
            hint = "Digite sua senha atual"
            inputType =
                InputType.TYPE_CLASS_TEXT or
                        InputType.TYPE_TEXT_VARIATION_PASSWORD
        }

        val container = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 8, 48, 0)

            addView(
                campoSenha,
                LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
                )
            )
        }

        val dialogo = AlertDialog.Builder(this)
            .setTitle("Confirmar identidade")
            .setMessage(
                "Digite sua senha atual para confirmar " +
                        "a exclusão permanente da conta."
            )
            .setView(container)
            .setNegativeButton("Cancelar", null)
            .setPositiveButton("Excluir conta", null)
            .create()

        dialogo.setOnShowListener {
            dialogo.getButton(AlertDialog.BUTTON_POSITIVE)
                .setOnClickListener {

                    val senha = campoSenha.text.toString()

                    if (senha.isBlank()) {
                        campoSenha.error = "Informe sua senha."
                        return@setOnClickListener
                    }

                    dialogo.dismiss()
                    excluirConta(senha)
                }
        }

        dialogo.show()
    }

    // Enviar solicitação de exclusão ao backend
    private fun excluirConta(senhaAtual: String) {

        btnExcluirConta.isEnabled = false

        lifecycleScope.launch {
            try {
                val resposta = RetrofitClient.api.excluirConta(
                    idUsuario,
                    ExcluirContaRequest(senhaAtual)
                )

                if (resposta.isSuccessful) {

                    Toast.makeText(
                        this@MinhaContaActivity,
                        "Conta excluída com sucesso.",
                        Toast.LENGTH_LONG
                    ).show()

                    // Retornar ao login e limpar a navegação anterior
                    val intent = Intent(
                        this@MinhaContaActivity,
                        MainActivity::class.java
                    )

                    intent.flags =
                        Intent.FLAG_ACTIVITY_NEW_TASK or
                                Intent.FLAG_ACTIVITY_CLEAR_TASK

                    startActivity(intent)
                    finish()

                } else {

                    val mensagemErro = resposta.errorBody()
                        ?.string()
                        ?.takeIf { it.isNotBlank() }
                        ?: "Não foi possível excluir a conta. Código: ${resposta.code()}"

                    Toast.makeText(
                        this@MinhaContaActivity,
                        mensagemErro,
                        Toast.LENGTH_LONG
                    ).show()

                    btnExcluirConta.isEnabled = true
                }

            } catch (e: Exception) {

                Toast.makeText(
                    this@MinhaContaActivity,
                    "Falha na comunicação com o servidor. " +
                            "Verifique sua conexão.",
                    Toast.LENGTH_LONG
                ).show()

                e.printStackTrace()

                btnExcluirConta.isEnabled = true
            }
        }
    }

    // Converter yyyy-MM-dd para dd/MM/yyyy
    private fun formatarData(data: String): String {

        val partes = data.split("-")

        return if (partes.size == 3) {
            "${partes[2]}/${partes[1]}/${partes[0]}"
        } else {
            data
        }
    }
}
