package com.matrusneh.health.ai

import com.matrusneh.health.BuildConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.io.BufferedReader
import java.io.OutputStreamWriter
import java.net.HttpURLConnection
import java.net.URL

object GeminiService {

    suspend fun ask(question: String): Result<String> = withContext(Dispatchers.IO) {
        runCatching {
            val apiKey = BuildConfig.GEMINI_API_KEY.trim()
            require(apiKey.isNotBlank()) { "Gemini API key missing" }
            require(!apiKey.contains("PASTE_YOUR_GEMINI_API_KEY_HERE", ignoreCase = true)) {
                "Gemini API key is still the placeholder"
            }

            val url = URL(
                "https://generativelanguage.googleapis.com/v1beta/models/gemini-1.5-flash:generateContent?key=$apiKey",
            )
            val conn = (url.openConnection() as HttpURLConnection).apply {
                requestMethod = "POST"
                connectTimeout = 15000
                readTimeout = 20000
                doInput = true
                doOutput = true
                setRequestProperty("Content-Type", "application/json")
            }

            val requestBody = JSONObject()
                .put(
                    "systemInstruction",
                    JSONObject().put(
                        "parts",
                        JSONArray().put(
                            JSONObject().put(
                                "text",
                                "You are a maternal health assistant for rural users. Give short, safe, easy-to-understand advice. For emergencies like heavy bleeding, high fever, severe headache, blurred vision, high swelling, or reduced baby movement, tell the user to call emergency contact or visit the nearest health center immediately.",
                            ),
                        ),
                    ),
                )
                .put(
                    "contents",
                    JSONArray().put(
                        JSONObject().put(
                            "parts",
                            JSONArray().put(JSONObject().put("text", question.trim())),
                        ),
                    ),
                )
                .put(
                    "generationConfig",
                    JSONObject()
                        .put("temperature", 0.4)
                        .put("maxOutputTokens", 220),
                )

            OutputStreamWriter(conn.outputStream).use { writer ->
                writer.write(requestBody.toString())
            }

            val code = conn.responseCode
            val body = (if (code in 200..299) conn.inputStream else conn.errorStream)?.bufferedReader()?.use(BufferedReader::readText)
                ?: ""

            if (code !in 200..299) {
                throw IllegalStateException("Gemini request failed ($code): $body")
            }

            val json = JSONObject(body)
            val candidates = json.optJSONArray("candidates")
            val text = candidates
                ?.optJSONObject(0)
                ?.optJSONObject("content")
                ?.optJSONArray("parts")
                ?.optJSONObject(0)
                ?.optString("text")
                ?.trim()
                .orEmpty()

            if (text.isBlank()) {
                throw IllegalStateException("Gemini returned an empty answer")
            }

            text
        }
    }
}

