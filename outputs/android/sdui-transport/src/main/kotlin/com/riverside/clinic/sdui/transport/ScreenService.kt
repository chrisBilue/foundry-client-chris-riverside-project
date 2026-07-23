package com.riverside.clinic.sdui.transport

import com.riverside.clinic.sdui.schema.Screen

/** The data layer's only public API for fetching a screen payload (one per nav route). */
interface ScreenService {
    suspend fun screen(route: String): Result<Screen>
}
