package com.riverside.clinic.sdui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.riverside.clinic.sdui.designsystem.RiversideTokens
import com.riverside.clinic.sdui.schema.Action
import com.riverside.clinic.sdui.schema.Component

/**
 * Switching tabs is local UI state (like an accordion), never a dispatched Action — the fixture
 * carries every tab's content, the renderer just decides which one is visible right now.
 * `sticky` (pinning the tab strip while only content scrolls) is declared in the contract for
 * forward-compat but unused by this build's fixtures (all tab strips scroll with the page).
 */
@Composable
fun TabGroupRenderer(
    node: Component.TabGroup,
    dispatch: (Action) -> Unit,
    modifier: Modifier = Modifier,
) {
    var selected by remember(node.tabs) {
        mutableIntStateOf(node.selectedIndex.coerceIn(node.tabs.indices))
    }

    Column(modifier = modifier.fillMaxWidth()) {
        TabRow(
            selectedTabIndex = selected,
            containerColor = RiversideTokens.color("color.surfaceMuted"),
            contentColor = RiversideTokens.color("color.primary"),
        ) {
            node.tabs.forEachIndexed { index, tab ->
                Tab(
                    selected = selected == index,
                    onClick = { selected = index },
                    text = { Text(tab.title, style = RiversideTokens.textStyle("type.bodySm")) },
                )
            }
        }

        Spacer(modifier = Modifier.height(RiversideTokens.spacing("spacing.md")))

        Column(verticalArrangement = Arrangement.spacedBy(RiversideTokens.spacing("spacing.sm"))) {
            node.tabs.getOrNull(selected)?.content.orEmpty().forEach { child ->
                ComponentView(component = child, dispatch = dispatch)
            }
        }
    }
}
