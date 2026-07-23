package com.riverside.clinic.sdui.schema

import kotlinx.serialization.json.Json

/**
 * The ONE shared Json instance for the whole app (§2 — never hand-write a divergent parser).
 * `ignoreUnknownKeys` is what lets an older client tolerate a newer server payload (§6).
 */
val SduiJson: Json = Json {
    ignoreUnknownKeys = true
    explicitNulls = false
    isLenient = false
}
