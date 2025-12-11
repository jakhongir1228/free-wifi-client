package uz.toshshahartransxizmat.tashbusfreewi_fi.domain.model.request

import kotlinx.serialization.Serializable

@Serializable
data class SignUpEntity(
    val username: String,
    val gatewayId: String,
    val code: String = "",
    val hash: String = ""
)
