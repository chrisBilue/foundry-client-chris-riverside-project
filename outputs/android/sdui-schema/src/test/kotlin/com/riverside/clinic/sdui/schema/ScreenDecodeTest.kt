package com.riverside.clinic.sdui.schema

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ScreenDecodeTest {

    @Test
    fun `a minimal screen decodes with defaults for optional fields`() {
        val json = """{"schemaVersion":1,"id":"x","route":"x","background":"color.surface","sections":[]}"""
        val screen = SduiJson.decodeFromString(Screen.serializer(), json)

        assertEquals(1, screen.schemaVersion)
        assertNull(screen.header)
        assertNull(screen.contentPadding)
        assertTrue(screen.sections.isEmpty())
    }

    @Test
    fun `a non-pinned header with a two-line vertical title block decodes correctly`() {
        val json = """
            {
              "schemaVersion":1,"id":"appointments","route":"appointments",
              "background":"color.surfaceMuted","contentPadding":"spacing.md",
              "header":{"pinned":false,"components":[
                {"type":"text","value":"Hi, Sarah Whitmore"},
                {"type":"heading","value":"Upcoming appointments"}
              ]},
              "sections":[]
            }
        """.trimIndent()

        val screen = SduiJson.decodeFromString(Screen.serializer(), json)
        val header = requireNotNull(screen.header)
        assertTrue(!header.pinned)
        assertEquals(2, header.components.size)
        assertEquals("Hi, Sarah Whitmore", (header.components[0] as Component.Text).value)
        assertEquals("Upcoming appointments", (header.components[1] as Component.Heading).value)
    }
}
