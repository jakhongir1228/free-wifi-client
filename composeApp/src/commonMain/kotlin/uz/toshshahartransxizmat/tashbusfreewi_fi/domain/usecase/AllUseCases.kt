package uz.toshshahartransxizmat.tashbusfreewi_fi.domain.usecase

import uz.toshshahartransxizmat.tashbusfreewi_fi.domain.usecase.auth.ConnectUseCase
import uz.toshshahartransxizmat.tashbusfreewi_fi.domain.usecase.auth.SignUpUseCase

data class AllUseCases(
    val signUpUseCase: SignUpUseCase,
    val connectUseCase: ConnectUseCase
)
