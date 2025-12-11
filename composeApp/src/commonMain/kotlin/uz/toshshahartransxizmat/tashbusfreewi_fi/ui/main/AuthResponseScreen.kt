package uz.toshshahartransxizmat.tashbusfreewi_fi.ui.main

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import uz.toshshahartransxizmat.tashbusfreewi_fi.share.consoleLog
import uz.toshshahartransxizmat.tashbusfreewi_fi.share.sendAuthResponse
import uz.toshshahartransxizmat.tashbusfreewi_fi.share.setPlainTextResponse

@Composable
fun AuthResponseScreen(response: String, params: Map<String, String>) {
    LaunchedEffect(Unit) {
        consoleLog("🔐 AuthResponseScreen started")
        consoleLog("📤 Response: $response")

        // Log all parameters for debugging
        consoleLog("📋 All auth parameters:")
        params.forEach { (key, value) ->
            consoleLog("   $key: $value")
        }

        setPlainTextResponse(response)

        // Routerga to'g'ridan-to'g'ri javob qaytarish
        // (agar kerak bo'lsa)
        sendAuthResponse("200", response)
    }

    // UI da barcha parametrlarni ko'rsatish
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "WiFiDog Auth Response",
                fontSize = 18.sp,
                color = Color.Black,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Response: $response",
                fontSize = 16.sp,
                color = if (response == "Auth: 1") Color.Green else Color.Red
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Barcha parametrlarni ko'rsatish
            Text(
                text = "Stage: ${params["stage"] ?: "N/A"}",
                fontSize = 14.sp,
                color = Color.Gray
            )
            Text(
                text = "IP: ${params["ip"] ?: "N/A"}",
                fontSize = 14.sp,
                color = Color.Gray
            )
            Text(
                text = "MAC: ${params["mac"] ?: "N/A"}",
                fontSize = 14.sp,
                color = Color.Gray
            )
            Text(
                text = "Token: ${params["token"] ?: "N/A"}",
                fontSize = 14.sp,
                color = Color.Gray
            )
            Text(
                text = "GW ID: ${params["gw_id"] ?: "N/A"}",
                fontSize = 14.sp,
                color = Color.Gray
            )
        }
    }
}