
package com.example.sloadfit

import android.content.Intent
import android.content.res.ColorStateList
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import api.RetrofitClient
import api.TreinoGeradoResponse
import com.google.gson.Gson
import kotlinx.coroutines.launch
import java.text.Normalizer

class TreinosActivity : AppCompatActivity() {

    private lateinit var txtNivelAtencao: TextView
    private lateinit var txtAlertasSaude: TextView
    private lateinit var txtObservacoesExercicios: TextView
    private lateinit var containerTreinos: LinearLayout
    private lateinit var btnHistorico: Button

    private var idUsuario: Int = -1

    // Guarda os treinos recebidos para atualizar o progresso depois.
    private var respostaTreinos: TreinoGeradoResponse? = null

    // Evita consultas simultâneas de progresso.
    private var carregandoProgresso = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_treinos)

        txtNivelAtencao = findViewById(R.id.txtNivelAtencao)
        txtAlertasSaude = findViewById(R.id.txtAlertasSaude)
        txtObservacoesExercicios =
            findViewById(R.id.txtObservacoesExercicios)

        containerTreinos = findViewById(R.id.containerTreinos)

        // Recupera o ID do usuário.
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

        // Recupera o botão de histórico definido no XML.
        btnHistorico = findViewById(R.id.btnHistorico)

        // Abre a tela de histórico.
        btnHistorico.setOnClickListener {

            val intent = Intent(
                this@TreinosActivity,
                HistoricoTreinoActivity::class.java
            )

            intent.putExtra(
                "idUsuario",
                idUsuario
            )

            startActivity(intent)
        }

        receberTreino()
    }

    // Atualiza o progresso sempre que a tela aparece.
    override fun onResume() {
        super.onResume()
        atualizarProgresso()
    }

    // Recebe os dados enviados pelas outras Activities.
    private fun receberTreino() {

        val json = intent.getStringExtra("treinoGeradoJson")

        if (json.isNullOrBlank()) {

            Toast.makeText(
                this,
                "Não foi possível carregar os treinos.",
                Toast.LENGTH_LONG
            ).show()

            finish()
            return
        }

        try {

            val resposta = Gson().fromJson(
                json,
                TreinoGeradoResponse::class.java
            )

            if (resposta == null) {

                Toast.makeText(
                    this,
                    "O servidor não retornou os dados dos treinos.",
                    Toast.LENGTH_LONG
                ).show()

                finish()
                return
            }

            respostaTreinos = resposta

            exibirInformacoes(resposta)
            exibirTreinos(resposta)

        } catch (e: Exception) {

            Toast.makeText(
                this,
                "Erro ao interpretar os dados dos treinos.",
                Toast.LENGTH_LONG
            ).show()

            finish()
        }
    }

    // Consulta o progresso das execuções no backend.
    private fun atualizarProgresso() {

        val respostaAtual = respostaTreinos ?: return

        if (idUsuario <= 0 || carregandoProgresso) {
            return
        }

        carregandoProgresso = true

        lifecycleScope.launch {

            try {

                val respostaApi =
                    RetrofitClient.api.consultarProgressoUsuario(idUsuario)

                if (respostaApi.isSuccessful) {

                    val listaProgresso = respostaApi.body() ?: emptyList()

                    // Relaciona cada progresso ao ID do respectivo treino.
                    val progressoPorTreino =
                        listaProgresso.associateBy { it.idTreino }

                    // Reconstrói os cartões com os dados atualizados.
                    exibirTreinos(
                        respostaAtual,
                        progressoPorTreino
                    )

                } else {

                    Toast.makeText(
                        this@TreinosActivity,
                        "Não foi possível atualizar o progresso dos treinos.",
                        Toast.LENGTH_SHORT
                    ).show()
                }

            } catch (e: Exception) {

                Toast.makeText(
                    this@TreinosActivity,
                    "Erro ao consultar o progresso dos treinos.",
                    Toast.LENGTH_SHORT
                ).show()

            } finally {

                carregandoProgresso = false
            }
        }
    }

    // Exibe o nível de atenção e os avisos.
    private fun exibirInformacoes(resposta: TreinoGeradoResponse) {

        txtNivelAtencao.text = when (resposta.nivelAtencao) {

            "SEM_ALERTA_IDENTIFICADO" ->
                "Nível de atenção:\nNenhum indicador de atenção identificado."

            "ATENCAO_INDIVIDUALIZADA" ->
                "Nível de atenção:\nAtenção individualizada. Considere as condições informadas no questionário."

            "REVISAO_ANTES_DA_GERACAO" ->
                "Nível de atenção:\nRevisão necessária antes da geração."

            else ->
                "Nível de atenção: ${resposta.nivelAtencao}"
        }

        // Alertas relacionados à saúde.
        txtAlertasSaude.text =
            if (resposta.alertasSaude.isEmpty()) {

                "NENHUM ALERTA DE SAÚDE\n\n" +
                        "Nenhum indicador de atenção foi identificado nas respostas."

            } else {

                "ATENÇÃO À SAÚDE\n\n" +
                        resposta.alertasSaude.joinToString("\n") {
                            "• $it"
                        }
            }

        // Observações sobre os exercícios.
        txtObservacoesExercicios.text =
            if (resposta.observacoesExercicios.isEmpty()) {

                "OBSERVAÇÕES DOS EXERCÍCIOS\n\n" +
                        "Nenhuma observação adicional."

            } else {

                "OBSERVAÇÕES DOS EXERCÍCIOS\n\n" +
                        resposta.observacoesExercicios.joinToString("\n") {
                            "• $it"
                        }
            }
    }

    // Exibe os dias de treino e seus respectivos exercícios.
    private fun exibirTreinos(
        resposta: TreinoGeradoResponse,
        progressoPorTreino: Map<Int, ProgressoTreinoResponse> = emptyMap()
    ) {

        containerTreinos.removeAllViews()

        for (treino in resposta.treinos) {

            // Recupera o progresso correspondente ao treino.
            val progresso = progressoPorTreino[treino.idTreino]

            val totalExercicios =
                progresso?.totalExercicios?.toInt()
                    ?: treino.exercicios.size

            val exerciciosConcluidos =
                progresso?.exerciciosConcluidos?.toInt() ?: 0

            val percentual = progresso?.percentual
                ?: if (totalExercicios > 0) {
                    (exerciciosConcluidos * 100) / totalExercicios
                } else {
                    0
                }

            val treinoConcluido =
                progresso?.status == "CONCLUIDO" &&
                        totalExercicios > 0 &&
                        exerciciosConcluidos >= totalExercicios

            // Cartão principal do dia.
            val cartaoTreino = LinearLayout(this).apply {

                orientation = LinearLayout.VERTICAL

                setPadding(
                    dp(16),
                    dp(16),
                    dp(16),
                    dp(16)
                )

                background =
                    android.graphics.drawable.GradientDrawable().apply {

                        setColor(
                            if (treinoConcluido) {
                                android.graphics.Color.rgb(25, 75, 60)
                            } else {
                                android.graphics.Color.rgb(27, 52, 74)
                            }
                        )

                        cornerRadius = dp(14).toFloat()
                    }

                isClickable = true
                isFocusable = true
            }

            val parametrosTreino = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )

            parametrosTreino.bottomMargin = dp(18)

            // Nome do treino e dia da semana.
            val tituloTreino = TextView(this).apply {

                text = "${treino.nomeTreino} - ${treino.diaSemana}"

                textSize = 19f

                setTextColor(android.graphics.Color.WHITE)

                setTypeface(
                    null,
                    android.graphics.Typeface.BOLD
                )

                setPadding(
                    0,
                    0,
                    0,
                    dp(14)
                )
            }

            cartaoTreino.addView(tituloTreino)

            // Texto do progresso.
            val textoProgresso = TextView(this).apply {

                text = if (treinoConcluido) {
                    "TREINO CONCLUÍDO"
                } else {
                    "Progresso: $exerciciosConcluidos/$totalExercicios exercícios • $percentual%"
                }

                textSize = 14f

                setTextColor(
                    if (treinoConcluido) {
                        android.graphics.Color.rgb(150, 255, 190)
                    } else {
                        android.graphics.Color.WHITE
                    }
                )

                setTypeface(
                    null,
                    android.graphics.Typeface.BOLD
                )

                setPadding(
                    0,
                    0,
                    0,
                    dp(8)
                )
            }

            cartaoTreino.addView(textoProgresso)

            // Barra visual de progresso.
            val barraProgresso = ProgressBar(
                this,
                null,
                android.R.attr.progressBarStyleHorizontal
            ).apply {

                max = 100

                progress = percentual.coerceIn(0, 100)

                progressTintList = ColorStateList.valueOf(
                    if (treinoConcluido) {
                        android.graphics.Color.rgb(100, 230, 150)
                    } else {
                        android.graphics.Color.rgb(50, 170, 230)
                    }
                )

                progressBackgroundTintList = ColorStateList.valueOf(
                    android.graphics.Color.rgb(70, 85, 100)
                )
            }

            val parametrosBarra = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                dp(10)
            )

            parametrosBarra.bottomMargin = dp(18)

            cartaoTreino.addView(
                barraProgresso,
                parametrosBarra
            )

            // Exercícios do dia.
            for (exercicio in treino.exercicios) {

                val cartaoExercicio = LinearLayout(this).apply {

                    orientation = LinearLayout.VERTICAL

                    setPadding(
                        dp(14),
                        dp(12),
                        dp(14),
                        dp(12)
                    )

                    background =
                        android.graphics.drawable.GradientDrawable().apply {

                            setColor(
                                android.graphics.Color.rgb(13, 27, 42)
                            )

                            cornerRadius = dp(10).toFloat()
                        }
                }

                // Imagem ilustrativa do exercício.
                adicionarImagemExercicio(
                    cartaoExercicio,
                    exercicio.nomeExercicio
                )

                // Nome do exercício.
                val tituloExercicio = TextView(this).apply {

                    text = "${exercicio.ordemExercicio}. ${exercicio.nomeExercicio}"

                    textSize = 16f

                    setTextColor(android.graphics.Color.WHITE)

                    setTypeface(
                        null,
                        android.graphics.Typeface.BOLD
                    )
                }

                cartaoExercicio.addView(tituloExercicio)

                // Monta os detalhes do exercício.
                val detalhes = mutableListOf<String>()

                detalhes.add("Séries: ${exercicio.series}")

                exercicio.repeticoes?.let {
                    detalhes.add("Repetições: $it")
                }

                exercicio.duracaoSegundos?.let {

                    val minutos = it / 60
                    val segundos = it % 60

                    detalhes.add(
                        if (segundos == 0) {
                            "Duração: $minutos min"
                        } else {
                            "Duração: ${minutos}min ${segundos}s"
                        }
                    )
                }

                exercicio.observacaoCarga?.let {
                    if (it.isNotBlank()) {
                        detalhes.add("Orientação: $it")
                    }
                }

                // Texto com os detalhes.
                val textoDetalhes = TextView(this).apply {

                    text = detalhes.joinToString("\n")

                    textSize = 14f

                    setTextColor(
                        android.graphics.Color.rgb(190, 205, 220)
                    )

                    setPadding(
                        0,
                        dp(8),
                        0,
                        0
                    )

                    setLineSpacing(
                        dp(3).toFloat(),
                        1f
                    )
                }

                cartaoExercicio.addView(textoDetalhes)

                val parametrosExercicio = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                )

                parametrosExercicio.bottomMargin = dp(10)

                cartaoTreino.addView(
                    cartaoExercicio,
                    parametrosExercicio
                )
            }

            // Clique para iniciar ou continuar a execução.
            cartaoTreino.setOnClickListener {

                iniciarExecucao(
                    treino.idTreino,
                    cartaoTreino
                )
            }

            containerTreinos.addView(
                cartaoTreino,
                parametrosTreino
            )
        }
    }

    // Localiza e adiciona a imagem correspondente ao exercício.
    private fun adicionarImagemExercicio(
        cartao: LinearLayout,
        nomeExercicio: String
    ) {

        // Remove acentos e normaliza o nome.
        val nomeImagem = Normalizer.normalize(
            nomeExercicio,
            Normalizer.Form.NFD
        )
            .replace("\\p{Mn}+".toRegex(), "")
            .lowercase()
            .replace("[^a-z0-9]+".toRegex(), "_")
            .trim('_')

        // Ajuste para o nome específico do arquivo salvo.
        val nomeImagemFinal = when (nomeImagem) {

            "extensao_de_triceps_em_pe" ->
                "extensao_triceps_em_pe"

            else -> nomeImagem
        }

        // Procura a imagem na pasta drawable.
        val idImagem = resources.getIdentifier(
            nomeImagemFinal,
            "drawable",
            packageName
        )

        // Adiciona a imagem somente se ela existir.
        if (idImagem != 0) {

            val imagem = ImageView(this).apply {

                setImageResource(idImagem)

                scaleType = ImageView.ScaleType.FIT_CENTER

                adjustViewBounds = true
            }

            val parametrosImagem = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                dp(160)
            )

            parametrosImagem.bottomMargin = dp(10)

            cartao.addView(
                imagem,
                0,
                parametrosImagem
            )
        }
    }

    // Solicita ao backend o início da execução.
    private fun iniciarExecucao(
        idTreino: Int,
        cartaoTreino: LinearLayout
    ) {

        cartaoTreino.isEnabled = false

        lifecycleScope.launch {

            try {

                val resposta = RetrofitClient.api.iniciarTreino(
                    idUsuario,
                    idTreino
                )

                if (resposta.isSuccessful) {

                    val execucao = resposta.body()

                    if (execucao != null) {

                        val execucaoJson = Gson().toJson(execucao)

                        val telaExecucao = Intent(
                            this@TreinosActivity,
                            ExecucaoTreinoActivity::class.java
                        )

                        telaExecucao.putExtra(
                            "execucaoJson",
                            execucaoJson
                        )

                        startActivity(telaExecucao)

                    } else {

                        Toast.makeText(
                            this@TreinosActivity,
                            "O servidor não retornou os dados da execução.",
                            Toast.LENGTH_LONG
                        ).show()
                    }

                } else {

                    val erro = resposta.errorBody()?.string()

                    Toast.makeText(
                        this@TreinosActivity,
                        "Erro ao iniciar treino: ${erro ?: resposta.code()}",
                        Toast.LENGTH_LONG
                    ).show()
                }

            } catch (e: Exception) {

                Toast.makeText(
                    this@TreinosActivity,
                    "Não foi possível conectar ao servidor.",
                    Toast.LENGTH_LONG
                ).show()

            } finally {

                cartaoTreino.isEnabled = true
            }
        }
    }

    // Converte valores dp para pixels.
    private fun dp(valor: Int): Int {

        return (
                valor * resources.displayMetrics.density
                ).toInt()
    }
}
