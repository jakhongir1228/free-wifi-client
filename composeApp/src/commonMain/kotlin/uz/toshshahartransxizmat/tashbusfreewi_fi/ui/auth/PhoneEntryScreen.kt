package uz.toshshahartransxizmat.tashbusfreewi_fi.ui.auth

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
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.koin.compose.koinInject
import uz.toshshahartransxizmat.tashbusfreewi_fi.component.dialog.ErrorMessageDialog
import uz.toshshahartransxizmat.tashbusfreewi_fi.domain.model.request.SignUpEntity
import uz.toshshahartransxizmat.tashbusfreewi_fi.share.consoleLog
import uz.toshshahartransxizmat.tashbusfreewi_fi.ui.auth.component.PhoneNumberInput
import uz.toshshahartransxizmat.tashbusfreewi_fi.ui.auth.component.formatUzPhone
import uz.toshshahartransxizmat.tashbusfreewi_fi.ui.auth.component.isFullUzPhone
import uz.toshshahartransxizmat.tashbusfreewi_fi.ui.auth.viewModel.AuthViewModel

@Composable
fun PhoneEntryScreen(
    gwId: String,
    onNavigateToVerify: (String, String, String) -> Unit
) {
    val viewModel: AuthViewModel = koinInject()
    val state by viewModel.state.collectAsState()


    consoleLog(" gw_id PhoneEntryScreen---->>> $gwId")

    val focusManager = LocalFocusManager.current

    var checked by remember { mutableStateOf(true) }

    var rawDigits by remember { mutableStateOf("") }
    val full = remember(rawDigits) { isFullUzPhone(rawDigits) }

    var showErrorDialog by remember { mutableStateOf(false) }
    var prevLoaded by remember { mutableStateOf(false) }

    // Kuzatamiz: agar request muvaffaqiyatli bo'lsa va avval muvaffaqiyat bo'lmagan bo'lsa -> navigate
    LaunchedEffect(state.isLoaded, state.success, state.signUpData) {
        if (state.isLoaded && state.success && state.signUpData != null && !prevLoaded) {
            prevLoaded = true
            // agar server sentOtp==true -> ochamiz VerifyOtp
            val normalized = when {
                rawDigits.startsWith("998") && rawDigits.length >= 12 -> "+" + rawDigits.takeLast(12)
                rawDigits.length == 9 -> "+998$rawDigits"
                rawDigits.length == 12 -> "+" + rawDigits.takeLast(12)
                else -> "+998" + rawDigits.takeLast(9)
            }
            onNavigateToVerify(normalized, state.signUpData?.hash!!, gwId)
        } else if (!state.isLoaded && state.error.isNotBlank()) {
            // show dialog once
            showErrorDialog = true
        }
    }
    Box(modifier = Modifier
        .fillMaxSize()
        .padding(0.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 24.dp),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(12.dp))

            Text(
                text = "Telefon raqamingizni kiriting",
                fontSize = 22.sp,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(Modifier.height(16.dp))

            PhoneNumberInput(
                rawDigits = rawDigits,
                onValueChange = { newRaw -> rawDigits = newRaw },
                modifier = Modifier.fillMaxWidth(),
                placeholder = "+998 90 000 00 00",
                isError = !full && rawDigits.isNotEmpty() && rawDigits.length > 9
            )

            Spacer(Modifier.height(8.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Checkbox(checked = checked, onCheckedChange = { checked = it })
                Spacer(Modifier.width(8.dp))
                Text(
                    text = "Men TOSHSHAHARTRANSXIZMAT AJ hamkorlaridan telekommunikatsiya tarmoqlari orqali axborot va reklama SMS-xabarlarini olishga roziman",
                    fontSize = 12.sp,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(Modifier.height(80.dp))
        }

        val enabled = full && checked

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .background(Color.Transparent)
                .padding(horizontal = 24.dp, vertical = 18.dp)
        ) {
            val enabled = full
            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp),
                onClick = {
                    val normalized = when {
                        rawDigits.startsWith("998") && rawDigits.length >= 12 -> "+" + rawDigits.takeLast(12)
                        rawDigits.length == 9 -> "+998$rawDigits"
                        rawDigits.length == 12 -> "+" + rawDigits.takeLast(12)
                        else -> "+998" + rawDigits.takeLast(9)
                    }

                    val signUpEntity = SignUpEntity(
                        username = normalized.removePrefix("+"),
                        gatewayId = gwId ?: "unknown",
                        code = "", // birinchi qadamda bo'sh
                        hash = ""
                    )
                    prevLoaded = false
                    viewModel.loadSignUp(signUpEntity)
                    consoleLog("gatewayId ----> $gwId")
                },
                enabled = enabled && !state.isLoading
            ) {
                Text(text = if (state.isLoading) "Yuborilmoqda..." else "SMS kod olish")
            }
        }
        if (showErrorDialog) {
            ErrorMessageDialog(
                message = state.error,
                onDismiss = {
                    showErrorDialog = false
                    viewModel.clearError()
                }
            )
        }
    }
}
