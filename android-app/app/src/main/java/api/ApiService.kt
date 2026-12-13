
package api

import com.example.sloadfit.ProgressoTreinoResponse
import com.example.sloadfit.HistoricoTreinoResponse

import okhttp3.ResponseBody

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.HTTP
import retrofit2.http.Path

interface ApiService {

    // Cadastro de usuário
    @POST("api/usuarios/cadastro")
    suspend fun cadastrarUsuario(
        @Body dados: UsuarioCadastroRequest
    ): Response<UsuarioResponse>

    // Login de usuário
    @POST("api/usuarios/login")
    suspend fun loginUsuario(
        @Body dados: UsuarioLoginRequest
    ): Response<UsuarioLoginResponse>

    // Consultar dados cadastrais da Minha Conta
    @GET("api/usuarios/{idUsuario}")
    suspend fun consultarMinhaConta(
        @Path("idUsuario") idUsuario: Int
    ): Response<MinhaContaResponse>

    // Atualizar dados cadastrais da Minha Conta
    @PUT("api/usuarios/{idUsuario}")
    suspend fun atualizarDadosUsuario(
        @Path("idUsuario") idUsuario: Int,
        @Body dados: UsuarioAtualizacaoRequest
    ): Response<MinhaContaResponse>

    // Alterar senha do usuário
    @PUT("api/usuarios/{idUsuario}/senha")
    suspend fun alterarSenha(
        @Path("idUsuario") idUsuario: Int,
        @Body dados: UsuarioAlteracaoSenhaRequest
    ): Response<ResponseBody>

    // Excluir conta permanentemente
    @HTTP(
        method = "DELETE",
        path = "api/usuarios/{idUsuario}",
        hasBody = true
    )
    suspend fun excluirConta(
        @Path("idUsuario") idUsuario: Int,
        @Body dados: ExcluirContaRequest
    ): Response<ResponseBody>

    // Salvar questionário completo
    @POST("api/questionario/completo")
    suspend fun salvarQuestionarioCompleto(
        @Body dados: QuestionarioCompletoRequest
    ): Response<ResponseBody>

    // Gerar treino
    @POST("api/treinos/gerar/{idUsuario}")
    suspend fun gerarTreino(
        @Path("idUsuario") idUsuario: Int
    ): Response<TreinoGeradoResponse>

    // Consultar treinos do usuário
    @GET("api/treinos/usuario/{idUsuario}")
    suspend fun consultarTreinos(
        @Path("idUsuario") idUsuario: Int
    ): Response<TreinoGeradoResponse>

    // ==========================================
    // EXECUÇÃO DOS TREINOS
    // ==========================================

    // Iniciar a execução de um treino
    @POST("api/execucoes/usuario/{idUsuario}/treino/{idTreino}")
    suspend fun iniciarTreino(
        @Path("idUsuario") idUsuario: Int,
        @Path("idTreino") idTreino: Int
    ): Response<ExecucaoDetalhadaResponse>

    // Consultar progresso dos treinos do usuário
    @GET("api/execucoes/usuario/{idUsuario}/progresso")
    suspend fun consultarProgressoUsuario(
        @Path("idUsuario") idUsuario: Int
    ): Response<List<ProgressoTreinoResponse>>

    // Consultar histórico de execuções do usuário
    @GET("api/execucoes/usuario/{idUsuario}/historico")
    suspend fun consultarHistoricoUsuario(
        @Path("idUsuario") idUsuario: Int
    ): Response<List<HistoricoTreinoResponse>>

    // Marcar um exercício como concluído
    @PUT("api/execucoes/{idExecucao}/exercicios/{idTreinoExercicio}/concluir")
    suspend fun concluirExercicio(
        @Path("idExecucao") idExecucao: Int,
        @Path("idTreinoExercicio") idTreinoExercicio: Int
    ): Response<ExecucaoExercicioResponse>

    // Desmarcar um exercício
    @PUT("api/execucoes/{idExecucao}/exercicios/{idTreinoExercicio}/desmarcar")
    suspend fun desmarcarExercicio(
        @Path("idExecucao") idExecucao: Int,
        @Path("idTreinoExercicio") idTreinoExercicio: Int
    ): Response<ExecucaoExercicioResponse>

    // Finalizar a execução do treino
    @PUT("api/execucoes/{idExecucao}/finalizar")
    suspend fun finalizarTreino(
        @Path("idExecucao") idExecucao: Int
    ): Response<ExecucaoTreinoResponse>

    // Consultar os detalhes de uma execução
    @GET("api/execucoes/{idExecucao}")
    suspend fun consultarExecucao(
        @Path("idExecucao") idExecucao: Int
    ): Response<ExecucaoDetalhadaResponse>

    // ==========================================
    // RECUPERAÇÃO DE SENHA
    // ==========================================

    // Solicitar código de recuperação por e-mail
    @POST("api/usuarios/recuperar-senha")
    suspend fun solicitarRecuperacaoSenha(
        @Body dados: RecuperacaoSenhaRequest
    ): Response<ResponseBody>

    // Redefinir senha usando o código recebido
    @POST("api/usuarios/redefinir-senha")
    suspend fun redefinirSenha(
        @Body dados: RedefinicaoSenhaRequest
    ): Response<ResponseBody>
}
