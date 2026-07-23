package com.riverside.clinic.sdui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.riverside.clinic.sdui.designsystem.RiversideTokens
import com.riverside.clinic.sdui.schema.Action
import com.riverside.clinic.sdui.schema.Header
import com.riverside.clinic.sdui.schema.Screen
import com.riverside.clinic.sdui.schema.Section

/**
 * The top-level SDUI entry point: Screen → Section → Component (§4). The root body is always a
 * scrollable vertical container (every screen must scroll — a clipped, non-scrolling screen is a
 * defect). A `pinned` header stays fixed above the scroll area; a non-pinned header is just the
 * first thing inside it.
 */
@Composable
fun SduiScreen(
    screen: Screen,
    dispatch: (Action) -> Unit,
    modifier: Modifier = Modifier,
) {
    val backgroundColor = RiversideTokens.color(screen.background)
    val contentPadding = RiversideTokens.spacing(screen.contentPadding)
    val header = screen.header
    val headerIsPinned = header != null && header.pinned

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(backgroundColor),
    ) {
        if (header != null && header.pinned) {
            HeaderView(
                header = header,
                dispatch = dispatch,
                modifier = Modifier
                    .fillMaxWidth()
                    .background(backgroundColor)
                    .padding(
                        horizontal = contentPadding,
                        vertical = RiversideTokens.spacing("spacing.sm"),
                    ),
            )
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = contentPadding),
            verticalArrangement = Arrangement.spacedBy(RiversideTokens.spacing("spacing.md")),
        ) {
            Spacer(
                modifier = Modifier.height(
                    if (headerIsPinned) RiversideTokens.spacing("spacing.sm") else contentPadding,
                ),
            )

            if (header != null && !header.pinned) {
                HeaderView(header = header, dispatch = dispatch)
            }

            screen.sections.forEach { section ->
                SectionView(section = section, dispatch = dispatch)
            }

            Spacer(modifier = Modifier.height(contentPadding))
        }
    }
}

/** A vertical stack (e.g. a small greeting above a big title heading) — see `catalogue.md`. */
@Composable
private fun HeaderView(
    header: Header,
    dispatch: (Action) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(RiversideTokens.spacing("spacing.xs")),
    ) {
        header.components.forEach { component ->
            ComponentView(component = component, dispatch = dispatch)
        }
    }
}

@Composable
private fun SectionView(
    section: Section,
    dispatch: (Action) -> Unit,
) {
    val spacing = RiversideTokens.spacing(section.spacing)
    Column(verticalArrangement = Arrangement.spacedBy(spacing)) {
        section.components.forEach { component ->
            ComponentView(component = component, dispatch = dispatch)
        }
    }
}
