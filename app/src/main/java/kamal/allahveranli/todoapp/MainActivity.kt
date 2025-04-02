package kamal.allahveranli.todoapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import kamal.allahveranli.presentation.screens.HomeScreen
import kamal.allahveranli.presentation.screens.HomeViewModel
import kamal.allahveranli.todoapp.ui.theme.TodoAppTheme
import org.koin.androidx.viewmodel.ext.android.viewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val viewmodel by viewModel<HomeViewModel>()

        setContent {
            TodoAppTheme {
                HomeScreen(
                    state = viewmodel.uiState.collectAsState().value,
                    onUiEvent = viewmodel::handleEvent
                )
            }
        }
    }
}