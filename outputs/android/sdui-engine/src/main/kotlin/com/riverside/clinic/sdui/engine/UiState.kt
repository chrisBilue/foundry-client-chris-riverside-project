package com.riverside.clinic.sdui.engine

import com.riverside.clinic.sdui.schema.Screen

/** Engine-level load state for one route — not part of the wire contract. */
sealed interface UiState {
    data object Loading : UiState
    data class Content(val screen: Screen) : UiState
    data class Error(val message: String) : UiState
}
