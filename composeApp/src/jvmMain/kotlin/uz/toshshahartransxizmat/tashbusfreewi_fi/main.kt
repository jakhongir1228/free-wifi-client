package uz.toshshahartransxizmat.tashbusfreewi_fi

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "TashBusFreeWiFi",
    ) {
        App()
    }
}