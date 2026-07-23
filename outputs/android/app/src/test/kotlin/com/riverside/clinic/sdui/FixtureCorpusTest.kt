package com.riverside.clinic.sdui

import com.riverside.clinic.sdui.schema.Component
import com.riverside.clinic.sdui.schema.Screen
import com.riverside.clinic.sdui.schema.SduiJson
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * The decode/corpus gate (`test-android`): every bundled fixture must decode against the shared
 * [SduiJson] without throwing, and the Appointments fixture specifically must not silently fall
 * back to [Component.Unknown] anywhere (that would mean a typo'd `type` string in real content).
 */
class FixtureCorpusTest {

    private val fixtureRoutes = listOf("appointments", "book", "messages", "profile")

    private fun readFixture(route: String): String =
        requireNotNull(javaClass.classLoader.getResourceAsStream("sdui/screens/$route.json")) {
            "missing test resource for route \"$route\" (see app/src/test/resources/sdui/screens/)"
        }.bufferedReader().use { it.readText() }

    @Test
    fun `every bundled fixture decodes without throwing and its route matches its id`() {
        fixtureRoutes.forEach { route ->
            val screen = SduiJson.decodeFromString(Screen.serializer(), readFixture(route))
            assertEquals(route, screen.route)
            assertEquals(route, screen.id)
            assertEquals(1, screen.schemaVersion)
        }
    }

    @Test
    fun `the appointments fixture uses only catalogue component types, none fall back to Unknown`() {
        val screen = SduiJson.decodeFromString(Screen.serializer(), readFixture("appointments"))
        val unknownTypes = mutableListOf<String>()

        fun walk(component: Component) {
            if (component is Component.Unknown) unknownTypes += component.type
            when (component) {
                is Component.VerticalStack -> component.children.forEach(::walk)
                is Component.HorizontalStack -> component.children.forEach(::walk)
                is Component.Card -> component.children.forEach(::walk)
                is Component.TabGroup -> component.tabs.forEach { tab -> tab.content.forEach(::walk) }
                is Component.ChipFilter -> component.groups.forEach { group -> group.content.forEach(::walk) }
                else -> Unit
            }
        }

        screen.header?.components?.forEach { walk(it) }
        screen.sections.forEach { section -> section.components.forEach(::walk) }

        assertTrue("unexpected Unknown component type(s) found: $unknownTypes", unknownTypes.isEmpty())
    }

    @Test
    fun `an unrecognised component type is skipped at decode time, its siblings still decode`() {
        val json = """
            {"schemaVersion":1,"id":"t","route":"t","background":"color.surface","sections":[
              {"id":"s","components":[
                {"type":"text","value":"before"},
                {"type":"futureWidget"},
                {"type":"text","value":"after"}
              ]}
            ]}
        """.trimIndent()

        val screen = SduiJson.decodeFromString(Screen.serializer(), json)
        val components = screen.sections.single().components

        assertEquals(3, components.size)
        assertTrue(components[0] is Component.Text)
        assertTrue(components[1] is Component.Unknown)
        assertTrue(components[2] is Component.Text)
    }
}
