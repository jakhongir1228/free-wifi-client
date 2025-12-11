package uz.toshshahartransxizmat.tashbusfreewi_fi.ui.auth

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.painterResource
import org.koin.compose.koinInject
import tashbusfreewifi.composeapp.generated.resources.Res
import tashbusfreewifi.composeapp.generated.resources.iconAppLogo
import tashbusfreewifi.composeapp.generated.resources.pngWifiLogo
import uz.toshshahartransxizmat.tashbusfreewi_fi.share.consoleLog
import uz.toshshahartransxizmat.tashbusfreewi_fi.ui.auth.viewModel.AuthViewModel

@Composable
fun LogoScreen(
    queryParams: Map<String, String> = emptyMap(),
    onNext: (String) -> Unit
) {
    val gwId = queryParams["gw_id"]
        ?: queryParams["gwId"]
        ?: queryParams["gw_id".lowercase()]

    consoleLog(" gw_id LogoScreen---->>> $gwId")


    Surface(modifier = Modifier.fillMaxSize(), color = Color.White) {
        Box(modifier = Modifier.fillMaxSize()) {
            // Logo chap yuqori burchak
            Image(
                painter = painterResource(Res.drawable.iconAppLogo),
                contentDescription = "logo",
                modifier = Modifier
                    .padding(start = 16.dp, top = 16.dp)
                    .size(48.dp)
                    .align(Alignment.TopStart)
            )

            // Markaziy kontent
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.Center)
                    .padding(horizontal = 28.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                // Wifi rasm
                Image(
                    painter = painterResource(Res.drawable.pngWifiLogo),
                    contentDescription = "wifi",
                    modifier = Modifier
                        .size(220.dp)
                )

                Spacer(modifier = Modifier.height(36.dp))

                Text(
                    text = "internetga kirish uchun telefon\nraqamingizni tasdiqlashingiz kerak.",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.SemiBold,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            // Pastdagi tugma
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 24.dp, end = 24.dp, bottom = 28.dp)
                    .align(Alignment.BottomCenter)
            ) {
                Button(
                    onClick = {
                        onNext(gwId.toString())
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .clip(RoundedCornerShape(12.dp))
                ) {
                    Text(text = "Telefon raqami", fontSize = 16.sp)
                }
            }
        }
    }
}
