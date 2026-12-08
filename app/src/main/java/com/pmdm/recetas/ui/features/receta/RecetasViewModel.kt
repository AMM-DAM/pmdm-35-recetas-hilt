package com.pmdm.recetas.ui.features.receta

import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.runtime.toMutableStateList
import androidx.lifecycle.ViewModel
import com.pmdm.recetas.data.RecetaRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class RecetasViewModel @Inject constructor(
    private val recetaRepository: RecetaRepository
) : ViewModel() {
    val recetasUiState: SnapshotStateList<RecetaUiState>
        = recetaRepository.get().map { it.toRecetaUiState() }.toMutableStateList()

    fun onLiked(page: Int) {
        val recetaUiState = recetasUiState[page]
        recetasUiState[page] = recetaUiState.copy(
            liked = !recetaUiState.liked,
            likes = recetaUiState.likes + if (recetaUiState.liked) -1 else 1
        )
    }

    fun onRemoteLiked() {
        /*
        recetaUiState = recetaUiState.copy(
            likes = recetaUiState.likes + 1
        )
        */
    }

    fun onRecetaEvent(evento: RecetaEvent) {
        when (evento) {
            is RecetaEvent.OnLiked -> onLiked(evento.page)
            RecetaEvent.OnRemoteLiked -> onRemoteLiked()
        }
    }
}