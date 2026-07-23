package com.riverside.clinic.sdui.transport

/**
 * Reads a bundled text asset by path. Kept as a plain suspend-fun abstraction (rather than
 * `android.content.res.AssetManager` directly) so `:sdui-transport` stays pure Kotlin/JVM — the
 * Android-backed implementation is bound in `:app` (see `di/TransportModule.kt`).
 */
fun interface ScreenAssetReader {
    suspend fun read(path: String): String
}
