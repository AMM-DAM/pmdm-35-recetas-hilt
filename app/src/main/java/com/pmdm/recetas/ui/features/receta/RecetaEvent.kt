package com.pmdm.recetas.ui.features.receta

sealed interface RecetaEvent {
    data class OnLiked(val page: Int) : RecetaEvent
    data object OnRemoteLiked : RecetaEvent
}