package castillo.manuel.examen2.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import castillo.manuel.examen2.model.Character
import castillo.manuel.examen2.repository.CharacterRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CharacterViewModel : ViewModel() {

    private val repository = CharacterRepository()

    private val _characters = MutableStateFlow<List<Character>>(emptyList())
    val characters: StateFlow<List<Character>> = _characters

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private var currentPage = 1
    private var isLastPage = false

    fun loadCharacters() {
        if (_isLoading.value || isLastPage) return
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val response = repository.getCharacters(currentPage)
                if (response.isSuccessful) {
                    val newCharacters = response.body()?.results ?: emptyList()
                    if (newCharacters.isEmpty()) isLastPage = true
                    else {
                        _characters.value = _characters.value + newCharacters
                        currentPage++
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
            _isLoading.value = false
        }
    }
}
