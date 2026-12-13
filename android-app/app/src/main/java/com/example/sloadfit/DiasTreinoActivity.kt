
package com.example.sloadfit

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.activity.enableEdgeToEdge
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class DiasTreinoActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_dias_treino)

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

        // Recebendo as respostas da etapa 3 - Limitações físicas
        val deficiencia = intent.getStringExtra("deficiencia")
        val mobilidade = intent.getStringExtra("mobilidade")
        val restricao = intent.getStringExtra("restricao")
        val outraLimitacao = intent.getStringExtra("outraLimitacao")

        val btnDoisDias = findViewById<Button>(R.id.btnDoisDias)
        val btnTresDias = findViewById<Button>(R.id.btnTresDias)
        val btnQuatroDias = findViewById<Button>(R.id.btnQuatroDias)
        val btnCincoDias = findViewById<Button>(R.id.btnCincoDias)
        val btnVoltar = findViewById<Button>(R.id.btnVoltar)

        // Abrindo a tela de objetivo
        fun abrirObjetivo(dias: Int) {

            val intent = Intent(
                this,
                ObjetivoActivity::class.java
            )

            // Encaminhando o ID do usuário
            intent.putExtra("idUsuario", idUsuario)

            // Encaminhando a quantidade de dias escolhida
            intent.putExtra("dias_treino", dias)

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

        btnDoisDias.setOnClickListener {
            abrirObjetivo(2)
        }

        btnTresDias.setOnClickListener {
            abrirObjetivo(3)
        }

        btnQuatroDias.setOnClickListener {
            abrirObjetivo(4)
        }

        btnCincoDias.setOnClickListener {
            abrirObjetivo(5)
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
}
