package com.example.sloadfit

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast

import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope

import api.RetrofitClient
import com.google.gson.Gson

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class BoasVindasActivity : AppCompatActivity() {

    // Dados do usuário autenticado
    private var idUsuario: Int = -1
    private var nomeUsuario: String? = null
    private var emailUsuario: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContentView(R.layout.activity_boas_vindas)

        // Recebendo os dados enviados pela MainActivity
        idUsuario = intent.getIntExtra("idUsuario", -1)
        nomeUsuario = intent.getStringExtra("nomeUsuario")
        emailUsuario = intent.getStringExtra("emailUsuario")

        // Conferindo se os dados foram recebidos
        if (idUsuario == -1 || nomeUsuario == null || emailUsuario == null) {

            Toast.makeText(
                this,
                "Não foi possível carregar os dados do usuário.",
                Toast.LENGTH_LONG
            ).show()

            finish()
            return
        }

        // Identificando os botões
        val btnComecar = findViewById<Button>(R.id.btnComecar)
        val btnMinhaConta = findViewById<Button>(R.id.btnMinhaConta)

        // Abrir Minha Conta
        btnMinhaConta.setOnClickListener {

            val intent = Intent(
                this@BoasVindasActivity,
                MinhaContaActivity::class.java
            )

            intent.putExtra("idUsuario", idUsuario)
            intent.putExtra("nomeUsuario", nomeUsuario)
            intent.putExtra("emailUsuario", emailUsuario)

            startActivity(intent)
        }

        // Começar: consultar treinos existentes na API
        btnComecar.setOnClickListener {

            // Evita múltiplos cliques durante a consulta
            btnComecar.isEnabled = false

            lifecycleScope.launch {

                try {

                    // Consulta os treinos existentes na API
                    val resposta = withContext(Dispatchers.IO) {
                        RetrofitClient.api.consultarTreinos(idUsuario)
                    }

                    if (resposta.isSuccessful) {

                        val dadosTreino = resposta.body()

                        if (dadosTreino == null) {

                            Toast.makeText(
                                this@BoasVindasActivity,
                                "Não foi possível carregar os dados dos treinos.",
                                Toast.LENGTH_LONG
                            ).show()

                        } else if (dadosTreino.treinos.isNotEmpty()) {

                            // O usuário já possui treino.
                            // Abre diretamente a tela de treinos.

                            val treinoJson = Gson().toJson(dadosTreino)

                            val intent = Intent(
                                this@BoasVindasActivity,
                                TreinosActivity::class.java
                            )

                            intent.putExtra(
                                "treinoGeradoJson",
                                treinoJson
                            )

                            // Envia o ID do usuário
                            intent.putExtra(
                                "idUsuario",
                                idUsuario
                            )

                            startActivity(intent)

                        } else {

                            // O usuário ainda não possui treino.
                            // Encaminha para o questionário de saúde.

                            val intent = Intent(
                                this@BoasVindasActivity,
                                QuestionarioSaudeActivity::class.java
                            )

                            intent.putExtra("idUsuario", idUsuario)

                            startActivity(intent)
                        }

                    } else {

                        // Erro retornado pelo servidor
                        Toast.makeText(
                            this@BoasVindasActivity,
                            "Erro ao consultar treinos. Código: ${resposta.code()}",
                            Toast.LENGTH_LONG
                        ).show()
                    }

                } catch (e: Exception) {

                    // Erro de conexão ou comunicação com a API
                    Toast.makeText(
                        this@BoasVindasActivity,
                        "Não foi possível conectar ao servidor. Verifique sua conexão.",
                        Toast.LENGTH_LONG
                    ).show()

                } finally {

                    // Reabilita o botão
                    btnComecar.isEnabled = true
                }
            }
        }

        // Ajuste das margens para as barras do sistema
        ViewCompat.setOnApplyWindowInsetsListener(
            findViewById(R.id.main)
        ) { v, insets ->

            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars()
            )

            v.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )

            insets
        }
    }
}
