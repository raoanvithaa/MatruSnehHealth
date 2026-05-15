package com.matrusneh.health.ai

/**
 * Offline starter "AI" advisor (rules-based).
 * Replace with a real LLM integration later (networked or on-device).
 */
object AiAdvisor {

    fun answer(question: String): String {
        val q = question.trim().lowercase()
        if (q.isBlank()) return "Please type a question."

        val hasEmergency =
            listOf("bleed", "bleeding", "fever", "swelling", "headache", "blur", "vision", "pain", "dizzy", "faint", "reduced", "movement").any { it in q }
        if (hasEmergency) {
            return "If there is heavy bleeding, high fever, severe headache/blurred vision, high swelling, or reduced baby movement: use One‑touch call and/or visit the nearest health center immediately."
        }

        if (listOf("food", "eat", "nutrition", "diet", "ragi", "greens", "pulses", "milk", "water").any { it in q }) {
            return "Daily nutrition: include ragi/whole grains, leafy greens, pulses/dal, milk/curd, fruits, nuts/seeds, and drink enough water. If you have vomiting, swelling, or fever, seek medical advice."
        }

        if (listOf("checkup", "scan", "vaccine", "appointment", "visit").any { it in q }) {
            return "Checkups: add your next scan/vaccination dates in 'Next checkups'. Keep reminders, and contact your health worker if you miss a date."
        }

        if (listOf("kick", "kicks", "movement", "counter").any { it in q }) {
            return "Kick counter: tap once per baby movement. If you notice reduced movement, open Danger Signs and call your emergency contact."
        }

        return "I can help with nutrition, checkups, kick counting, and danger signs. Try asking: \"What foods should I eat?\" or \"When is my next checkup?\""
    }
}

