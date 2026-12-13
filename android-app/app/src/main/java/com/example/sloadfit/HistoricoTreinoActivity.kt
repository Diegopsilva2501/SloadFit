
package com.example.sloadfit

import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import api.RetrofitClient
import com.google.gson.Gson
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

class HistoricoTreinoActivity : AppCompatActivity() {

    private lateinit var txtResumoHistorico: TextView
    private lateinit var containerHistorico: LinearLayout

    private var idUsuario: Int = -1

    private val formatoData =
        DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_historico_treino)

        txtResumoHistorico =
            findViewById(R.id.txtResumoHistorico)

        containerHistorico =
            findViewById(R.id.containerHistorico)

        idUsuario = intent.getIntExtra("idUsuario", -1)

        if (idUsuario <= 0) {
            Toast.makeText(
                this,
                "Não foi possível identificar o usuário.",
                Toast.LENGTH_LONG
            ).show()

            finish()
            return
        }

        carregarHistorico()
    }

    private fun carregarHistorico() {

        txtResumoHistorico.text = "Carregando histórico..."

        lifecycleScope.launch {

            try {

                val resposta = withContext(Dispatchers.IO) {
                    RetrofitClient.api.consultarHistoricoUsuario(
                        idUsuario
                    )
                }

                if (resposta.isSuccessful) {

                    val historico =
                        resposta.body() ?: emptyList()

                    exibirHistorico(historico)

                } else {

                    txtResumoHistorico.text =
                        "Não foi possível carregar o histórico."

                    Toast.makeText(
                        this@HistoricoTreinoActivity,
                        "Erro ao consultar histórico: ${resposta.code()}",
                        Toast.LENGTH_LONG
                    ).show()
                }

            } catch (e: Exception) {

                txtResumoHistorico.text =
                    "Erro de conexão ao carregar histórico."

                Toast.makeText(
                    this@HistoricoTreinoActivity,
                    "Verifique sua conexão com o servidor.",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }

    private fun exibirHistorico(
        historico: List<HistoricoTreinoResponse>
    ) {

        containerHistorico.removeAllViews()

        if (historico.isEmpty()) {

            txtResumoHistorico.text =
                "Você ainda não possui execuções registradas."

            val mensagem = criarTexto(
                "Quando você iniciar e realizar seus treinos, " +
                        "eles aparecerão aqui."
            )

            containerHistorico.addView(mensagem)

            return
        }

        val concluidos = historico.count {
            it.status == "CONCLUIDO"
        }

        val emAndamento = historico.count {
            it.status == "EM_ANDAMENTO"
        }

        txtResumoHistorico.text =
            "Total de execuções: ${historico.size}\n\n" +
                    "Treinos concluídos: $concluidos\n" +
                    "Treinos em andamento: $emAndamento"

        for (execucao in historico) {

            criarCartaoHistorico(execucao)
        }
    }

    private fun criarCartaoHistorico(
        execucao: HistoricoTreinoResponse
    ) {

        val cartao = LinearLayout(this).apply {

            orientation = LinearLayout.VERTICAL

            setPadding(
                dp(16),
                dp(16),
                dp(16),
                dp(16)
            )

            background = GradientDrawable().apply {
                setColor(Color.rgb(27, 52, 74))
                cornerRadius = dp(14).toFloat()
            }

            isClickable = true
            isFocusable = true
        }

        val parametros = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )

        parametros.bottomMargin = dp(14)

        val titulo = TextView(this).apply {

            text = execucao.nomeTreino

            textSize = 19f

            setTextColor(Color.WHITE)

            setTypeface(
                null,
                Typeface.BOLD
            )
        }

        cartao.addView(titulo)

        val statusTexto =
            when (execucao.status) {
                "CONCLUIDO" -> "CONCLUÍDO"
                "EM_ANDAMENTO" -> "EM ANDAMENTO"
                else -> execucao.status
            }

        val status = TextView(this).apply {

            text = "Status: $statusTexto"

            textSize = 14f

            setTextColor(
                if (execucao.status == "CONCLUIDO") {
                    Color.rgb(100, 220, 140)
                } else {
                    Color.rgb(255, 213, 128)
                }
            )

            setTypeface(
                null,
                Typeface.BOLD
            )

            setPadding(
                0,
                dp(8),
                0,
                dp(8)
            )
        }

        cartao.addView(status)

        val dataInicio = formatarData(
            execucao.dataInicio
        )

        val dataConclusao =
            execucao.dataConclusao?.let {
                formatarData(it)
            } ?: "Não finalizado"

        cartao.addView(
            criarTexto("Início: $dataInicio")
        )

        cartao.addView(
            criarTexto("Conclusão: $dataConclusao")
        )

        cartao.addView(
            criarTexto(
                "Exercícios: ${execucao.exerciciosConcluidos}/" +
                        "${execucao.totalExercicios}"
            )
        )

        val percentual = execucao.percentual.coerceIn(0, 100)

        val barra = ProgressBar(
            this,
            null,
            android.R.attr.progressBarStyleHorizontal
        ).apply {

            max = 100

            progress = percentual

            progressTintList =
                android.content.res.ColorStateList.valueOf(
                    if (execucao.status == "CONCLUIDO") {
                        Color.rgb(65, 190, 110)
                    } else {
                        Color.rgb(45, 130, 220)
                    }
                )

            setPadding(
                0,
                dp(10),
                0,
                dp(4)
            )
        }

        cartao.addView(
            barra,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                dp(14)
            )
        )

        val textoPercentual = TextView(this).apply {

            text = "$percentual% concluído"

            textSize = 14f

            setTextColor(Color.WHITE)

            gravity = Gravity.END

            setPadding(
                0,
                dp(4),
                0,
                dp(8)
            )
        }

        cartao.addView(textoPercentual)

        val orientacao = TextView(this).apply {

            text = "Toque para consultar esta execução"

            textSize = 12f

            setTextColor(
                Color.rgb(169, 184, 200)
            )

            setPadding(
                0,
                dp(8),
                0,
                0
            )
        }

        cartao.addView(orientacao)

        cartao.setOnClickListener {

            abrirDetalhes(execucao.idExecucao)
        }

        containerHistorico.addView(
            cartao,
            parametros
        )
    }

    private fun abrirDetalhes(idExecucao: Int) {

        lifecycleScope.launch {

            try {

                val resposta = withContext(Dispatchers.IO) {

                    RetrofitClient.api.consultarExecucao(
                        idExecucao
                    )
                }

                if (resposta.isSuccessful) {

                    val execucao = resposta.body()

                    if (execucao != null) {

                        val json = Gson().toJson(execucao)

                        val intent = Intent(
                            this@HistoricoTreinoActivity,
                            ExecucaoTreinoActivity::class.java
                        )

                        intent.putExtra(
                            "execucaoJson",
                            json
                        )

                        startActivity(intent)

                    } else {

                        Toast.makeText(
                            this@HistoricoTreinoActivity,
                            "Não foi possível carregar os detalhes.",
                            Toast.LENGTH_LONG
                        ).show()
                    }

                } else {

                    Toast.makeText(
                        this@HistoricoTreinoActivity,
                        "Erro ao consultar execução: ${resposta.code()}",
                        Toast.LENGTH_LONG
                    ).show()
                }

            } catch (e: Exception) {

                Toast.makeText(
                    this@HistoricoTreinoActivity,
                    "Erro de conexão ao consultar execução.",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }

    private fun formatarData(data: String): String {

        return try {

            LocalDateTime.parse(data)
                .format(formatoData)

        } catch (e: Exception) {

            data
        }
    }

    private fun criarTexto(conteudo: String): TextView {

        return TextView(this).apply {

            text = conteudo

            textSize = 14f

            setTextColor(
                Color.rgb(190, 205, 220)
            )

            setPadding(
                0,
                dp(5),
                0,
                dp(5)
            )
        }
    }

    private fun dp(valor: Int): Int {

        return (
                valor * resources.displayMetrics.density
                ).toInt()
    }
}
