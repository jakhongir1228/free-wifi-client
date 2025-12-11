package uz.toshshahartransxizmat.tashbusfreewi_fi.data.network.apiservice

import io.ktor.client.HttpClient
import io.ktor.client.plugins.expectSuccess
import io.ktor.client.request.*
import io.ktor.client.request.forms.submitFormWithBinaryData
import io.ktor.client.statement.*
import io.ktor.http.ContentType
import io.ktor.http.HttpMethod
import io.ktor.http.content.PartData
import io.ktor.http.content.TextContent
import io.ktor.http.contentType
import io.ktor.http.isSuccess
import kotlinx.serialization.builtins.serializer
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.booleanOrNull
import kotlinx.serialization.json.contentOrNull
import kotlinx.serialization.json.intOrNull
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import kotlinx.serialization.serializer
import uz.toshshahartransxizmat.tashbusfreewi_fi.data.model.main.DataSuccess
import uz.toshshahartransxizmat.tashbusfreewi_fi.data.network.response.BaseResponse
import uz.toshshahartransxizmat.tashbusfreewi_fi.data.network.response.RawResponse
import uz.toshshahartransxizmat.tashbusfreewi_fi.share.consoleLog

class ApiService(private val client: HttpClient) {

    companion object {
        lateinit var httpClient: HttpClient
        // Json instance: ignore unknown keys so server extra fields won't break parsing
        val json = Json { ignoreUnknownKeys = true }
    }

    init { httpClient = client }

    private inline fun <reified T> decodeBaseResponse(text: String): BaseResponse<T> {
        val serializer = serializer<BaseResponse<T>>()
        return json.decodeFromString(serializer, text)
    }

    suspend inline fun <reified T> get(
        url: String,
        noinline block: HttpRequestBuilder.() -> Unit = {}
    ): Result<T> {
        return try {
            val resp = httpClient.get(url) {
                block()
            }

            val text = resp.bodyAsText() // safe for all engines
            val response: BaseResponse<T> = json.decodeFromString(serializer(), text)

            if (response.success == true) {
                response.data?.let { Result.success(it) } ?: run {
                    when (T::class) {
                        DataSuccess::class -> Result.success(
                            DataSuccess(
                                message = response.message ?: "SUCCESS",
                                code = response.code ?: 0,
                                error = response.error,
                                success = response.success ?: false,
                                timeout = response.timeout ?: false
                            ) as T
                        )
                        else -> Result.failure(ServerException(response.code ?: -1, response.message ?: "Unknown error"))
                    }
                }
            } else {
                Result.failure(ServerException(response.code, response.message ?: "Unknown error"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend inline fun <reified T, reified R> post(
        url: String,
        body: R,
        noinline block: HttpRequestBuilder.() -> Unit = {}
    ): Result<T> {
        consoleLog("POST request to -------->> $url")
        consoleLog("Request body (toString) -> $body")

        return try {
            val resp = httpClient.post(url) {
                contentType(ContentType.Application.Json)
                setBody(body)
                block()
            }

            // status + actual request url (foydali redirect diagnostikasi)
            consoleLog("Response status = ${resp.status.value}")
            runCatching {
                consoleLog("Resp request url = ${resp.call.request.url}")
            }.onFailure {
                consoleLog("Cannot read resp.call.request.url: ${it.message}")
            }

            val text = resp.bodyAsText()
            consoleLog("Response text:------->> $text")

            // Agar server HTML yoki boshqa non-json qaytarsa -> aniqlash
            val trimmed = text.trimStart()
            if (!trimmed.startsWith("{") && !trimmed.startsWith("[")) {
                consoleLog("Non-JSON response detected (probably redirect/HTML).")
                return Result.failure(ServerException(resp.status.value, "Non-JSON response"))
            }

            // to'g'ri generic deserialization (MUHIM)
            val response: BaseResponse<T> = Json { ignoreUnknownKeys = true }
                .decodeFromString(BaseResponse.serializer(serializer<T>()), text)

            if (response.success == true) {
                response.data?.let { Result.success(it) } ?: run {
                    when (T::class) {
                        DataSuccess::class -> Result.success(
                            DataSuccess(
                                message = response.message ?: "SUCCESS",
                                code = response.code ?: 0,
                                error = response.error,
                                success = response.success ?: false,
                                timeout = response.timeout ?: false
                            ) as T
                        )
                        else -> Result.failure(ServerException(response.code ?: -1, response.message ?: "Unknown error"))
                    }
                }
            } else {
                Result.failure(ServerException(response.code ?: -1, response.message ?: "Unknown error"))
            }
        } catch (e: Exception) {
            e.printStackTrace()
            consoleLog("post() exception: ${e::class.simpleName}: ${e.message}")
            Result.failure(e)
        }
    }


    // ApiService — yangi funksiya
    suspend fun rawPost(url: String, body: String? = null, block: HttpRequestBuilder.() -> Unit = {}): Result<RawResponse> {
        return try {
            val resp = httpClient.request(url) {
                method = HttpMethod.Post
                expectSuccess = false
                if (!body.isNullOrBlank()) {
                    setBody(TextContent(body, ContentType.Application.Json))
                }
                block()
            }
            val status = resp.status.value
            val text = runCatching { resp.bodyAsText() }.getOrDefault("")
            val finalUrl = runCatching { resp.call.request.url.toString() }.getOrDefault(url)
            val headersMap = resp.headers.entries().associate { it.key to it.value }

            Result.success(RawResponse(
                status = status,
                body = text,
                finalUrl = finalUrl,
                headers = headersMap
            ))
        } catch (e: Exception) {
            e.printStackTrace()
            Result.failure(e)
        }
    }

}

class ServerException(
    val code: Int? = null,
    override val message: String?
) : Exception()
