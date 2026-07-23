package com.riverside.clinic.sdui.nav

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.riverside.clinic.sdui.components.SduiScreen
import com.riverside.clinic.sdui.designsystem.RiversideTokens
import com.riverside.clinic.sdui.engine.SduiScreenViewModel
import com.riverside.clinic.sdui.engine.UiState
import com.riverside.clinic.sdui.schema.Action

/**
 * The generic "load route → render payload" glue every tab shares (no per-feature composable) —
 * `hiltViewModel()` scopes a fresh [SduiScreenViewModel] to this destination's own nav back-stack
 * entry, so all 4 tabs get independent state for free.
 */
@Composable
fun SduiTabScreen(
    route: String,
    dispatch: (Action) -> Unit,
    viewModel: SduiScreenViewModel = hiltViewModel(),
) {
    LaunchedEffect(route) { viewModel.load(route) }
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    // `refresh` is intercepted here (this tab knows its own route + ViewModel); everything else
    // is forwarded to the shell's dispatcher (navigate / reschedule / cancel / joinCall / noop).
    val localDispatch: (Action) -> Unit = remember(route, dispatch, viewModel) {
        { action ->
            if (action is Action.Refresh) viewModel.refresh(route) else dispatch(action)
        }
    }

    when (val current = state) {
        is UiState.Loading -> LoadingState()
        is UiState.Content -> SduiScreen(screen = current.screen, dispatch = localDispatch)
        is UiState.Error -> ErrorState(message = current.message, onRetry = { viewModel.load(route) })
    }
}

@Composable
private fun LoadingState() {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        CircularProgressIndicator(color = RiversideTokens.color("color.primary"))
    }
}

@Composable
private fun ErrorState(message: String, onRetry: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(RiversideTokens.spacing("spacing.lg")),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Text(
            text = "Something went wrong",
            style = RiversideTokens.textStyle("type.headingSm"),
            color = RiversideTokens.color("color.textPrimary"),
        )
        Text(
            text = message,
            style = RiversideTokens.textStyle("type.bodySm"),
            color = RiversideTokens.color("color.textSecondary"),
        )
        Button(onClick = onRetry) {
            Text("Retry")
        }
    }
}
