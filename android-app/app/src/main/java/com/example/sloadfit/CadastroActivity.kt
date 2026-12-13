
package com.example.sloadfit

import android.os.Bundle
import android.content.Intent
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import api.RetrofitClient
import api.UsuarioCadastroRequest
import kotlinx.coroutines.launch
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class CadastroActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_cadastro)

        // Campos do cadastro
        val edtNome = findViewById<EditText>(R.id.edtNome)
        val edtDn = findViewById<EditText>(R.id.edtDn)
        val edtEmail = findViewById<EditText>(R.id.edtEmail)
        val edtTel = findViewById<EditText>(R.id.edtTel)
        val edtSenha = findViewById<EditText>(R.id.edtSenha)
        val edtConfirmarSenha = findViewById<EditText>(R.id.edtConfirmarSenha)

        // Botões
        val btnVoltar = findViewById<Button>(R.id.btnVoltar)
        val btnCadastrar = findViewById<Button>(R.id.btnCadastrar)

        // Links dos documentos
        val txtAbrirTermos = findViewById<TextView>(R.id.txtAbrirTermos)
        val txtAbrirPrivacidade = findViewById<TextView>(R.id.txtAbrirPrivacidade)

        // Checkboxes dos aceites
        val chkTermos = findViewById<CheckBox>(R.id.chkTermos)
        val chkPrivacidade = findViewById<CheckBox>(R.id.chkPrivacidade)
        val chkDadosSaude = findViewById<CheckBox>(R.id.chkDadosSaude)

        // Voltar
        btnVoltar.setOnClickListener {
            finish()
        }

        // Abrir Termos de Serviço
        txtAbrirTermos.setOnClickListener {
            val intent = Intent(this, DocumentoActivity::class.java)
            intent.putExtra("tipoDocumento", "termos")
            startActivity(intent)
        }

        // Abrir Aviso de Privacidade
        txtAbrirPrivacidade.setOnClickListener {
            val intent = Intent(this, DocumentoActivity::class.java)
            intent.putExtra("tipoDocumento", "privacidade")
            startActivity(intent)
        }

        // Realizar cadastro
        btnCadastrar.setOnClickListener {

            // Verificar aceite dos Termos
            if (!chkTermos.isChecked) {
                Toast.makeText(
                    this,
                    "Você precisa aceitar os Termos de Serviço.",
                    Toast.LENGTH_LONG
                ).show()
                return@setOnClickListener
            }

            // Verificar leitura do Aviso de Privacidade
            if (!chkPrivacidade.isChecked) {
                Toast.makeText(
                    this,
                    "Você precisa confirmar a leitura do Aviso de Privacidade.",
                    Toast.LENGTH_LONG
                ).show()
                return@setOnClickListener
            }

            // Verificar consentimento para tratamento de dados de saúde
            if (!chkDadosSaude.isChecked) {
                Toast.makeText(
                    this,
                    "Você precisa autorizar o tratamento dos dados de saúde para continuar.",
                    Toast.LENGTH_LONG
                ).show()
                return@setOnClickListener
            }

            // Recuperar os dados preenchidos
            val nome = edtNome.text.toString().trim()
            val nascimento = edtDn.text.toString().trim()
            val email = edtEmail.text.toString().trim()
            val telefone = edtTel.text.toString().trim()
            val senha = edtSenha.text.toString()
            val confirmarSenha = edtConfirmarSenha.text.toString()

            // Verificar campos obrigatórios
            if (nome.isEmpty() || nascimento.isEmpty() ||
                email.isEmpty() || senha.isEmpty() ||
                confirmarSenha.isEmpty()
            ) {
                Toast.makeText(
                    this,
                    "Preencha todos os campos obrigatórios!",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            // Validar data de nascimento
            val formatoData = SimpleDateFormat(
                "dd/MM/yyyy",
                Locale.getDefault()
            )
            formatoData.isLenient = false

            val dataNascimento = try {
                formatoData.parse(nascimento)
            } catch (e: Exception) {
                null
            }

            val inicioHoje = Calendar.getInstance().apply {
                set(Calendar.HOUR_OF_DAY, 0)
                set(Calendar.MINUTE, 0)
                set(Calendar.SECOND, 0)
                set(Calendar.MILLISECOND, 0)
            }.time

            if (dataNascimento == null || !dataNascimento.before(inicioHoje)) {
                edtDn.error = "Digite uma data válida no passado"
                return@setOnClickListener
            }

            val dataParaApi = SimpleDateFormat(
                "yyyy-MM-dd",
                Locale.US
            ).format(dataNascimento)

            // Validar e-mail
            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                edtEmail.error = "Digite um e-mail válido"
                return@setOnClickListener
            }

            // Validar telefone
            val telefoneNumeros = telefone.filter { it.isDigit() }

            if (telefone.isNotEmpty() && telefoneNumeros.length !in 10..11) {
                edtTel.error = "Digite um telefone válido"
                return@setOnClickListener
            }

            // Validar senha
            val senhaValida = senha.matches(
                Regex("^(?=.*[A-Z])(?=.*[a-z])(?=.*[!@#$]).{8,}$")
            )

            if (!senhaValida) {
                edtSenha.error = "Senha fora dos requisitos"
                return@setOnClickListener
            }

            // Confirmar senha
            if (senha != confirmarSenha) {
                edtConfirmarSenha.error = "As senhas não coincidem"
                return@setOnClickListener
            }

            // Preparar dados para a API
            val dadosCadastro = UsuarioCadastroRequest(
                nome = nome,
                dataNascimento = dataParaApi,
                email = email,
                telefone = telefoneNumeros,
                senha = senha,
                aceitouTermos = chkTermos.isChecked,
                leuAvisoPrivacidade = chkPrivacidade.isChecked
            )

            btnCadastrar.isEnabled = false

            lifecycleScope.launch {
                try {
                    val resposta = RetrofitClient.api.cadastrarUsuario(dadosCadastro)

                    if (resposta.isSuccessful) {

                        Toast.makeText(
                            this@CadastroActivity,
                            "Cadastro realizado com sucesso!",
                            Toast.LENGTH_SHORT
                        ).show()

                        val intent = Intent(
                            this@CadastroActivity,
                            MainActivity::class.java
                        )

                        startActivity(intent)
                        finish()

                    } else {

                        val corpoErro = resposta.errorBody()?.string()

                        val mensagem = try {
                            JSONObject(corpoErro ?: "").optString(
                                "mensagem",
                                "Não foi possível realizar o cadastro."
                            )
                        } catch (e: Exception) {
                            "Não foi possível realizar o cadastro."
                        }

                        Toast.makeText(
                            this@CadastroActivity,
                            mensagem,
                            Toast.LENGTH_LONG
                        ).show()
                    }

                } catch (e: Exception) {

                    e.printStackTrace()

                    Toast.makeText(
                        this@CadastroActivity,
                        "Erro de conexão com o servidor.",
                        Toast.LENGTH_LONG
                    ).show()

                } finally {
                    btnCadastrar.isEnabled = true
                }
            }
        }
    }
}
