package uz.toshshahartransxizmat.tashbusfreewi_fi.ui.auth.state

import uz.toshshahartransxizmat.tashbusfreewi_fi.domain.model.response.ConnectData
import uz.toshshahartransxizmat.tashbusfreewi_fi.domain.model.response.SignUpData

data class AuthState(
    val isLoading: Boolean = false,
    val error: String = "",
    val isLoaded: Boolean = false,
    val success: Boolean = false,
    val hasUser: Boolean? = null,
    val signUpData: SignUpData? = null,
    val connectData: ConnectData? = null,
)
