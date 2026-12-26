package com.spacejump.app.agent

/** Ignores speech unless it starts with "Jarvis", a task is running, or a follow-up is expected. */
class WakeWord(private val followUpMs: Long = 8_000L) {
    private val wake = Regex("^\\s*(?:(?:hey|hi|ok|okay)[\\s,]+)?(?:jarvis|jervis)\\b[\\s,.!?]*", RegexOption.IGNORE_CASE)
    private var openUntil = 0L

    fun strip(text: String): String = wake.replaceFirst(text, "").trim()

    /** The words to act on, or null to ignore them. An empty result means only the name was said. */
    fun accept(text: String, final: Boolean, busy: Boolean, now: Long): String? {
        val named = wake.containsMatchIn(text)
        if (!named && !busy && now >= openUntil) return null
        if (final || busy) openUntil = now + followUpMs
        return strip(text)
    }
}
