package uz.toshshahartransxizmat.tashbusfreewi_fi.share

import io.ktor.client.HttpClient
import io.ktor.client.engine.js.Js
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.request.header
import io.ktor.http.ContentType
import io.ktor.http.contentType

actual fun createHttpClient(): HttpClient = HttpClient(Js) {
    defaultRequest {
        header("Accept", "application/json")
        contentType(ContentType.Application.Json)
    }
}

actual fun Throwable.isNetworkException(): Boolean {
    TODO("Not yet implemented")
}