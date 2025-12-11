package uz.toshshahartransxizmat.tashbusfreewi_fi.utils

import kotlinx.serialization.encodeToString
import kotlin.io.encoding.Base64
import kotlin.io.encoding.ExperimentalEncodingApi

@OptIn(ExperimentalEncodingApi::class)
fun basicAuthHeader(username: String, password: String): String {
    val raw = "$username:$password"
    val encoded = Base64.encode(raw.encodeToByteArray())
    return "Basic $encoded"
}
