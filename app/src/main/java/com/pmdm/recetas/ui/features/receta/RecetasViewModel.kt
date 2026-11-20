package com.pmdm.recetas.ui.features.receta

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.runtime.toMutableStateList
import androidx.lifecycle.ViewModel
import com.pmdm.recetas.data.RecetaRepository

class RecetasViewModel : ViewModel() {
    private val recetaRepository = RecetaRepository()
    val recetasUiState: SnapshotStateList<RecetaUiState>
        = recetaRepository.get().map { it.toRecetaUiState() }.toMutableStateList()
    var actualRecetaIndex: Int = 0

    var recetaUiState: RecetaUiState
        get() {
            return recetasUiState[actualRecetaIndex]
        }
        set(value) {
            recetasUiState[actualRecetaIndex] = value
        }

    fun onLiked() {
        recetaUiState = recetaUiState.copy(
            liked = !recetaUiState.liked,
            likes = recetaUiState.likes + if (recetaUiState.liked) -1 else 1
        )
    }

    fun onRemoteLiked() {
        recetaUiState = recetaUiState.copy(
            likes = recetaUiState.likes + 1
        )
    }

    fun onRecetaEvent(evento: RecetaEvent) {
        when (evento) {
            RecetaEvent.OnLiked -> onLiked()
            RecetaEvent.OnRemoteLiked -> onRemoteLiked()
        }
    }
}