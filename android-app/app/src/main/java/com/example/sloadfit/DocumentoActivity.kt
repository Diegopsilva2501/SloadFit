package com.example.sloadfit

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DocumentoActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_documento)

        val txtTitulo = findViewById<TextView>(R.id.txtTituloDocumento)
        val txtConteudo = findViewById<TextView>(R.id.txtConteudoDocumento)
        val btnVoltar = findViewById<Button>(R.id.btnVoltarDocumento)

        val tipoDocumento = intent.getStringExtra("tipoDocumento")

        when (tipoDocumento) {

            "termos" -> {
                txtTitulo.text = "TERMOS DE SERVIÇO"
                txtConteudo.text = """
                    SLOADFIT - TERMOS DE SERVIÇO

                    1. APRESENTAÇÃO

                    O SLOADFIT é um aplicativo desenvolvido em contexto acadêmico, com a finalidade de oferecer recursos de cadastro, questionários, geração de treinos personalizados e acompanhamento de atividades.

                    2. GRATUIDADE

                    O aplicativo será disponibilizado gratuitamente durante a fase de testes, sem cobrança de mensalidade ou taxa de utilização.

                    3. CONDIÇÕES DE UTILIZAÇÃO

                    O participante deverá fornecer as informações necessárias para a criação e manutenção da conta.

                    Durante a fase inicial de testes, as informações relacionadas à saúde e às condições físicas deverão ser fictícias.

                    4. FAIXA ETÁRIA

                    O cadastro será permitido a partir dos 16 anos.

                    Participantes de 16 e 17 anos deverão apresentar autorização assinada por seu responsável legal.

                    5. LIMITAÇÕES

                    O SLOADFIT possui finalidade acadêmica e experimental.

                    Os treinos sugeridos não constituem diagnóstico, prescrição médica, tratamento fisioterapêutico ou orientação profissional de saúde.

                    O aplicativo não substitui a avaliação de profissionais habilitados.

                    6. DISPONIBILIDADE

                    O funcionamento depende da disponibilidade do computador responsável pelo projeto, do backend, do banco de dados e da conexão de rede.

                    7. EXCLUSÃO DA CONTA

                    O participante poderá solicitar a exclusão da conta pelo menu Minha Conta, quando essa funcionalidade estiver disponível.

                    A exclusão observará as hipóteses legais de conservação de informações.

                    8. ALTERAÇÕES

                    Estes termos poderão ser atualizados para acompanhar mudanças no aplicativo.

                    Responsável pelo projeto:
                    Diego Pereira da Silva

                    Contato:
                    diegopsilva2004@gmail.com
                """.trimIndent()
            }

            "privacidade" -> {
                txtTitulo.text = "AVISO DE PRIVACIDADE"
                txtConteudo.text = """
                    SLOADFIT - AVISO DE PRIVACIDADE

                    1. RESPONSÁVEL

                    O responsável individual pelo projeto SLOADFIT é Diego Pereira da Silva.

                    Contato:
                    diegopsilva2004@gmail.com

                    2. DADOS UTILIZADOS

                    Dados cadastrais:
                    - Nome;
                    - Data de nascimento;
                    - E-mail;
                    - Telefone;
                    - Senha armazenada por hash criptográfico.

                    Informações simuladas de saúde:
                    - Peso e altura;
                    - Limitações físicas;
                    - Histórico de fraturas;
                    - Informações sobre escoliose;
                    - Questões respiratórias.

                    Informações de utilização:
                    - Objetivos de treino;
                    - Dias disponíveis;
                    - Grupos musculares;
                    - Exercícios;
                    - Execuções e histórico.

                    3. FINALIDADES

                    As informações são utilizadas para administrar contas, registrar questionários, gerar treinos de demonstração e acompanhar atividades.

                    4. ARMAZENAMENTO

                    O backend Spring Boot e o banco MySQL serão executados no computador do responsável pelo projeto.

                    Não está prevista hospedagem externa ou armazenamento em nuvem nesta etapa.

                    5. ACESSO

                    O acesso administrativo ao computador e ao banco será restrito ao responsável pelo projeto.

                    Cada participante deverá utilizar sua própria conta.

                    6. SEGURANÇA

                    As senhas são armazenadas utilizando hash BCrypt.

                    O projeto deverá implementar e validar mecanismos adicionais de autenticação, autorização e proteção das comunicações antes de utilizar dados reais de saúde.

                    Nenhum sistema pode garantir segurança absoluta.

                    7. COMPARTILHAMENTO

                    Não está previsto o compartilhamento comercial dos dados dos participantes.

                    8. DIREITOS

                    O participante poderá solicitar acesso, correção e informações sobre o tratamento de seus dados, além de exercer os demais direitos previstos na LGPD.

                    9. RETENÇÃO E EXCLUSÃO

                    Os dados serão mantidos enquanto a conta estiver ativa e forem necessários às finalidades informadas.

                    Após a solicitação de exclusão, os dados serão eliminados, ressalvadas as hipóteses legais de conservação.

                    10. ADOLESCENTES

                    Participantes de 16 e 17 anos deverão apresentar autorização assinada por responsável legal.

                    O tratamento deverá observar o melhor interesse do adolescente.

                    Contato:
                    diegopsilva2004@gmail.com
                """.trimIndent()
            }

            else -> {
                txtTitulo.text = "DOCUMENTO NÃO ENCONTRADO"
                txtConteudo.text = "Não foi possível identificar o documento solicitado."
            }
        }

        btnVoltar.setOnClickListener {
            finish()
        }
    }
}
