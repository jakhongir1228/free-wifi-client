package uz.toshshahartransxizmat.tashbusfreewi_fi.share

import io.ktor.client.HttpClient
import io.ktor.client.engine.js.Js
import io.ktor.client.fetch.fetch
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.request.header
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import uz.toshshahartransxizmat.tashbusfreewi_fi.data.network.apiservice.ApiService.Companion.json

actual fun createHttpClient(): HttpClient = HttpClient(Js) {
    defaultRequest {
        header("Accept", "application/json")
        contentType(ContentType.Application.Json)
    }

    // Content negotiation for JSON (helpful but sometimes wasm has issues; still fine)
    install(ContentNegotiation) {
        json(Json { ignoreUnknownKeys = true })
    }

    // Logging — logs go to browser console via println
    install(Logging) {
        logger = object : Logger {
            override fun log(message: String) {
                // kotlin/wasm println -> browser console
                println("[Ktor------>] $message")
            }
        }
        level = LogLevel.ALL // HEADERS + BODY + INFO
    }
}

actual fun Throwable.isNetworkException(): Boolean {
    val msg = message ?: ""
    val className = this::class.simpleName ?: ""

    // 1) Fetch network failure -> TypeError
    if (className == "TypeError") return true

    // 2) Common browser fetch errors
    if (msg.contains("Failed to fetch", ignoreCase = true)) return true
    if (msg.contains("NetworkError", ignoreCase = true)) return true
    if (msg.contains("Load failed", ignoreCase = true)) return true

    // 3) Timeout / abort errors
    if (msg.contains("timeout", ignoreCase = true)) return true
    if (msg.contains("timed out", ignoreCase = true)) return true
    if (className.contains("AbortError", ignoreCase = true)) return true

    // 4) WASM specific
    if (msg.contains("WasmError", ignoreCase = true)) return true

    // 5) Ktor JS errors sometimes wrapped in cause/message
    val causeMsg = cause?.message ?: ""
    if (causeMsg.contains("Failed to fetch", true)) return true
    if (causeMsg.contains("Network", true)) return true
    if (causeMsg.contains("timeout", true)) return true

    return false
}
