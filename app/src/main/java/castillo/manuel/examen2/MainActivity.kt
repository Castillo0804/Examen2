package castillo.manuel.examen2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import castillo.manuel.examen2.model.Character
import castillo.manuel.examen2.ui.screen.CharacterDetailScreen
import castillo.manuel.examen2.ui.screen.CharacterListScreen
import castillo.manuel.examen2.viewmodel.CharacterViewModel
import com.google.gson.Gson
import java.net.URLEncoder
import java.net.URLDecoder
import java.nio.charset.StandardCharsets

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val viewModel: CharacterViewModel = viewModel()
            val navController = rememberNavController()
            NavHost(navController = navController, startDestination = "characterList") {
                composable("characterList") {
                    CharacterListScreen(viewModel) { character ->
                        val characterJson = URLEncoder.encode(
                            Gson().toJson(character),
                            StandardCharsets.UTF_8.toString()
                        )
                        navController.navigate("characterDetail/$characterJson")
                    }
                }
                composable(
                    "characterDetail/{characterJson}",
                    arguments = listOf(navArgument("characterJson") { type = NavType.StringType })
                ) { backStackEntry ->
                    val json = backStackEntry.arguments?.getString("characterJson")
                    val character = Gson().fromJson(
                        URLDecoder.decode(json, StandardCharsets.UTF_8.toString()),
                        Character::class.java
                    )
                    CharacterDetailScreen(character, navController)
                }
            }
        }
    }
}
