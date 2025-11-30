package castillo.manuel.examen2.repository

import castillo.manuel.examen2.data.RickAndMortyService

class CharacterRepository {
    suspend fun getCharacters(page: Int) = RickAndMortyService.api.getCharacters(page)
}
