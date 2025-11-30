package castillo.manuel.examen2.data

import castillo.manuel.examen2.model.CharacterResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface RickAndMortyApi {
    @GET("character")
    suspend fun getCharacters(@Query("page") page: Int): Response<CharacterResponse>
}

object RickAndMortyService {
    val api: RickAndMortyApi by lazy { RetrofitInstance.retrofit.create(RickAndMortyApi::class.java) }
}
