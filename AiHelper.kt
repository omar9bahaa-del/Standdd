package com.standd.app

/**
 * Brain of the stand. Right now it uses simple local lines.
 * NEXT STEP: replace reactTo() with a call to an AI API (send the app name or
 * on-screen text, show the reply in the bubble). Do the network call on a
 * background thread/coroutine, and keep your API key off the phone
 * (use your own small server as a proxy) before sharing the app.
 */
object AiHelper {
    fun reactTo(pkg: String): String = when {
        "youtube" in pkg -> "Watching videos again? I'll keep watch."
        "chrome" in pkg || "browser" in pkg -> "Searching the web... I'll help you find it."
        "whatsapp" in pkg || "messaging" in pkg || "telegram" in pkg -> "Texting someone? Don't leave them on read."
        "github" in pkg -> "Working on Standd? Good. Keep building."
        "instagram" in pkg || "tiktok" in pkg -> "Scrolling time... don't lose track of it."
        else -> "You opened ${pkg.substringAfterLast('.')}. I'm watching."
    }

    fun tapLine(): String = listOf(
        "Need something?", "I'm right here.", "Ask, and I'll help.", "Drag me anywhere."
    ).random()
}
