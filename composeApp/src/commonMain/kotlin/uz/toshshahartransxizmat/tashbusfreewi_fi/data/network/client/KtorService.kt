package uz.toshshahartransxizmat.tashbusfreewi_fi.data.network.client

import uz.toshshahartransxizmat.tashbusfreewi_fi.data.model.auth.DataSignUp
import uz.toshshahartransxizmat.tashbusfreewi_fi.data.model.main.DataSuccess
import uz.toshshahartransxizmat.tashbusfreewi_fi.data.network.response.RawResponse
import uz.toshshahartransxizmat.tashbusfreewi_fi.domain.model.request.AuthTokenEntity
import uz.toshshahartransxizmat.tashbusfreewi_fi.domain.model.request.SignUpEntity

interface KtorService {
    suspend fun postSignUp(entity: SignUpEntity): Result<DataSignUp>
    suspend fun postAuthToken(entity: AuthTokenEntity): Result<DataSuccess>
    suspend fun rawPost(url: String, nothing: Nothing?): Result<RawResponse>
}
