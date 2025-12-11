package uz.toshshahartransxizmat.tashbusfreewi_fi.domain.usecase.auth

import kotlinx.coroutines.flow.Flow
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject
import uz.toshshahartransxizmat.tashbusfreewi_fi.domain.model.request.AuthTokenEntity
import uz.toshshahartransxizmat.tashbusfreewi_fi.domain.model.response.ConnectData
import uz.toshshahartransxizmat.tashbusfreewi_fi.domain.repository.NetworkRepository
import uz.toshshahartransxizmat.tashbusfreewi_fi.domain.usecase.BaseUseCase

typealias ConnectBaseUseCase = BaseUseCase<AuthTokenEntity, Flow<Result<ConnectData>>>

class ConnectUseCase : KoinComponent, ConnectBaseUseCase {
    private val repository: NetworkRepository by inject()

    override suspend fun invoke(parameter: AuthTokenEntity): Flow<Result<ConnectData>> {
        return repository.postConnect(parameter)
    }
}
