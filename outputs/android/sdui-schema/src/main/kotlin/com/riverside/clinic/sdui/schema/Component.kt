package com.riverside.clinic.sdui.schema

import kotlinx.serialization.DeserializationStrategy
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonContentPolymorphicSerializer
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.contentOrNull
import kotlinx.serialization.json.jsonPrimitive

/**
 * The closed component catalogue (§5) — see `port/contract/catalogue.md`. Discriminated on the wire
 * by a `type` string via [ComponentSerializer]; any type outside this sealed set decodes to [Unknown]
 * instead of throwing, so the renderer can skip just that node and render its siblings (§6).
 *
 * Decode-only, same rationale as [Action]: no `type` property on the data classes themselves.
 */
@Serializable(with = ComponentSerializer::class)
sealed interface Component {

    @Serializable
    data class Text(
        val value: String,
        val style: String = "type.bodyMd",
        val color: String = "color.textPrimary",
        val maxLines: Int? = null,
    ) : Component

    @Serializable
    data class Heading(
        val value: String,
        val style: String = "type.headingSm",
        val color: String = "color.textPrimary",
    ) : Component

    @Serializable
    data class Icon(
        val asset: String,
        val tint: String? = "color.textSecondary",
        val size: String = "icon.md",
    ) : Component

    @Serializable
    data class Avatar(
        val initials: String? = null,
        val imageAsset: String? = null,
        val background: String = "color.primaryMuted",
        val size: String = "avatar.md",
    ) : Component

    @Serializable
    data class Badge(
        val label: String,
        val tone: String = "neutral",
    ) : Component

    @Serializable
    data class Spacer(
        val size: String = "spacing.md",
    ) : Component

    @Serializable
    data class Divider(
        val color: String = "color.divider",
    ) : Component

    @Serializable
    data class VerticalStack(
        val children: List<Component>,
        val spacing: String? = null,
        val alignment: String = "start",
    ) : Component

    @Serializable
    data class HorizontalStack(
        val children: List<Component>,
        val spacing: String? = null,
        val alignment: String = "start",
    ) : Component

    @Serializable
    data class Card(
        val children: List<Component>,
        val padding: String = "spacing.md",
        val background: String = "color.surface",
        val corner: String = "radius.md",
        val elevation: String = "elevation.sm",
        val action: Action? = null,
    ) : Component

    @Serializable
    data class Button(
        val label: String,
        val action: Action,
        val style: String = "primary",
        val enabled: Boolean = true,
    ) : Component

    @Serializable
    data class TabGroup(
        val tabs: List<Tab>,
        val selectedIndex: Int = 0,
        val sticky: Boolean = false,
    ) : Component {
        @Serializable
        data class Tab(val title: String, val content: List<Component>)
    }

    /**
     * A horizontally-scrollable row of single-select pill chips (Material3 `FilterChip`) —
     * structurally identical to [TabGroup] (every group owns its full content; selection is
     * local UI state) but a visually/interactionally distinct primitive from an underlined tab
     * strip, e.g. Appointments' clinic filter ("All clinics" / "Central" / "North" / "East").
     */
    @Serializable
    data class ChipFilter(
        val groups: List<Group>,
        val selectedIndex: Int = 0,
    ) : Component {
        @Serializable
        data class Group(val label: String, val content: List<Component>)
    }

    @Serializable
    data class EmptyState(
        val icon: String,
        val heading: String,
        val text: String? = null,
        val buttonLabel: String? = null,
        val buttonAction: Action? = null,
    ) : Component

    /** Forward-compat fallback for any `type` string outside the closed catalogue (§6). */
    @Serializable
    data class Unknown(val type: String = "") : Component
}

object ComponentSerializer : JsonContentPolymorphicSerializer<Component>(Component::class) {
    override fun selectDeserializer(element: JsonElement): DeserializationStrategy<out Component> {
        val type = (element as? JsonObject)?.get("type")?.jsonPrimitive?.contentOrNull
        return when (type) {
            "text" -> Component.Text.serializer()
            "heading" -> Component.Heading.serializer()
            "icon" -> Component.Icon.serializer()
            "avatar" -> Component.Avatar.serializer()
            "badge" -> Component.Badge.serializer()
            "spacer" -> Component.Spacer.serializer()
            "divider" -> Component.Divider.serializer()
            "verticalStack" -> Component.VerticalStack.serializer()
            "horizontalStack" -> Component.HorizontalStack.serializer()
            "card" -> Component.Card.serializer()
            "button" -> Component.Button.serializer()
            "tabGroup" -> Component.TabGroup.serializer()
            "chipFilter" -> Component.ChipFilter.serializer()
            "emptyState" -> Component.EmptyState.serializer()
            else -> Component.Unknown.serializer()
        }
    }
}

/** The closed catalogue, as type strings — cross-checked against `:sdui-components`' registry by test. */
object ComponentTypes {
    val ALL: Set<String> = setOf(
        "text", "heading", "icon", "avatar", "badge", "spacer", "divider",
        "verticalStack", "horizontalStack", "card", "button", "tabGroup", "chipFilter",
        "emptyState",
    )
}
