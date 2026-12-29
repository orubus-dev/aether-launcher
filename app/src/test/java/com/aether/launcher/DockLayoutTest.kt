package com.aether.launcher

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class DockLayoutTest {
    @Test fun tapsUseTheFilteredOrderThatWasDrawn() {
        val saved = listOf("removed", "calendar", "music", "mail")
        val displayed = saved.filter { it != "removed" }.take(2)
        val dock = DockLayout(displayed, 16f, 450f, 336f, 510f)
        assertEquals("calendar", dock.hit(dock.centerX(0), 480f))
        assertEquals("music", dock.hit(dock.centerX(1), 480f))
    }

    @Test fun touchesOutsideTheDockDoNotLaunchTheFirstApp() {
        val dock = DockLayout(listOf("mail"), 16f, 450f, 336f, 510f)
        assertNull(dock.hit(15f, 480f))
        assertNull(dock.hit(336f, 480f))
        assertNull(dock.hit(40f, 510f))
        assertEquals("mail", dock.hit(16f, 450f))
        assertNull(DockLayout(emptyList(), 16f, 450f, 336f, 510f).hit(55f, 460f))
    }
}
