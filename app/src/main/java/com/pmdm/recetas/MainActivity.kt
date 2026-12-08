package com.pmdm.recetas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.pmdm.recetas.ui.features.receta.RecetaScreen
import com.pmdm.recetas.ui.features.receta.RecetasViewModel
import com.pmdm.recetas.ui.theme.RecetasTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val recetasViewModel: RecetasViewModel by viewModels()
        enableEdgeToEdge()
        setContent {
            RecetasTheme {
                RecetaScreen(
                    recetasViewModel.recetasUiState,
                    recetasViewModel::onRecetaEvent,
                    Modifier.fillMaxHeight()
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RecetaPreview() {

    val recetasViewModel: RecetasViewModel = viewModel()

    RecetasTheme {
        RecetaScreen(
            recetasViewModel.recetasUiState,
            recetasViewModel::onRecetaEvent,
            Modifier.fillMaxHeight()
        )
    }
}