package com.riverside.clinic.sdui.transport

import com.riverside.clinic.sdui.schema.Screen
import com.riverside.clinic.sdui.schema.SduiJson
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * Serves bundled fixtures from `assets/sdui/screens/<route>.json`. Bound as the default
 * [ScreenService] (see `di/TransportModule.kt`) until a real server exists.
 */
class MockScreenService(
    private val assetReader: ScreenAssetReader,
) : ScreenService {
    override suspend fun screen(route: String): Result<Screen> = withContext(Dispatchers.IO) {
        runCatching {
            val raw = assetReader.read("sdui/screens/$route.json")
            SduiJson.decodeFromString(Screen.serializer(), raw)
        }
    }
}
