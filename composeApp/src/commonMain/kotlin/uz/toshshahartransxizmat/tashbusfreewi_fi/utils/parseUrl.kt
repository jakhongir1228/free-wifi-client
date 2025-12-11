package uz.toshshahartransxizmat.tashbusfreewi_fi.utils

data class ParsedUrl(
    val protocol: String,
    val host: String,
    val port: Int?,
    val path: String
)

fun parseUrl(url: String): ParsedUrl {
    // example: http://192.168.80.1:2060/wifidog/auth
    val protocolEnd = url.indexOf("://")
    val protocol = url.substring(0, protocolEnd)

    val remainder = url.substring(protocolEnd + 3)

    val slashIndex = remainder.indexOf("/")
    val hostPort = if (slashIndex != -1) remainder.substring(0, slashIndex) else remainder

    val path = if (slashIndex != -1) remainder.substring(slashIndex) else ""

    val colonIndex = hostPort.indexOf(":")

    val host = if (colonIndex != -1) hostPort.substring(0, colonIndex) else hostPort
    val port = if (colonIndex != -1) hostPort.substring(colonIndex + 1).toIntOrNull() else null

    return ParsedUrl(protocol, host, port, path)
}
