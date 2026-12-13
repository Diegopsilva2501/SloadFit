
package com.example.sloadfit

import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import api.ExecucaoDetalhadaResponse
import api.ExecucaoExercicioResponse
import api.RetrofitClient
import com.google.gson.Gson
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.text.Normalizer

class ExecucaoTreinoActivity : AppCompatActivity() {

    private lateinit var txtTituloExecucao: TextView
    private lateinit var txtStatusExecucao: TextView
    private lateinit var txtProgressoExecucao: TextView
    private lateinit var txtPercentualExecucao: TextView
    private lateinit var progressBarExecucao: ProgressBar
    private lateinit var containerExercicios: LinearLayout
    private lateinit var btnFinalizarTreino: Button

    private var idExecucao: Int = -1

    private lateinit var dadosExecucao: ExecucaoDetalhadaResponse

    private val exerciciosConcluidos = mutableSetOf<Int>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_execucao_treino)

        txtTituloExecucao = findViewById(R.id.txtTituloExecucao)
        txtStatusExecucao = findViewById(R.id.txtStatusExecucao)
        txtProgressoExecucao = findViewById(R.id.txtProgressoExecucao)
        txtPercentualExecucao = findViewById(R.id.txtPercentualExecucao)
        progressBarExecucao = findViewById(R.id.progressBarExecucao)
        containerExercicios = findViewById(R.id.containerExercicios)
        btnFinalizarTreino = findViewById(R.id.btnFinalizarTreino)

        receberExecucao()

        btnFinalizarTreino.setOnClickListener {
            finalizarTreino()
        }
    }

    // Recebe os dados da execução enviados pela TreinosActivity
    private fun receberExecucao() {

        val json = intent.getStringExtra("execucaoJson")

        if (json.isNullOrBlank()) {

            Toast.makeText(
                this,
                "Não foi possível carregar a execução.",
                Toast.LENGTH_LONG
            ).show()

            finish()
            return
        }

        try {

            val resposta: ExecucaoDetalhadaResponse? = Gson().fromJson(
                json,
                ExecucaoDetalhadaResponse::class.java
            )

            if (resposta == null) {

                Toast.makeText(
                    this,
                    "Dados da execução inválidos.",
                    Toast.LENGTH_LONG
                ).show()

                finish()
                return
            }

            dadosExecucao = resposta

            idExecucao = dadosExecucao.execucao.idExecucao

            // Recupera os exercícios já concluídos
            dadosExecucao.exercicios.forEach { exercicio ->

                if (exercicio.concluido) {

                    exerciciosConcluidos.add(
                        exercicio.idTreinoExercicio
                    )
                }
            }

            exibirExecucao()

        } catch (e: Exception) {

            Toast.makeText(
                this,
                "Erro ao interpretar os dados da execução.",
                Toast.LENGTH_LONG
            ).show()

            finish()
        }
    }

    // Exibe as informações gerais da execução
    private fun exibirExecucao() {

        val execucao = dadosExecucao.execucao

        txtTituloExecucao.text =
            "${execucao.nomeTreino}\nExecução do treino"

        txtStatusExecucao.text =
            "Status: ${execucao.status}"

        exibirExercicios()

        atualizarProgresso()
    }

    // Cria os cartões dos exercícios
    private fun exibirExercicios() {

        containerExercicios.removeAllViews()

        for (exercicio in dadosExecucao.exercicios) {

            val cartao = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL

                setPadding(
                    dp(16),
                    dp(14),
                    dp(16),
                    dp(14)
                )

                background = GradientDrawable().apply {
                    setColor(Color.rgb(27, 52, 74))
                    cornerRadius = dp(14).toFloat()
                }
            }

            val parametros = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )

            parametros.bottomMargin = dp(14)

            // Imagem ilustrativa do exercício
            adicionarImagemExercicio(
                cartao,
                exercicio.nomeExercicio
            )

            // Nome do exercício
            val titulo = TextView(this).apply {
                text = "${exercicio.ordemExercicio}. ${exercicio.nomeExercicio}"

                textSize = 18f

                setTextColor(Color.WHITE)

                setTypeface(
                    null,
                    Typeface.BOLD
                )
            }

            cartao.addView(titulo)

            // Descrição do exercício
            exercicio.descricao?.let {
                if (it.isNotBlank()) {

                    val descricao = criarTexto(it)

                    cartao.addView(descricao)
                }
            }

            // Detalhes do exercício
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

            cartao.addView(
                criarTexto(detalhes.joinToString("\n"))
            )

            // Checkbox de conclusão
            val checkConclusao = CheckBox(this).apply {
                text = "Exercício concluído"

                textSize = 15f

                setTextColor(Color.WHITE)

                // Recupera o estado salvo no backend
                isChecked = exerciciosConcluidos.contains(
                    exercicio.idTreinoExercicio
                )

                isEnabled = true

                setPadding(
                    0,
                    dp(10),
                    0,
                    0
                )
            }

            // Configura os eventos depois de definir o estado inicial
            configurarListener(
                checkConclusao,
                exercicio
            )

            cartao.addView(checkConclusao)

            containerExercicios.addView(
                cartao,
                parametros
            )
        }
    }

    // Localiza e adiciona a imagem correspondente ao exercício
    private fun adicionarImagemExercicio(
        cartao: LinearLayout,
        nomeExercicio: String
    ) {

        // Remove acentos e normaliza o nome
        val nomeImagem = Normalizer.normalize(
            nomeExercicio,
            Normalizer.Form.NFD
        )
            .replace("\\p{Mn}+".toRegex(), "")
            .lowercase()
            .replace("[^a-z0-9]+".toRegex(), "_")
            .trim('_')

        // Ajustes para nomes específicos dos arquivos
        val nomeImagemFinal = when (nomeImagem) {

            "extensao_de_triceps_em_pe" ->
                "extensao_triceps_em_pe"

            else -> nomeImagem
        }

        // Procura a imagem na pasta drawable
        val idImagem = resources.getIdentifier(
            nomeImagemFinal,
            "drawable",
            packageName
        )

        // Adiciona a imagem somente se ela existir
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

    // Configura o evento de marcar e desmarcar
    private fun configurarListener(
        checkConclusao: CheckBox,
        exercicio: ExecucaoExercicioResponse
    ) {

        checkConclusao.setOnCheckedChangeListener { _, marcado ->
            alterarConclusaoExercicio(
                exercicio,
                checkConclusao,
                marcado
            )
        }
    }

    // Envia a alteração do exercício para a API
    private fun alterarConclusaoExercicio(
        exercicio: ExecucaoExercicioResponse,
        checkConclusao: CheckBox,
        marcado: Boolean
    ) {

        // Evita novas alterações enquanto a API processa a requisição
        checkConclusao.isEnabled = false

        lifecycleScope.launch {

            try {

                val resposta = withContext(Dispatchers.IO) {
                    if (marcado) {

                        RetrofitClient.api.concluirExercicio(
                            idExecucao,
                            exercicio.idTreinoExercicio
                        )

                    } else {

                        RetrofitClient.api.desmarcarExercicio(
                            idExecucao,
                            exercicio.idTreinoExercicio
                        )
                    }
                }

                if (resposta.isSuccessful) {

                    if (marcado) {

                        exerciciosConcluidos.add(
                            exercicio.idTreinoExercicio
                        )

                        Toast.makeText(
                            this@ExecucaoTreinoActivity,
                            "Exercício concluído!",
                            Toast.LENGTH_SHORT
                        ).show()

                    } else {

                        exerciciosConcluidos.remove(
                            exercicio.idTreinoExercicio
                        )

                        // O backend reabre o treino quando necessário
                        txtStatusExecucao.text =
                            "Status: EM_ANDAMENTO"

                        Toast.makeText(
                            this@ExecucaoTreinoActivity,
                            "Exercício desmarcado!",
                            Toast.LENGTH_SHORT
                        ).show()
                    }

                    checkConclusao.isEnabled = true

                    atualizarProgresso()

                } else {

                    restaurarCheckbox(
                        checkConclusao,
                        exercicio,
                        !marcado
                    )

                    Toast.makeText(
                        this@ExecucaoTreinoActivity,
                        if (marcado) {
                            "Não foi possível concluir o exercício."
                        } else {
                            "Não foi possível desmarcar o exercício."
                        },
                        Toast.LENGTH_LONG
                    ).show()
                }

            } catch (e: Exception) {

                restaurarCheckbox(
                    checkConclusao,
                    exercicio,
                    !marcado
                )

                Toast.makeText(
                    this@ExecucaoTreinoActivity,
                    "Erro de conexão ao atualizar exercício.",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }

    // Restaura o estado anterior caso a requisição falhe
    private fun restaurarCheckbox(
        checkConclusao: CheckBox,
        exercicio: ExecucaoExercicioResponse,
        estadoAnterior: Boolean
    ) {

        // Remove temporariamente o listener para não gerar outra requisição
        checkConclusao.setOnCheckedChangeListener(null)

        checkConclusao.isChecked = estadoAnterior
        checkConclusao.isEnabled = true

        // Configura novamente o listener
        configurarListener(
            checkConclusao,
            exercicio
        )
    }

    // Atualiza o progresso e libera o botão quando necessário
    private fun atualizarProgresso() {

        val total = dadosExecucao.exercicios.size
        val concluidos = exerciciosConcluidos.size

        txtProgressoExecucao.text =
            "Exercícios concluídos: $concluidos/$total"

        // Calcula o percentual de conclusão
        val percentual = if (total > 0) {
            (concluidos * 100) / total
        } else {
            0
        }

        // Atualiza a barra visual
        progressBarExecucao.progress = percentual

        // Atualiza o percentual numérico
        txtPercentualExecucao.text = "$percentual%"

        // Libera o botão somente quando todos forem concluídos
        btnFinalizarTreino.isEnabled =
            total > 0 && concluidos == total
    }

    // Finaliza a execução completa do treino
    private fun finalizarTreino() {

        if (exerciciosConcluidos.size != dadosExecucao.exercicios.size) {

            Toast.makeText(
                this,
                "Conclua todos os exercícios antes de finalizar.",
                Toast.LENGTH_LONG
            ).show()

            return
        }

        btnFinalizarTreino.isEnabled = false

        lifecycleScope.launch {

            try {

                val resposta = withContext(Dispatchers.IO) {
                    RetrofitClient.api.finalizarTreino(
                        idExecucao
                    )
                }

                if (resposta.isSuccessful) {

                    txtStatusExecucao.text =
                        "Status: CONCLUÍDO"

                    Toast.makeText(
                        this@ExecucaoTreinoActivity,
                        "Treino finalizado com sucesso!",
                        Toast.LENGTH_LONG
                    ).show()

                    finish()

                } else {

                    btnFinalizarTreino.isEnabled = true

                    Toast.makeText(
                        this@ExecucaoTreinoActivity,
                        "Não foi possível finalizar o treino.",
                        Toast.LENGTH_LONG
                    ).show()
                }

            } catch (e: Exception) {

                btnFinalizarTreino.isEnabled = true

                Toast.makeText(
                    this@ExecucaoTreinoActivity,
                    "Erro de conexão ao finalizar o treino.",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }

    // Cria textos padronizados para os cartões
    private fun criarTexto(conteudo: String): TextView {

        return TextView(this).apply {
            text = conteudo

            textSize = 14f

            setTextColor(
                Color.rgb(190, 205, 220)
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
    }

    // Converte dp para pixels
    private fun dp(valor: Int): Int {

        return (
                valor * resources.displayMetrics.density
                ).toInt()
    }
}
