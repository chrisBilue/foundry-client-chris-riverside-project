package com.riverside.clinic.sdui.engine

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.riverside.clinic.sdui.transport.ScreenService
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * The generic "load route → render payload" glue every tab shares (no per-feature ViewModel).
 * Scoped per nav back-stack entry by `hiltViewModel()` inside each destination composable, so each
 * of the 4 tabs gets its own instance/state automatically — [load] just needs telling which route.
 */
@HiltViewModel
class SduiScreenViewModel @Inject constructor(
    private val screenService: ScreenService,
) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState>(UiState.Loading)
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()

    private var loadedRoute: String? = null

    /** Idempotent per route — safe to call from `LaunchedEffect(route)` on every recomposition. */
    fun load(route: String) {
        if (loadedRoute == route && _uiState.value !is UiState.Error) return
        loadedRoute = route
        fetch(route)
    }

    fun refresh(route: String) {
        fetch(route)
    }

    private fun fetch(route: String) {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            screenService.screen(route).fold(
                onSuccess = { _uiState.value = UiState.Content(it) },
                onFailure = { _uiState.value = UiState.Error(it.message ?: "Failed to load \"$route\"") },
            )
        }
    }
}
