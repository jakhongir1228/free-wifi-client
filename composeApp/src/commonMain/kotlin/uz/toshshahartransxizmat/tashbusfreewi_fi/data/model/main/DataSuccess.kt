package uz.toshshahartransxizmat.tashbusfreewi_fi.data.model.main

import kotlinx.serialization.Serializable

@Serializable
data class DataSuccess(
    val message: String,
    val code: Int,
    val error: String?,
    val success: Boolean,
    val timeout: Boolean
)
