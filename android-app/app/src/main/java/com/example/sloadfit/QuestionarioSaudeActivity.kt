
package com.example.sloadfit

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class QuestionarioSaudeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_questionario_saude)

        // Recebendo o ID do usuário autenticado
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

        val edtOutraCondicao = findViewById<EditText>(
            R.id.edtOutraCondicao
        )

        val btnVoltar = findViewById<Button>(R.id.btnVoltar)

        btnVoltar.setOnClickListener {
            finish()
        }

        // Identificando os grupos de respostas
        val rgDiabetes = findViewById<RadioGroup>(R.id.rgDiabetes)
        val rgPressao = findViewById<RadioGroup>(R.id.rgPressao)
        val rgRespiracao = findViewById<RadioGroup>(R.id.rgRespiracao)
        val rgOutraCondicao = findViewById<RadioGroup>(R.id.rgOutraCondicao)

        // Identificando o botão continuar
        val btnContinuar = findViewById<Button>(R.id.btnContinuarSaude)

        // Mostrar ou esconder campo de outra condição
        rgOutraCondicao.setOnCheckedChangeListener { _, checkedId ->
            if (checkedId == R.id.rbOutraCondicaoSim) {
                edtOutraCondicao.visibility = View.VISIBLE
            } else {
                edtOutraCondicao.visibility = View.GONE
                edtOutraCondicao.text.clear()
            }
        }

        btnContinuar.setOnClickListener {

            // Verificando se todas as perguntas foram respondidas
            if (
                rgDiabetes.checkedRadioButtonId == -1 ||
                rgPressao.checkedRadioButtonId == -1 ||
                rgRespiracao.checkedRadioButtonId == -1 ||
                rgOutraCondicao.checkedRadioButtonId == -1
            ) {
                Toast.makeText(
                    this,
                    "Responda todas as perguntas para continuar!",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            // Capturando as respostas
            val diabetes = findViewById<RadioButton>(
                rgDiabetes.checkedRadioButtonId
            ).text.toString()

            val pressao = findViewById<RadioButton>(
                rgPressao.checkedRadioButtonId
            ).text.toString()

            val respiracao = findViewById<RadioButton>(
                rgRespiracao.checkedRadioButtonId
            ).text.toString()

            val outraCondicao = findViewById<RadioButton>(
                rgOutraCondicao.checkedRadioButtonId
            ).text.toString()

            // Capturando a descrição
            val descricaoOutraCondicao =
                edtOutraCondicao.text.toString().trim()

            // Validando a descrição quando a resposta for Sim
            if (
                outraCondicao == "Sim" &&
                descricaoOutraCondicao.isBlank()
            ) {
                edtOutraCondicao.error =
                    "Informe a condição de saúde"

                edtOutraCondicao.requestFocus()

                return@setOnClickListener
            }

            // Preparando os dados para a próxima tela
            val intent = Intent(
                this,
                HistoricoFisicoActivity::class.java
            )

            // Encaminhando o ID do usuário
            intent.putExtra("idUsuario", idUsuario)

            // Encaminhando as respostas do questionário
            intent.putExtra("diabetes", diabetes)
            intent.putExtra("pressao", pressao)
            intent.putExtra("respiracao", respiracao)
            intent.putExtra("outraCondicao", outraCondicao)

            intent.putExtra(
                "descricaoOutraCondicao",
                descricaoOutraCondicao
            )

            startActivity(intent)
        }
    }
}
