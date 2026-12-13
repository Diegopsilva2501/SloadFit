
package com.example.sloadfit

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LimitacoesFisicasActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_limitacoes_fisicas)

        // Recebendo o ID do usuário
        val idUsuario = intent.getIntExtra("idUsuario", -1)

        // Verificando se o ID foi recebido corretamente
        if (idUsuario == -1) {
            Toast.makeText(
                this,
                "Não foi possível identificar o usuário.",
                Toast.LENGTH_LONG
            ).show()

            finish()
            return
        }

        // Recebendo as respostas da etapa 1 - Saúde
        val diabetes = intent.getStringExtra("diabetes")
        val pressao = intent.getStringExtra("pressao")
        val respiracao = intent.getStringExtra("respiracao")
        val outraCondicao = intent.getStringExtra("outraCondicao")
        val descricaoOutraCondicao =
            intent.getStringExtra("descricaoOutraCondicao")

        // Recebendo as respostas da etapa 2 - Histórico físico
        val fratura = intent.getStringExtra("fratura")
        val escoliose = intent.getStringExtra("escoliose")
        val lesao = intent.getStringExtra("lesao")
        val dores = intent.getStringExtra("dores")

        val btnVoltar = findViewById<Button>(R.id.btnVoltar)

        btnVoltar.setOnClickListener {
            finish()
        }

        // Identificando os grupos de respostas
        val rgDeficiencia = findViewById<RadioGroup>(R.id.rgDeficiencia)
        val rgMobilidade = findViewById<RadioGroup>(R.id.rgMobilidade)
        val rgRestricao = findViewById<RadioGroup>(R.id.rgRestricao)

        // Identificando o campo de observações
        val edtOutraLimitacao =
            findViewById<EditText>(R.id.edtOutraLimitacao)

        // Identificando o botão finalizar
        val btnFinalizar =
            findViewById<Button>(R.id.btnFinalizarQuestionario)

        btnFinalizar.setOnClickListener {

            // Verificando se todas as perguntas foram respondidas
            if (
                rgDeficiencia.checkedRadioButtonId == -1 ||
                rgMobilidade.checkedRadioButtonId == -1 ||
                rgRestricao.checkedRadioButtonId == -1
            ) {
                Toast.makeText(
                    this,
                    "Responda todas as perguntas para continuar!",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            // Capturando as respostas
            val deficiencia = findViewById<RadioButton>(
                rgDeficiencia.checkedRadioButtonId
            ).text.toString()

            val mobilidade = findViewById<RadioButton>(
                rgMobilidade.checkedRadioButtonId
            ).text.toString()

            val restricao = findViewById<RadioButton>(
                rgRestricao.checkedRadioButtonId
            ).text.toString()

            val outraLimitacao =
                edtOutraLimitacao.text.toString().trim()

            // Exibindo confirmação
            Toast.makeText(
                this,
                "Questionário preenchido com sucesso!",
                Toast.LENGTH_LONG
            ).show()

            // Preparando os dados para a próxima tela
            val intent = Intent(
                this,
                DiasTreinoActivity::class.java
            )

            // Encaminhando o ID do usuário
            intent.putExtra("idUsuario", idUsuario)

            // Encaminhando as respostas da etapa 1
            intent.putExtra("diabetes", diabetes)
            intent.putExtra("pressao", pressao)
            intent.putExtra("respiracao", respiracao)
            intent.putExtra("outraCondicao", outraCondicao)
            intent.putExtra(
                "descricaoOutraCondicao",
                descricaoOutraCondicao
            )

            // Encaminhando as respostas da etapa 2
            intent.putExtra("fratura", fratura)
            intent.putExtra("escoliose", escoliose)
            intent.putExtra("lesao", lesao)
            intent.putExtra("dores", dores)

            // Encaminhando as respostas da etapa 3
            intent.putExtra("deficiencia", deficiencia)
            intent.putExtra("mobilidade", mobilidade)
            intent.putExtra("restricao", restricao)
            intent.putExtra("outraLimitacao", outraLimitacao)

            startActivity(intent)
        }
    }
}
