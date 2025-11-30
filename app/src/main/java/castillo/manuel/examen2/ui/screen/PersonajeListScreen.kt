package castillo.manuel.examen2.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import castillo.manuel.examen2.model.Character
import castillo.manuel.examen2.viewmodel.CharacterViewModel
import kotlinx.coroutines.flow.distinctUntilChanged

@Composable
fun CharacterListScreen(viewModel: CharacterViewModel = viewModel(), onCharacterClick: (Character) -> Unit) {
    val characters by viewModel.characters.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    var searchQuery by remember { mutableStateOf("") }

    val filteredCharacters = if (searchQuery.isEmpty()) {
        characters
    } else {
        characters.filter { it.name.contains(searchQuery, ignoreCase = true) }
    }

    val listState = rememberLazyListState()

    LaunchedEffect(Unit) {
        viewModel.loadCharacters()
    }

    Column(modifier = Modifier.fillMaxSize()) {
        TextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = { Text("Buscar personaje") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
        )

        LazyColumn(
            state = listState,
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(filteredCharacters) { character ->
                CharacterItem(character) { onCharacterClick(character) }
            }

            if (isLoading) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }
            }
        }
    }

    LaunchedEffect(listState) {
        snapshotFlow {
            listState.firstVisibleItemIndex + listState.layoutInfo.visibleItemsInfo.size
        }
            .distinctUntilChanged()
            .collect { lastVisible ->
                if (lastVisible >= characters.size && !isLoading) {
                    viewModel.loadCharacters()
                }
            }
    }
}
