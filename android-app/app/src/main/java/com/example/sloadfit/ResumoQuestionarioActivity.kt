
package com.example.sloadfit

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import api.QuestionarioCompletoRequest
import api.RetrofitClient
import com.google.gson.Gson
import kotlinx.coroutines.launch

class ResumoQuestionarioActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_resumo_questionario)

        // Recupera os dados principais
        val idUsuario = intent.getIntExtra("idUsuario", -1)
        val diasTreino = intent.getIntExtra("dias_treino", -1)
        val idTipoObjetivo = intent.getIntExtra("id_objetivo", -1)
        val nomeObjetivo = intent.getStringExtra("nome_objetivo")

        // Valida os dados recebidos
        if (idUsuario == -1 || diasTreino == -1 ||
            idTipoObjetivo == -1 || nomeObjetivo.isNullOrBlank()
        ) {
            Toast.makeText(
                this,
                "Não foi possível carregar o resumo do questionário.",
                Toast.LENGTH_LONG
            ).show()

            finish()
            return
        }

        // Componentes da tela
        val txtResumoTreino =
            findViewById<TextView>(R.id.txtResumoTreino)

        val txtResumoSaude =
            findViewById<TextView>(R.id.txtResumoSaude)

        val txtResumoHistorico =
            findViewById<TextView>(R.id.txtResumoHistorico)

        val txtResumoLimitacoes =
            findViewById<TextView>(R.id.txtResumoLimitacoes)

        val btnVoltar =
            findViewById<Button>(R.id.btnVoltar)

        val btnFinalizar =
            findViewById<Button>(R.id.btnFinalizar)

        // Recupera as respostas em texto
        fun resposta(chave: String): String {
            return intent.getStringExtra(chave) ?: "Não informado"
        }

        // Converte Sim/Não para Boolean
        fun respostaSim(chave: String): Boolean {
            return intent.getStringExtra(chave)
                ?.equals("Sim", ignoreCase = true) == true
        }

        // Exibe o resumo do treino
        txtResumoTreino.text = """
            Dias de treino: $diasTreino dias por semana
            Objetivo: $nomeObjetivo
        """.trimIndent()

        // Exibe as respostas de saúde
        txtResumoSaude.text = """
            Diabetes: ${resposta("diabetes")}
            Pressão alta: ${resposta("pressao")}
            Problemas respiratórios: ${resposta("respiracao")}
            Outra condição: ${resposta("outraCondicao")}
            Descrição: ${resposta("descricaoOutraCondicao")}
        """.trimIndent()

        // Exibe o histórico físico
        txtResumoHistorico.text = """
            Fratura: ${resposta("fratura")}
            Escoliose: ${resposta("escoliose")}
            Lesão: ${resposta("lesao")}
            Dores: ${resposta("dores")}
        """.trimIndent()

        // Exibe as limitações físicas
        txtResumoLimitacoes.text = """
            Deficiência: ${resposta("deficiencia")}
            Mobilidade: ${resposta("mobilidade")}
            Restrição: ${resposta("restricao")}
            Outra limitação: ${resposta("outraLimitacao")}
        """.trimIndent()

        // Botão para voltar e corrigir as respostas
        btnVoltar.setOnClickListener {
            finish()
        }

        // Envia o questionário e solicita a geração do treino
        btnFinalizar.setOnClickListener {

            btnFinalizar.isEnabled = false

            // Monta os dados do questionário
            val questionario = QuestionarioCompletoRequest(
                idUsuario = idUsuario,
                diasTreino = diasTreino,
                idTipoObjetivo = idTipoObjetivo,

                // Saúde
                diabetes = respostaSim("diabetes"),
                pressaoAlta = respostaSim("pressao"),
                problemasRespiratorios = respostaSim("respiracao"),
                outraCondicao = respostaSim("outraCondicao"),
                descricaoOutraCondicao =
                    intent.getStringExtra("descricaoOutraCondicao") ?: "",

                // Histórico físico
                fratura = respostaSim("fratura"),
                escoliose = respostaSim("escoliose"),
                lesao = respostaSim("lesao"),
                dores = respostaSim("dores"),

                // Limitações físicas
                deficiencia = respostaSim("deficiencia"),
                mobilidade = respostaSim("mobilidade"),
                restricao = respostaSim("restricao"),
                outraLimitacao =
                    intent.getStringExtra("outraLimitacao") ?: ""
            )

            lifecycleScope.launch {

                var questionarioSalvo = false

                try {

                    // Primeira chamada: salva o questionário
                    val response =
                        RetrofitClient.api.salvarQuestionarioCompleto(
                            questionario
                        )

                    if (!response.isSuccessful) {

                        val erro = response.errorBody()?.string()

                        Toast.makeText(
                            this@ResumoQuestionarioActivity,
                            "Erro ao salvar questionário: ${erro ?: response.code()}",
                            Toast.LENGTH_LONG
                        ).show()

                        btnFinalizar.isEnabled = true
                        return@launch
                    }

                    questionarioSalvo = true

                    Toast.makeText(
                        this@ResumoQuestionarioActivity,
                        "Questionário salvo! Gerando seu treino...",
                        Toast.LENGTH_LONG
                    ).show()

                    // Segunda chamada: gera os treinos
                    val respostaTreino =
                        RetrofitClient.api.gerarTreino(idUsuario)

                    if (respostaTreino.isSuccessful) {

                        val treinoGerado = respostaTreino.body()

                        if (treinoGerado != null) {

                            // Converte a resposta da API em JSON
                            val treinoJson = Gson().toJson(treinoGerado)

                            // Abre a tela de treinos enviando os dados
                            val telaTreinos = Intent(
                                this@ResumoQuestionarioActivity,
                                TreinosActivity::class.java
                            )

                            telaTreinos.putExtra(
                                "treinoGeradoJson",
                                treinoJson
                            )

                            // Envia também o ID do usuário
                            telaTreinos.putExtra(
                                "idUsuario",
                                idUsuario
                            )

                            startActivity(telaTreinos)
                            finish()

                        } else {

                            Toast.makeText(
                                this@ResumoQuestionarioActivity,
                                "O servidor não retornou os dados do treino.",
                                Toast.LENGTH_LONG
                            ).show()
                        }

                    } else {

                        val erro = respostaTreino.errorBody()?.string()

                        Toast.makeText(
                            this@ResumoQuestionarioActivity,
                            "Questionário salvo, mas houve erro ao gerar " +
                                    "o treino: ${erro ?: respostaTreino.code()}",
                            Toast.LENGTH_LONG
                        ).show()
                    }

                } catch (e: Exception) {

                    val mensagem = if (questionarioSalvo) {
                        "Questionário salvo, mas ocorreu uma falha " +
                                "na geração do treino: ${e.message}"
                    } else {
                        "Falha ao salvar o questionário: ${e.message}"
                    }

                    Toast.makeText(
                        this@ResumoQuestionarioActivity,
                        mensagem,
                        Toast.LENGTH_LONG
                    ).show()

                } finally {

                    // Só permite tentar novamente se o questionário
                    // não tiver sido salvo.
                    if (!questionarioSalvo) {
                        btnFinalizar.isEnabled = true
                    }
                }
            }
        }

        // Ajuste das margens para as barras do sistema
        val main = findViewById<android.view.View>(R.id.main)

        val paddingLeft = main.paddingLeft
        val paddingTop = main.paddingTop
        val paddingRight = main.paddingRight
        val paddingBottom = main.paddingBottom

        ViewCompat.setOnApplyWindowInsetsListener(main) { v, insets ->

            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars()
            )

            v.setPadding(
                paddingLeft + systemBars.left,
                paddingTop + systemBars.top,
                paddingRight + systemBars.right,
                paddingBottom + systemBars.bottom
            )

            insets
        }
    }
}
