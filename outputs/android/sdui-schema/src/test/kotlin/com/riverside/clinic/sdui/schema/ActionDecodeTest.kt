package com.riverside.clinic.sdui.schema

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ActionDecodeTest {

    private fun decode(json: String): Action = SduiJson.decodeFromString(Action.serializer(), json)

    @Test
    fun `navigate decodes with its route`() {
        val action = decode("""{"type":"navigate","route":"book"}""")
        assertTrue(action is Action.Navigate)
        assertEquals("book", (action as Action.Navigate).route)
    }

    @Test
    fun `refresh decodes to the singleton`() {
        assertTrue(decode("""{"type":"refresh"}""") is Action.Refresh)
    }

    @Test
    fun `an unrecognised action type falls back to Noop instead of throwing`() {
        assertTrue(decode("""{"type":"futureAction","x":1}""") is Action.Noop)
    }
}
