package com.spacejump.app.agent

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class WakeWordTest {
    @Test fun needsTheName() {
        val w = WakeWord()
        assertNull(w.accept("open youtube", true, false, 0))
        assertEquals("open youtube", w.accept("Hey Jarvis, open youtube", true, false, 0))
        assertEquals("go back", w.accept("go back", true, false, 5_000))
        assertNull(w.accept("go back", true, false, 60_000))
    }
}
