package uz.toshshahartransxizmat.tashbusfreewi_fi.domain.usecase.auth

import kotlinx.coroutines.flow.Flow
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject
import uz.toshshahartransxizmat.tashbusfreewi_fi.domain.model.request.SignUpEntity
import uz.toshshahartransxizmat.tashbusfreewi_fi.domain.model.response.SignUpData
import uz.toshshahartransxizmat.tashbusfreewi_fi.domain.repository.NetworkRepository
import uz.toshshahartransxizmat.tashbusfreewi_fi.domain.usecase.BaseUseCase
import kotlin.getValue


typealias SignUpBaseUseCase = BaseUseCase<SignUpEntity, Flow<Result<SignUpData>>>

class SignUpUseCase : KoinComponent, SignUpBaseUseCase {
    private val repository: NetworkRepository by inject()

    override suspend fun invoke(parameter: SignUpEntity): Flow<Result<SignUpData>> {
        return repository.postSignUp(parameter)
    }
}
