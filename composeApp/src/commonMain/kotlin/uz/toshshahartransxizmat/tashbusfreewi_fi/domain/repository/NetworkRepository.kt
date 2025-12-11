package uz.toshshahartransxizmat.tashbusfreewi_fi.domain.repository

import kotlinx.coroutines.flow.Flow
import uz.toshshahartransxizmat.tashbusfreewi_fi.domain.model.request.AuthTokenEntity
import uz.toshshahartransxizmat.tashbusfreewi_fi.domain.model.request.SignUpEntity
import uz.toshshahartransxizmat.tashbusfreewi_fi.domain.model.response.ConnectData
import uz.toshshahartransxizmat.tashbusfreewi_fi.domain.model.response.SignUpData

interface NetworkRepository {
    suspend fun postSignUp(entity: SignUpEntity): Flow<Result<SignUpData>>
    suspend fun postConnect(entity: AuthTokenEntity): Flow<Result<ConnectData>>
}