package castillo.manuel.examen2.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import castillo.manuel.examen2.model.Character

@Composable
fun CharacterItem(character: Character, onClick: () -> Unit) {

    val cardColor = when (character.status) {
        "Alive" -> Color(0xFFA5D6A7)
        "Dead" -> Color(0xFFEF9A9A)
        else -> Color(0xFF90CAF9)
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = cardColor),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(8.dp)
    ) {
        Row(modifier = Modifier.padding(16.dp), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Image(
                painter = rememberAsyncImagePainter(character.image),
                contentDescription = character.name,
                modifier = Modifier.size(80.dp)
            )
            Column(modifier = Modifier.fillMaxWidth()) {
                Text(character.name, style = MaterialTheme.typography.titleMedium, color = Color.Black)
                Text(character.species, style = MaterialTheme.typography.bodyMedium, color = Color.DarkGray)
                Text(
                    character.status,
                    style = MaterialTheme.typography.bodyMedium,
                    color = if (character.status == "Alive") Color(0xFF2E7D32) else if (character.status == "Dead") Color(0xFFC62828) else Color(0xFF1565C0)
                )
            }
        }
    }
}
