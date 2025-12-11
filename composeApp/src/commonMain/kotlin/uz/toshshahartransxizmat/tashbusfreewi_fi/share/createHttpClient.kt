package uz.toshshahartransxizmat.tashbusfreewi_fi.share

import io.ktor.client.HttpClient

expect fun createHttpClient(): HttpClient

expect fun Throwable.isNetworkException(): Boolean