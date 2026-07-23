package com.riverside.clinic.sdui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.riverside.clinic.sdui.schema.Action
import com.riverside.clinic.sdui.schema.Component

/**
 * The component registry (§5), expressed as a compiler-exhaustive `when` over the sealed
 * [Component] hierarchy rather than a runtime string→renderer map — the closed set and its
 * completeness are enforced by the Kotlin compiler itself. [Component.Unknown] (any `type` string
 * outside the catalogue) is the neutral fallback: it renders nothing and its siblings render
 * normally (§6) — never an error screen (§5).
 */
@Composable
fun ComponentView(
    component: Component,
    dispatch: (Action) -> Unit,
    modifier: Modifier = Modifier,
) {
    when (component) {
        is Component.Text -> TextRenderer(component, modifier)
        is Component.Heading -> HeadingRenderer(component, modifier)
        is Component.Icon -> IconRenderer(component, modifier)
        is Component.Avatar -> AvatarRenderer(component, modifier)
        is Component.Badge -> BadgeRenderer(component, modifier)
        is Component.Spacer -> SpacerRenderer(component, modifier)
        is Component.Divider -> DividerRenderer(component, modifier)
        is Component.VerticalStack -> VerticalStackRenderer(component, dispatch, modifier)
        is Component.HorizontalStack -> HorizontalStackRenderer(component, dispatch, modifier)
        is Component.Card -> CardRenderer(component, dispatch, modifier)
        is Component.Button -> ButtonRenderer(component, dispatch, modifier)
        is Component.TabGroup -> TabGroupRenderer(component, dispatch, modifier)
        is Component.ChipFilter -> ChipFilterRenderer(component, dispatch, modifier)
        is Component.EmptyState -> EmptyStateRenderer(component, dispatch, modifier)
        is Component.Unknown -> Unit
    }
}
