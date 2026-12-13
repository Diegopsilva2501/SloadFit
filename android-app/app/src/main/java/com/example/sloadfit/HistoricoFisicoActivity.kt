
package com.example.sloadfit

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class HistoricoFisicoActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_historico_fisico)

        // Recebendo o ID do usuário
        val idUsuario = intent.getIntExtra("idUsuario", -1)

        if (idUsuario == -1) {
            Toast.makeText(
                this,
                "Não foi possível identificar o usuário.",
                Toast.LENGTH_LONG
            ).show()

            finish()
            return
        }

        // Recebendo as respostas da primeira etapa (saúde)
        val diabetes = intent.getStringExtra("diabetes")
        val pressao = intent.getStringExtra("pressao")
        val respiracao = intent.getStringExtra("respiracao")
        val outraCondicao = intent.getStringExtra("outraCondicao")
        val descricaoOutraCondicao =
            intent.getStringExtra("descricaoOutraCondicao")

        val btnVoltar = findViewById<Button>(R.id.btnVoltar)

        btnVoltar.setOnClickListener {
            finish()
        }

        // Identificando os grupos de respostas
        val rgFratura = findViewById<RadioGroup>(R.id.rgFratura)
        val rgEscoliose = findViewById<RadioGroup>(R.id.rgEscoliose)
        val rgLesao = findViewById<RadioGroup>(R.id.rgLesao)
        val rgDores = findViewById<RadioGroup>(R.id.rgDores)

        val btnContinuar =
            findViewById<Button>(R.id.btnContinuarHistorico)

        btnContinuar.setOnClickListener {

            // Verificando se todas as perguntas foram respondidas
            if (
                rgFratura.checkedRadioButtonId == -1 ||
                rgEscoliose.checkedRadioButtonId == -1 ||
                rgLesao.checkedRadioButtonId == -1 ||
                rgDores.checkedRadioButtonId == -1
            ) {
                Toast.makeText(
                    this,
                    "Responda todas as perguntas para continuar!",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            // Capturando as respostas do histórico físico
            val fratura = findViewById<RadioButton>(
                rgFratura.checkedRadioButtonId
            ).text.toString()

            val escoliose = findViewById<RadioButton>(
                rgEscoliose.checkedRadioButtonId
            ).text.toString()

            val lesao = findViewById<RadioButton>(
                rgLesao.checkedRadioButtonId
            ).text.toString()

            val dores = findViewById<RadioButton>(
                rgDores.checkedRadioButtonId
            ).text.toString()

            // Abrindo a terceira etapa
            val intent = Intent(
                this,
                LimitacoesFisicasActivity::class.java
            )

            // Encaminhando o ID do usuário
            intent.putExtra("idUsuario", idUsuario)

            // Encaminhando as respostas da primeira etapa
            intent.putExtra("diabetes", diabetes)
            intent.putExtra("pressao", pressao)
            intent.putExtra("respiracao", respiracao)
            intent.putExtra("outraCondicao", outraCondicao)
            intent.putExtra(
                "descricaoOutraCondicao",
                descricaoOutraCondicao
            )

            // Encaminhando as respostas da segunda etapa
            intent.putExtra("fratura", fratura)
            intent.putExtra("escoliose", escoliose)
            intent.putExtra("lesao", lesao)
            intent.putExtra("dores", dores)

            startActivity(intent)
        }
    }
}
