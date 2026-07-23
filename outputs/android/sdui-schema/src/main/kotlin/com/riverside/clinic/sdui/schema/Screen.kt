package com.riverside.clinic.sdui.schema

import kotlinx.serialization.Serializable

/**
 * Screen → Section → Component (§4). `background` and `contentPadding` are always present keys
 * in an authored fixture (never assumed defaults — see `port/contract/schema.md`); they carry
 * Kotlin-side defaults purely so a malformed/partial fixture degrades gracefully instead of
 * crashing the whole screen (the strict "did you forget it" check lives in the fixture-authoring
 * test, not the decoder).
 */
@Serializable
data class Screen(
    val schemaVersion: Int,
    val id: String,
    val route: String,
    val background: String = "color.surface",
    val sections: List<Section> = emptyList(),
    val title: String? = null,
    val header: Header? = null,
    val contentPadding: String? = null,
)

/**
 * `components` renders as a vertical stack (e.g. a small greeting `text` above a big `heading`)
 * — a two-line title block, not a single title string plus a trailing action row.
 */
@Serializable
data class Header(
    val pinned: Boolean,
    val components: List<Component> = emptyList(),
)

/** Sections are independent and reorderable (§4). */
@Serializable
data class Section(
    val id: String,
    val components: List<Component> = emptyList(),
    val spacing: String? = null,
)
