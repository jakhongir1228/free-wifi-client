package uz.toshshahartransxizmat.tashbusfreewi_fi.data.network.response

data class RawResponse(
    val status: Int,
    val body: String,
    val finalUrl: String,
    val headers: Map<String, List<String>>
)
