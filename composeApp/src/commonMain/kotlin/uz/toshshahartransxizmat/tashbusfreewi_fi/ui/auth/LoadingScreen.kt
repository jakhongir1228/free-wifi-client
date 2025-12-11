package uz.toshshahartransxizmat.tashbusfreewi_fi.ui.auth

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import org.jetbrains.compose.resources.painterResource
import org.koin.compose.koinInject
import tashbusfreewifi.composeapp.generated.resources.Res
import tashbusfreewifi.composeapp.generated.resources.pngLoadingIcon
import uz.toshshahartransxizmat.tashbusfreewi_fi.domain.model.request.AuthTokenEntity
import uz.toshshahartransxizmat.tashbusfreewi_fi.share.consoleLog
import uz.toshshahartransxizmat.tashbusfreewi_fi.share.encodeURIComponentSafe
import uz.toshshahartransxizmat.tashbusfreewi_fi.share.navigateToUrl
import uz.toshshahartransxizmat.tashbusfreewi_fi.ui.auth.viewModel.AuthViewModel
import uz.toshshahartransxizmat.tashbusfreewi_fi.utils.randomUuidV4

@Composable
fun LoadingScreen(
    queryParams: Map<String, String> = emptyMap(),
    onFinished: () -> Unit,
    modifier: Modifier = Modifier,
    wifiPainter: Painter? = null
) {

    val viewModel: AuthViewModel = koinInject()
    val state by viewModel.state.collectAsState()

    val gwAddress = queryParams["gw_address"]
        ?: queryParams["gwAddress"]
        ?: queryParams["gw_address".lowercase()]

    consoleLog(" gw_address LoadingScreen---->>> $gwAddress")

    val gwPort = queryParams["gw_port"]
        ?: queryParams["gwPort"]
        ?: queryParams["gw_port".lowercase()]

    consoleLog(" gw_port LoadingScreen---->>> $gwPort")

    val gwId = queryParams["gw_id"]
        ?: queryParams["gwId"]
        ?: queryParams["gw_id".lowercase()]

    consoleLog(" gw_id LoadingScreen---->>> $gwId")

    val token = remember { randomUuidV4() }

    val authEntity = remember {
        AuthTokenEntity(
            gwAddress = gwAddress ?: "",
            gwPort = gwPort ?: "",
            gwId = gwId ?: ""
        )
    }

    LaunchedEffect(Unit) {
        delay(1500)
        viewModel.loadAuthToken(authEntity)
    }

    LaunchedEffect(state.success, state.error) {
        if (state.success && state.hasUser == true) {
            delay(500)
            onFinished()
        }
    }

    val error = state.error
    if (error.isNotBlank()) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Xato: $error",
                color = Color.Red
            )
        }
    }

    val infinite = rememberInfiniteTransition()
    val scale by infinite.animateFloat(
        initialValue = 0.95f,
        targetValue = 1.06f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        )
    )

    val animatedAlpha by infinite.animateFloat(
        initialValue = 0.6f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        )
    )

    val dot1 by infinite.animateFloat(
        initialValue = 0f, targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(700, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        )
    )
    val dot2 by infinite.animateFloat(
        initialValue = 0f, targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(700, delayMillis = 150, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        )
    )
    val dot3 by infinite.animateFloat(
        initialValue = 0f, targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(700, delayMillis = 300, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        )
    )

    LaunchedEffect(Unit) {
        delay(2200L) // loading davomiyligi (2.2s)
        onFinished()
    }

    Surface(
        modifier = modifier.fillMaxSize(),
        color = Color.White
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Wi-Fi ikonka
            Box(
                modifier = Modifier
                    .size(200.dp)
                    .graphicsLayer {
                        scaleX = scale
                        scaleY = scale
                        alpha = animatedAlpha
                    }
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color(0xFFF7F9FB)),
                contentAlignment = Alignment.Center
            ) {
                if (wifiPainter != null) {
                    Image(
                        painter = wifiPainter,
                        contentDescription = "wifi",
                        modifier = Modifier.size(120.dp)
                    )
                } else {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            painter = painterResource(Res.drawable.pngLoadingIcon),
                            contentDescription = "wifi",
                            modifier = Modifier.size(96.dp),
                            tint = Color(0xFF9AA6B3)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Iltimos kuting, Wi-Fi ga ulanmoqda",
                fontSize = 18.sp,
                color = Color(0xFF0A2540),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Tarmoq bilan bog'lanmoqda. Iltimos biroz kuting...",
                fontSize = 13.sp,
                color = Color(0xFF8A98A6),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(28.dp))

            // Uch nuqtali animatsiya
            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.height(24.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(10.dp)
                        .clip(CircleShape)
                        .background(Color(0xFF0A2540).copy(alpha = 0.25f + 0.75f * dot1))
                )
                Spacer(modifier = Modifier.width(8.dp))
                Box(
                    modifier = Modifier
                        .size(10.dp)
                        .clip(CircleShape)
                        .background(Color(0xFF0A2540).copy(alpha = 0.25f + 0.75f * dot2))
                )
                Spacer(modifier = Modifier.width(8.dp))
                Box(
                    modifier = Modifier
                        .size(10.dp)
                        .clip(CircleShape)
                        .background(Color(0xFF0A2540).copy(alpha = 0.25f + 0.75f * dot3))
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Indeterminate progress strip
            LinearProgressIndicator(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(RoundedCornerShape(6.dp))
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Agar ulanmagan bo'lsa, Wi-Fi sozlamalarini tekshiring",
                fontSize = 12.sp,
                color = Color(0xFFB0B8C3),
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }
    }
}
