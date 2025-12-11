package uz.toshshahartransxizmat.tashbusfreewi_fi.domain.model.request

import kotlinx.serialization.Serializable

@Serializable
data class AuthTokenEntity(
    val gwAddress: String,
    val gwPort: String,
    val gwId: String
)
