package uz.toshshahartransxizmat.tashbusfreewi_fi.ui.auth

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import uz.toshshahartransxizmat.tashbusfreewi_fi.share.consoleLog

@Composable
fun AuthPingScreen(queryParams: Map<String, String>) {
    val gwId = queryParams["gw_id"]
        ?: queryParams["gwId"]
        ?: queryParams["gw_id".lowercase()]

    consoleLog("gwId -->>: $gwId")

    val sysUptime = queryParams["sys_uptime"]
        ?: queryParams["sysUptime"]
        ?: queryParams["sys_uptime".lowercase()]

    consoleLog("sys_uptime -->>: $sysUptime")

    val sysMemfree = queryParams["sys_memfree"]
        ?: queryParams["sysMemfree"]
        ?: queryParams["sys_memfree".lowercase()]

    consoleLog("gwId -->>: $sysMemfree")

    val sysLoad = queryParams["sys_load"]
        ?: queryParams["sysLoad"]
        ?: queryParams["sys_load".lowercase()]

    consoleLog("gwId -->>: $sysLoad")

    val wifidogUptime = queryParams["wifidog_uptime"]
        ?: queryParams["wifidogUptime"]
        ?: queryParams["wifidog_uptime".lowercase()]

    consoleLog("gwId -->>: $wifidogUptime")

    // Agar router kerak bo'lsa, (masalan) sahifada "Pong" ko'rsatish mumkin
    Box(modifier = Modifier.fillMaxSize()) {
        Text(text = "Pong") // yoki bo'sh Box — routerga yetarli
    }
}