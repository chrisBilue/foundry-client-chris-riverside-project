package com.riverside.clinic.sdui.components

/** Logical asset name (from a fixture) → this module's own drawable resource (`port/contract/assets-map.json`). */
object AssetResolver {
    fun resolve(logicalName: String): Int = when (logicalName) {
        "icon-calendar" -> R.drawable.ic_calendar
        "icon-clock" -> R.drawable.ic_clock
        "icon-location" -> R.drawable.ic_location
        "icon-add" -> R.drawable.ic_add
        "icon-inbox" -> R.drawable.ic_inbox
        else -> R.drawable.ic_inbox
    }
}
