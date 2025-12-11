package uz.toshshahartransxizmat.tashbusfreewi_fi.data.model.auth

import kotlinx.serialization.Serializable

@Serializable
data class DataSignUp(
    val hash: String?,
    val sentOtp: Boolean
)
