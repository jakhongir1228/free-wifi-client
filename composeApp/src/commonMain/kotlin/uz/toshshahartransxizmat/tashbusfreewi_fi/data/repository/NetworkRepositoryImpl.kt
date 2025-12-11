package uz.toshshahartransxizmat.tashbusfreewi_fi.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import uz.toshshahartransxizmat.tashbusfreewi_fi.data.mapper.toConnectData
import uz.toshshahartransxizmat.tashbusfreewi_fi.data.mapper.toSignUpData
import uz.toshshahartransxizmat.tashbusfreewi_fi.data.network.client.KtorService
import uz.toshshahartransxizmat.tashbusfreewi_fi.domain.model.request.AuthTokenEntity
import uz.toshshahartransxizmat.tashbusfreewi_fi.domain.model.request.SignUpEntity
import uz.toshshahartransxizmat.tashbusfreewi_fi.domain.model.response.ConnectData
import uz.toshshahartransxizmat.tashbusfreewi_fi.domain.model.response.SignUpData
import uz.toshshahartransxizmat.tashbusfreewi_fi.domain.repository.NetworkRepository

class NetworkRepositoryImpl(
    private val ktorService: KtorService
) : NetworkRepository {
    override suspend fun postSignUp(entity: SignUpEntity): Flow<Result<SignUpData>> = flow{
        val r = ktorService.postSignUp(entity)
        emit(r.map { it.toSignUpData() })
    }

    override suspend fun postConnect(entity: AuthTokenEntity): Flow<Result<ConnectData>> = flow{
        val r = ktorService.postAuthToken(entity)
        emit(r.map { it.toConnectData() })
    }
}