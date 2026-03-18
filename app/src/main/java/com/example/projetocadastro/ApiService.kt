import retrofit2.http.*
import retrofit2.Response
import com.example.projetocadastro.Usuario

interface ApiService {
    @GET("usuarios")
    suspend fun fetchUsuarios(): Response<List<Usuario>>

    @POST("usuarios")
    suspend fun addUsuario(@Body usuario: Usuario): Response<Usuario>

    @DELETE("usuarios/{id}")
    suspend fun deleteUsuario(@Path("id") id: String): Response<Unit>

    @PUT("usuarios/{id}")
    suspend fun updateUsuario(@Path("id") id: String, @Body usuario: Usuario): Response<Usuario>
}

