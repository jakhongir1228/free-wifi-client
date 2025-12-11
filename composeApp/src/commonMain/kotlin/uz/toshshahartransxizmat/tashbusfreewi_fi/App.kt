package uz.toshshahartransxizmat.tashbusfreewi_fi

import androidx.compose.material3.*
import androidx.compose.runtime.*
import uz.toshshahartransxizmat.tashbusfreewi_fi.navigation.NavHost
import uz.toshshahartransxizmat.tashbusfreewi_fi.navigation.Screen
import uz.toshshahartransxizmat.tashbusfreewi_fi.navigation.rememberNavigator
import uz.toshshahartransxizmat.tashbusfreewi_fi.ui.auth.AdScreen
import uz.toshshahartransxizmat.tashbusfreewi_fi.ui.auth.ConnectedScreen
import uz.toshshahartransxizmat.tashbusfreewi_fi.ui.auth.LoadingScreen
import uz.toshshahartransxizmat.tashbusfreewi_fi.ui.auth.LogoScreen
import uz.toshshahartransxizmat.tashbusfreewi_fi.ui.auth.PhoneEntryScreen
import uz.toshshahartransxizmat.tashbusfreewi_fi.ui.auth.SuccessScreen
import uz.toshshahartransxizmat.tashbusfreewi_fi.ui.auth.VerifyOtpScreen

@Composable
fun App(initialQueryParams: Map<String, String> = emptyMap()) {
    MaterialTheme {
        val nav = rememberNavigator(Screen.Logo)

        NavHost(navigator = nav) { screen, navigator ->
            when (screen) {
                is Screen.Logo -> {
                    LogoScreen(
                        queryParams = initialQueryParams,
                        onNext = { gwId->
                            navigator.push(Screen.PhoneEntry(gwId = gwId))
                        }
                    )
                }

                is Screen.PhoneEntry -> {
                    PhoneEntryScreen(
                        gwId = screen.gwId,
                        onNavigateToVerify = { phone, hash, gwId->
                            navigator.push(Screen.VerifyOtp(phone = phone, hash = hash, gwId = gwId, digits = 5))
                        }
                    )
                }

                is Screen.VerifyOtp -> {
                    VerifyOtpScreen(
                        gwId = screen.gwId,
                        phone = screen.phone,
                        hash = screen.hash,
                        digits = screen.digits,
                        onSuccessNavigate = { navigator.push(Screen.Connected) },
                        onResend = { /* qayta yuborish uchun viewModel.loadSignUp(...) yoki alohida usecase */ },
                        onChangePhone = { navigator.pop() }
                    )
                }

                is Screen.Connected -> {
                    ConnectedScreen(
                        onEnterInternet = {
                            navigator.push(Screen.Ad)
                        }
                    )
                }

                is Screen.Ad -> {
                    AdScreen(onFinished = {
                        navigator.push(Screen.Loading)
                    }, adResName = "ad_image_placeholder")
                }

                is Screen.Loading -> {
                    LoadingScreen(
                        queryParams = initialQueryParams,
                        onFinished = {
                            navigator.push(Screen.Success)
                        }
                    )
                }


                is Screen.Success -> {
                    SuccessScreen(onBack = { navigator.clearAndPush(Screen.Logo) })
                }
            }
        }
    }
}
