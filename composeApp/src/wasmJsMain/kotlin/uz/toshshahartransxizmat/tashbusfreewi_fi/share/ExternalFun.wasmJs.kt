package uz.toshshahartransxizmat.tashbusfreewi_fi.share

import kotlin.js.ExperimentalJsExport
@OptIn(ExperimentalWasmJsInterop::class)
@JsFun("s => encodeURIComponent(String(s))")
external fun _encodeURIComponentJs(s: String): String

@OptIn(ExperimentalWasmJsInterop::class)
@JsFun("s => decodeURIComponent(String(s))")
external fun _decodeURIComponentJs(s: String): String

@OptIn(ExperimentalWasmJsInterop::class)
@JsFun("s => window.location.href = s")
external fun _navigateToUrlJs(s: String)

// actual implementations visible to commonMain
actual fun encodeURIComponentSafe(s: String): String = try { _encodeURIComponentJs(s) } catch (e: Throwable) { s }

actual fun decodeURIComponentSafe(s: String): String = try { _decodeURIComponentJs(s) } catch (e: Throwable) { s }

actual fun navigateToUrl(url: String) {
    try {
        _navigateToUrlJs(url)
    } catch (e: Throwable) {
        // Agar JS interop ishlamasa, hech narsa qilmaymiz (fallback caller orqali onFinished chaqirilsin)
        consoleLog("navigateToUrl failed: ${e.message}")
    }
}