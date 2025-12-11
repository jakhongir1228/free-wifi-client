package uz.toshshahartransxizmat.tashbusfreewi_fi.share


@OptIn(ExperimentalWasmJsInterop::class)
@JsFun("(status, body) => { fetch('/wifidog/auth/auth', { method: 'POST', headers: { 'Content-Type': 'text/plain' }, body: body }); return 'sent'; }")
private external fun jsSendAuthResponse(status: String, body: String): String

actual fun sendAuthResponse(status: String, body: String){
    jsSendAuthResponse(status,body)
}