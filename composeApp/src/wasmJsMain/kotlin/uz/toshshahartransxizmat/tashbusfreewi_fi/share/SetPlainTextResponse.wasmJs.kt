package uz.toshshahartransxizmat.tashbusfreewi_fi.share


@OptIn(ExperimentalWasmJsInterop::class)
@JsFun("(text) => { document.body.innerHTML = '<pre>' + text + '</pre>'; document.title = 'WiFiDog Auth'; }")
private external fun jsSetPlainTextResponse(text: String)

actual fun setPlainTextResponse(text: String) {
    jsSetPlainTextResponse(text)
}