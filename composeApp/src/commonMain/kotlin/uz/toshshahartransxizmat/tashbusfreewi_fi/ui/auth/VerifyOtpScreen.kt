package uz.toshshahartransxizmat.tashbusfreewi_fi.ui.auth

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.koin.compose.koinInject
import uz.toshshahartransxizmat.tashbusfreewi_fi.component.dialog.ErrorMessageDialog
import uz.toshshahartransxizmat.tashbusfreewi_fi.domain.model.request.SignUpEntity
import uz.toshshahartransxizmat.tashbusfreewi_fi.share.consoleLog
import uz.toshshahartransxizmat.tashbusfreewi_fi.ui.auth.component.OutlinedOtpCell
import uz.toshshahartransxizmat.tashbusfreewi_fi.ui.auth.viewModel.AuthViewModel

@Composable
fun VerifyOtpScreen(
    gwId: String,
    phone: String,
    hash: String,
    digits: Int = 5, // default 5
    onSuccessNavigate: () -> Unit,
    onResend: () -> Unit,
    onChangePhone: () -> Unit
) {

    val viewModel: AuthViewModel = koinInject()
    val state by viewModel.state.collectAsState()

    consoleLog(" gw_id VerifyOtpScreen---->>> $gwId")

    val focusManager = LocalFocusManager.current
    val coroutineScope = rememberCoroutineScope()

    // State: har katakka string (bitta char)
    val codeChars = remember { mutableStateListOf<String>().apply { repeat(digits) { add("") } } }

    // FocusRequesterlar
    val focusRequesters = remember { List(digits) { FocusRequester() } }

    var canResend by remember { mutableStateOf(false) }
    var secondsLeft by remember { mutableStateOf(60) }

    var showErrorDialog by remember { mutableStateOf(false) }
    var prevVerifySuccess by remember { mutableStateOf(false) }

    // Dastlab birinchi katakka fokus berish
    LaunchedEffect(Unit) {
        // kichik kechikish bilan berganda ishonchli bo'ladi
        delay(120)
        focusRequesters.getOrNull(0)?.requestFocus()
    }

    // resend timer
    LaunchedEffect(key1 = phone) {
        canResend = false
        secondsLeft = 60
        while (secondsLeft > 0) {
            delay(1000)
            secondsLeft--
        }
        canResend = true
    }

    // kuzatish: viewModel state
    LaunchedEffect(state.isLoaded, state.success) {
        if (state.isLoaded && state.success && !prevVerifySuccess) {
            prevVerifySuccess = true
            onSuccessNavigate()
        } else if (!state.isLoaded && state.error.isNotBlank()) {
            showErrorDialog = true
        }
    }

    // to'liq kod (string)
    val code = codeChars.joinToString("")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp, vertical = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(12.dp))
        Text(text = "SMS kodini kiriting", fontSize = 22.sp)
        Spacer(Modifier.height(18.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(top = 6.dp)
        ) {
            for (i in 0 until digits) {
                OutlinedOtpCell(
                    value = codeChars[i],
                    onValueChange = { new ->
                        // new dan faqat oxirgi raqamni olish
                        val digit = new.filter { it.isDigit() }.takeLast(1)
                        if (digit.isNotEmpty()) {
                            // kiritish
                            codeChars[i] = digit
                            // keyingi katakka fokus
                            if (i + 1 < digits) {
                                focusRequesters[i + 1].requestFocus()
                            } else {
                                // oxirgi katak kiritilganda keyboardni yopish mumkin
                                focusManager.clearFocus()
                            }
                        } else {
                            // bo'shatish (delete)
                            codeChars[i] = ""
                            // agar bu katak bo`shlandi va oldingi mavjud bo'lsa -> oldingiga fokus
                            if (i - 1 >= 0) {
                                focusRequesters[i - 1].requestFocus()
                                // optional: oldingi katakni ham bo'shatish
                                // codeChars[i-1] = ""
                            }
                        }
                    },
                    focusRequester = focusRequesters[i],
                    onKeyBackspace = {
                        // Ba'zi platformlarda onKeyEvent ishlamay qolsa, bu fallback bo'ladi
                        if (codeChars[i].isEmpty() && i - 1 >= 0) {
                            codeChars[i - 1] = ""
                            focusRequesters[i - 1].requestFocus()
                        } else {
                            codeChars[i] = ""
                        }
                    }
                )
            }
        }

        Spacer(Modifier.height(16.dp))
        Text("Raqamingizga tasdiqlash qo'ng'irog'i yuborildi.", fontSize = 14.sp, color = Color.Gray)
        Spacer(Modifier.height(8.dp))

        if (!canResend) {
            Text(text = "Davomiyligi: ${secondsLeft}s", color = Color.Gray)
        } else {
            TextButton(onClick = {
                canResend = false
                secondsLeft = 60
                coroutineScope.launch {
                    onResend()
                    while (secondsLeft > 0) {
                        delay(1000)
                        secondsLeft--
                    }
                    canResend = true
                }
            }) {
                Text("Qaytadan yuborish")
            }
        }

        Spacer(Modifier.weight(1f))

        Column(modifier = Modifier.fillMaxWidth()) {
            Button(
                onClick = {
                    if (code.length == digits) {
                        // yuborish: serverga code va hash yuboriladi
                        val signUpEntity = SignUpEntity(
                            username = phone.removePrefix("+"),
                            gatewayId = gwId ?: "unknown",
                            code = code,
                            hash = hash
                        )
                        viewModel.loadSignUp(signUpEntity)
                    } else {
                        // local xabar — kod to'liq emas
                        // siz Toast yoki ErrorMessageDialog ko'rsatishingiz mumkin
                    }
                },
                enabled = code.length == digits && !state.isLoading,
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(if (state.isLoading) "Tekshirilmoqda..." else "Tasdiqlash")
            }

            Spacer(Modifier.height(12.dp))

            OutlinedButton(
                onClick = { onChangePhone() },
                modifier = Modifier.fillMaxWidth().height(52.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Boshqa telefon raqam")
            }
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
