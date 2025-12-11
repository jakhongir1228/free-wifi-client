package uz.toshshahartransxizmat.tashbusfreewi_fi

import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.ComposeViewport
import org.koin.core.context.startKoin
import uz.toshshahartransxizmat.tashbusfreewi_fi.di.appModule
import uz.toshshahartransxizmat.tashbusfreewi_fi.share.consoleLog
import uz.toshshahartransxizmat.tashbusfreewi_fi.ui.auth.AuthPingScreen
import uz.toshshahartransxizmat.tashbusfreewi_fi.ui.auth.LoadingScreen
import uz.toshshahartransxizmat.tashbusfreewi_fi.ui.auth.LogoScreen
import uz.toshshahartransxizmat.tashbusfreewi_fi.ui.main.AuthResponseScreen
import kotlin.js.ExperimentalWasmJsInterop
import kotlin.js.Promise

// --- JS interop uchun ruxsat etilgan yo‘l (Kotlin/Wasm qo‘llab-quvvatlagan) ---
@OptIn(ExperimentalWasmJsInterop::class)
@JsFun("() => window.location.pathname || ''")
private external fun getPathname(): String

@OptIn(ExperimentalWasmJsInterop::class)
@JsFun("() => window.location.search || ''")
private external fun getSearch(): String

@OptIn(ExperimentalWasmJsInterop::class)
@JsFun("s => decodeURIComponent(s)")
private external fun decodeURIComponentSafe(s: String): String

@OptIn(ExperimentalComposeUiApi::class)
fun main() {
    startKoin {
        modules(appModule)
    }
    val path = getPathname()
    val search = getSearch()

    when {
        path.startsWith("/wifidog/auth/auth") -> {
            // Handle auth endpoint with plain text response
            val params = parseQueryString(search)
            val response = handleAuthAuthEndpoint(params)

            ComposeViewport {
                AuthResponseScreen(response = response, params = params)
            }
        }

        path.startsWith("/wifidog/auth/login") -> {
            val params = parseQueryString(search)
            ComposeViewport {
                App(initialQueryParams = params)
            }
        }

        path.startsWith("/wifidog/auth/ping") -> {
            val params = parseQueryString(search)
            ComposeViewport {
                AuthPingScreen(queryParams = params)
            }
        }

        else -> {
            ComposeViewport {
                App()
            }
        }
    }
}

fun handleAuthAuthEndpoint(params: Map<String, String>): String {
    val stage = params["stage"]
    val token = params["token"]
    val mac = params["mac"]
    val ip = params["ip"]
    val gwId = params["gw_id"]

    consoleLog("Auth endpoint called: stage=$stage, token=$token, mac=$mac")

    return when (stage) {
        "login", "counters" -> "Auth: 1"
        else -> "Auth: 0"
    }
}

/**
 * "?gw_address=...&gw_port=..." ni Map<String,String> ga aylantiradi
 */
fun parseQueryString(search: String): Map<String, String> {
    val query = search.removePrefix("?")
    if (query.isBlank()) return emptyMap()

    val result = mutableMapOf<String, String>()

    val pairs = query.split("&")
    for (pair in pairs) {
        val idx = pair.indexOf("=")
        if (idx == -1) continue

        val key = pair.substring(0, idx)
        val rawValue = pair.substring(idx + 1)

        val value = try {
            decodeURIComponentSafe(rawValue)
        } catch (e: Throwable) {
            rawValue
        }

        result[key] = value
    }

    return result
}
