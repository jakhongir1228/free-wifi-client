package uz.toshshahartransxizmat.tashbusfreewi_fi.share

@OptIn(ExperimentalWasmJsInterop::class)
@JsFun("(msg) => console.log(msg)")
private external fun jsConsoleLog(msg: String)

actual fun consoleLog(message: String) {
    jsConsoleLog(message)
}
