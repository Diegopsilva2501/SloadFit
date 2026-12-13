
package com.example.sloadfit

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ObjetivoActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_objetivo)

        // Recebendo o ID do usuário
        val idUsuario = intent.getIntExtra("idUsuario", -1)

        // Recebendo a quantidade de dias escolhida
        val diasTreino = intent.getIntExtra("dias_treino", -1)

        // Verificando os dados recebidos
        if (idUsuario == -1 || diasTreino == -1) {
            Toast.makeText(
                this,
                "Não foi possível carregar os dados do questionário.",
                Toast.LENGTH_LONG
            ).show()

            finish()
            return
        }

        // Identificando os botões
        val btnEmagrecimento = findViewById<Button>(R.id.btnEmagrecimento)
        val btnHipertrofia = findViewById<Button>(R.id.btnHipertrofia)
        val btnResistencia = findViewById<Button>(R.id.btnResistencia)
        val btnVoltar = findViewById<Button>(R.id.btnVoltar)

        // Função para abrir a tela de resumo
        fun abrirResumo(idObjetivo: Int, nomeObjetivo: String) {

            val intent = Intent(
                this,
                ResumoQuestionarioActivity::class.java
            )

            // Encaminhando os dados principais
            intent.putExtra("idUsuario", idUsuario)
            intent.putExtra("dias_treino", diasTreino)
            intent.putExtra("id_objetivo", idObjetivo)
            intent.putExtra("nome_objetivo", nomeObjetivo)

            // Encaminhando as respostas da etapa 1
            intent.putExtra("diabetes", getResposta("diabetes"))
            intent.putExtra("pressao", getResposta("pressao"))
            intent.putExtra("respiracao", getResposta("respiracao"))
            intent.putExtra("outraCondicao", getResposta("outraCondicao"))
            intent.putExtra(
                "descricaoOutraCondicao",
                getResposta("descricaoOutraCondicao")
            )

            // Encaminhando as respostas da etapa 2
            intent.putExtra("fratura", getResposta("fratura"))
            intent.putExtra("escoliose", getResposta("escoliose"))
            intent.putExtra("lesao", getResposta("lesao"))
            intent.putExtra("dores", getResposta("dores"))

            // Encaminhando as respostas da etapa 3
            intent.putExtra("deficiencia", getResposta("deficiencia"))
            intent.putExtra("mobilidade", getResposta("mobilidade"))
            intent.putExtra("restricao", getResposta("restricao"))
            intent.putExtra("outraLimitacao", getResposta("outraLimitacao"))

            startActivity(intent)
        }

        // Objetivo: Emagrecimento (ID 3)
        btnEmagrecimento.setOnClickListener {
            abrirResumo(3, "Emagrecimento")
        }

        // Objetivo: Hipertrofia (ID 1)
        btnHipertrofia.setOnClickListener {
            abrirResumo(1, "Hipertrofia")
        }

        // Objetivo: Resistência (ID 2)
        btnResistencia.setOnClickListener {
            abrirResumo(2, "Resistência")
        }

        btnVoltar.setOnClickListener {
            finish()
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->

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

    // Recupera uma resposta recebida da tela anterior
    private fun getResposta(chave: String): String? {
        return intent.getStringExtra(chave)
    }
}
