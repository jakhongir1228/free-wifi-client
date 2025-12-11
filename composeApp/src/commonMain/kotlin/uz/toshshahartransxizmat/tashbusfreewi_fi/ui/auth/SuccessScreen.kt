package uz.toshshahartransxizmat.tashbusfreewi_fi.ui.auth

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.painterResource
import tashbusfreewifi.composeapp.generated.resources.Res
import tashbusfreewifi.composeapp.generated.resources.iconAppLogo
import tashbusfreewifi.composeapp.generated.resources.pngSuccess

@Composable
fun SuccessScreen(onBack: () -> Unit) {
    Surface(modifier = Modifier.fillMaxSize(), color = Color.White) {

        Box(modifier = Modifier.fillMaxSize()) {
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
                    painter = painterResource(Res.drawable.pngSuccess),
                    contentDescription = "wifi",
                    modifier = Modifier
                        .size(220.dp) // kerak bo'lsa o'zgartiring (responsiv)
                )

                Spacer(modifier = Modifier.height(36.dp))

                Text(
                    "Siz muvaffaqiyatli ulandingiz",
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
                    onClick = onBack,
                    modifier = Modifier.fillMaxWidth()
                        .height(56.dp)
                ) {
                    Text("Orqaga qaytish")
                }
            }
        }
    }
}
