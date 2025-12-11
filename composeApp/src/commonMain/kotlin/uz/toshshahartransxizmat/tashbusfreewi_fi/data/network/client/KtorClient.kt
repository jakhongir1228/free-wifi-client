package uz.toshshahartransxizmat.tashbusfreewi_fi.data.network.client

import io.ktor.client.HttpClient
import io.ktor.client.request.headers
import uz.toshshahartransxizmat.tashbusfreewi_fi.data.model.auth.DataSignUp
import uz.toshshahartransxizmat.tashbusfreewi_fi.data.model.main.DataSuccess
import uz.toshshahartransxizmat.tashbusfreewi_fi.data.network.client.NetworkClient.apiService
import uz.toshshahartransxizmat.tashbusfreewi_fi.data.network.response.RawResponse
import uz.toshshahartransxizmat.tashbusfreewi_fi.domain.model.request.AuthTokenEntity
import uz.toshshahartransxizmat.tashbusfreewi_fi.domain.model.request.SignUpEntity
import uz.toshshahartransxizmat.tashbusfreewi_fi.share.SettingsSource
import uz.toshshahartransxizmat.tashbusfreewi_fi.utils.API_AUTH_TOKEN
import uz.toshshahartransxizmat.tashbusfreewi_fi.utils.API_SIG_UP
import uz.toshshahartransxizmat.tashbusfreewi_fi.utils.BASE_URL

class KtorClient(
    private val client: HttpClient,
    private val settings: SettingsSource
): KtorService {

    override suspend fun postSignUp(entity: SignUpEntity): Result<DataSignUp> {
        val url = BASE_URL + API_SIG_UP

        return apiService.post(url, entity) {
            headers {
                append("Accept", "application/json")
            }
        }
    }

    override suspend fun postAuthToken(entity: AuthTokenEntity): Result<DataSuccess> {
        val url = BASE_URL + API_AUTH_TOKEN

        return apiService.post(url, entity) {
            headers {
                append("Accept", "application/json")
            }
        }
    }

    override suspend fun rawPost(url: String, nothing: Nothing?): Result<RawResponse> {
        return apiService.rawPost(url)
    }
}
