package com.riverside.clinic.sdui.schema

import kotlinx.serialization.DeserializationStrategy
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonContentPolymorphicSerializer
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.contentOrNull
import kotlinx.serialization.json.jsonPrimitive

/**
 * Behaviour is DATA (§7) — a typed [Action], never executable code, dispatched by [ActionSerializer]'s
 * caller to a pre-registered native handler. Decode-only: the client never re-encodes an Action back
 * to the wire, so no `type` discriminator property needs to live on the data classes themselves.
 */
@Serializable(with = ActionSerializer::class)
sealed interface Action {

    @Serializable
    data class Navigate(val route: String) : Action

    @Serializable
    data object Refresh : Action

    /** Explicit placeholder AND the safe fallback for an unrecognised `Action.type` (§6). */
    @Serializable
    data object Noop : Action
}

object ActionSerializer : JsonContentPolymorphicSerializer<Action>(Action::class) {
    override fun selectDeserializer(element: JsonElement): DeserializationStrategy<out Action> {
        val type = (element as? JsonObject)?.get("type")?.jsonPrimitive?.contentOrNull
        return when (type) {
            "navigate" -> Action.Navigate.serializer()
            "refresh" -> Action.Refresh.serializer()
            else -> Action.Noop.serializer()
        }
    }
}
