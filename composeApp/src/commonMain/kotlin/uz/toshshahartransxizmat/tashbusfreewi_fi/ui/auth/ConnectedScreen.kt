package uz.toshshahartransxizmat.tashbusfreewi_fi.ui.auth

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.painterResource
import tashbusfreewifi.composeapp.generated.resources.Res
import tashbusfreewifi.composeapp.generated.resources.iconAppLogo

@Composable
fun ConnectedScreen(
    onEnterInternet: () -> Unit
) {
    Surface(modifier = Modifier.fillMaxSize(), color = Color.White) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(24.dp))

            Spacer(modifier = Modifier.height(12.dp))

            Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                Image(
                    painter = painterResource(Res.drawable.iconAppLogo),
                    contentDescription = "logo",
                    modifier = Modifier
                        .padding(start = 16.dp, top = 16.dp)
                        .size(48.dp)
                        .align(Alignment.TopStart)
                )
            }

            Spacer(modifier = Modifier.height(28.dp))

            Text(
                text = "Raqamingiz tasdiqlandi",
                fontSize = 22.sp,
                color = Color(0xFF0A2540)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Endi siz uchun bepul Wi-Fi mavjud.",
                fontSize = 14.sp,
                color = Color(0xFF8A98A6)
            )

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = onEnterInternet,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(text = "Internetga kirish", fontSize = 16.sp, color = Color.White)
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "\"Kirish\" tugmasini bosish orqali siz taklif shartlarini qabul qilasiz.",
                fontSize = 12.sp,
                color = Color(0xFFB0B8C3),
                modifier = Modifier.padding(bottom = 12.dp)
            )
        }
    }
}
