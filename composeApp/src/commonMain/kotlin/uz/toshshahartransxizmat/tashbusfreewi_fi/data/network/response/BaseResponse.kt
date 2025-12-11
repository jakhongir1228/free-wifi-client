package uz.toshshahartransxizmat.tashbusfreewi_fi.data.network.response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class BaseResponse<T>(
    @SerialName("data") val data: T? = null,
    @SerialName("message") val message: String? = null,
    @SerialName("code") val code: Int? = null,
    @SerialName("error") val error: String? = null,
    @SerialName("timeout") val timeout: Boolean? = null,
    @SerialName("success") val success: Boolean? = null,
    @SerialName("debugMessage") val debugMessage: Boolean? = null
)
