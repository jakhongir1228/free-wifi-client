package uz.toshshahartransxizmat.tashbusfreewi_fi.data.network.client

import io.ktor.client.HttpClient
import uz.toshshahartransxizmat.tashbusfreewi_fi.data.network.apiservice.ApiService
import uz.toshshahartransxizmat.tashbusfreewi_fi.share.createHttpClient

object NetworkClient {
    val httpClient: HttpClient by lazy { createHttpClient() }
    val apiService: ApiService by lazy { ApiService(httpClient) }
}