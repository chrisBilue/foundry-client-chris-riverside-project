package com.riverside.clinic.sdui.transport

import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MockScreenServiceTest {

    private val validScreenJson = """
        {"schemaVersion":1,"id":"appointments","route":"appointments","background":"color.surfaceMuted","sections":[]}
    """.trimIndent()

    @Test
    fun `reads and decodes the asset for the requested route`() = runTest {
        val reader = ScreenAssetReader { path ->
            assertEquals("sdui/screens/appointments.json", path)
            validScreenJson
        }
        val service = MockScreenService(reader)

        val result = service.screen("appointments")

        assertTrue(result.isSuccess)
        assertEquals("appointments", result.getOrThrow().route)
    }

    @Test
    fun `a missing or malformed asset surfaces as a failure, never a thrown exception`() = runTest {
        val reader = ScreenAssetReader { throw java.io.FileNotFoundException("no such asset") }
        val service = MockScreenService(reader)

        val result = service.screen("does-not-exist")

        assertTrue(result.isFailure)
    }
}
