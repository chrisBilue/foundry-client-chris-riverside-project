package com.riverside.clinic.sdui.transport

import com.riverside.clinic.sdui.schema.Screen
import com.riverside.clinic.sdui.schema.SduiJson
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.serialization.kotlinx.json.json

/**
 * The real [ScreenService], written against the same interface as [MockScreenService] but left
 * **unbound** (see CONTEXT.md) until there is a server to integrate with — swapping mock↔real is a
 * one-line DI change, no renderer/feature edits.
 */
class KtorScreenService(
    private val httpClient: HttpClient,
    private val baseUrl: String,
) : ScreenService {
    override suspend fun screen(route: String): Result<Screen> = runCatching {
        httpClient.get("$baseUrl/screens/$route.json").body()
    }
}

object HttpClientFactory {
    fun create(): HttpClient = HttpClient(OkHttp) {
        install(ContentNegotiation) {
            json(SduiJson)
        }
    }
}
