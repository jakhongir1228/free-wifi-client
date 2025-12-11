package uz.toshshahartransxizmat.tashbusfreewi_fi.domain.model.response

data class ConnectData(
    val message: String,
    val code: Int,
    val error: String?,
    val success: Boolean,
    val timeout: Boolean
)
