package com.riverside.clinic.sdui.schema

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ComponentDecodeTest {

    private fun decode(json: String): Component = SduiJson.decodeFromString(Component.serializer(), json)

    @Test
    fun `every catalogue type decodes to its own subtype, not Unknown`() {
        val samples = mapOf(
            "text" to """{"type":"text","value":"hi"}""",
            "heading" to """{"type":"heading","value":"hi"}""",
            "icon" to """{"type":"icon","asset":"icon-calendar"}""",
            "avatar" to """{"type":"avatar","initials":"AB"}""",
            "badge" to """{"type":"badge","label":"Confirmed","tone":"success"}""",
            "spacer" to """{"type":"spacer"}""",
            "divider" to """{"type":"divider"}""",
            "verticalStack" to """{"type":"verticalStack","children":[]}""",
            "horizontalStack" to """{"type":"horizontalStack","children":[]}""",
            "card" to """{"type":"card","children":[]}""",
            "button" to """{"type":"button","label":"Go","action":{"type":"refresh"}}""",
            "tabGroup" to """{"type":"tabGroup","tabs":[{"title":"A","content":[]}]}""",
            "chipFilter" to """{"type":"chipFilter","groups":[{"label":"All clinics","content":[]}]}""",
            "emptyState" to """{"type":"emptyState","icon":"icon-inbox","heading":"Empty"}""",
        )

        assertEquals(ComponentTypes.ALL, samples.keys)

        samples.forEach { (type, json) ->
            val decoded = decode(json)
            assertTrue("$type decoded to ${decoded::class.simpleName}, expected NOT Unknown", decoded !is Component.Unknown)
        }
    }

    @Test
    fun `an unrecognised type decodes to Unknown instead of throwing`() {
        val decoded = decode("""{"type":"futureWidget","someField":"x"}""")
        assertTrue(decoded is Component.Unknown)
        assertEquals("futureWidget", (decoded as Component.Unknown).type)
    }

    @Test
    fun `a node with no type at all decodes to Unknown instead of throwing`() {
        val decoded = decode("""{"value":"no type here"}""")
        assertTrue(decoded is Component.Unknown)
    }

    @Test
    fun `nested children decode recursively through the same polymorphic serializer`() {
        val decoded = decode(
            """{"type":"horizontalStack","alignment":"spaceBetween","children":[
                {"type":"text","value":"left"},
                {"type":"badge","label":"right","tone":"neutral"}
            ]}""",
        )
        val stack = decoded as Component.HorizontalStack
        assertEquals(2, stack.children.size)
        assertTrue(stack.children[0] is Component.Text)
        assertTrue(stack.children[1] is Component.Badge)
    }
}
