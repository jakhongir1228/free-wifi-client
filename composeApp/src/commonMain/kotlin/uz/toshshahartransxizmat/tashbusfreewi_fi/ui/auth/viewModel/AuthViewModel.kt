package uz.toshshahartransxizmat.tashbusfreewi_fi.ui.auth.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import uz.toshshahartransxizmat.tashbusfreewi_fi.data.network.apiservice.ServerException
import uz.toshshahartransxizmat.tashbusfreewi_fi.data.network.client.KtorService
import uz.toshshahartransxizmat.tashbusfreewi_fi.data.network.response.RawResponse
import uz.toshshahartransxizmat.tashbusfreewi_fi.domain.model.request.AuthTokenEntity
import uz.toshshahartransxizmat.tashbusfreewi_fi.domain.model.request.SignUpEntity
import uz.toshshahartransxizmat.tashbusfreewi_fi.domain.usecase.AllUseCases
import uz.toshshahartransxizmat.tashbusfreewi_fi.share.consoleLog
import uz.toshshahartransxizmat.tashbusfreewi_fi.share.isNetworkException
import uz.toshshahartransxizmat.tashbusfreewi_fi.ui.auth.state.AuthState

class AuthViewModel (
    private val useCases: AllUseCases,
    private val ktorService: KtorService
): ViewModel() {

    private val _state = MutableStateFlow(AuthState())
    val state get() = _state.asStateFlow()


    fun loadSignUp(signUpEntity: SignUpEntity) {
        viewModelScope.launch {
            useCases.signUpUseCase(signUpEntity)
                .onStart {
                    _state.update { it.copy(isLoading = true, isLoaded = false, error = "") }
                }
                .collectLatest { result ->
                    result.onSuccess { signUpData ->
                        // update registerData in state
                        _state.update {
                            it.copy(
                                isLoading = false,
                                signUpData = signUpData,
                                isLoaded = true,
                                success = true,
                                error = ""
                            )
                        }
                    }.onFailure { throwable ->
                        val errMsg = when {
                            throwable is ServerException -> throwable.message ?: "Server error"
                            throwable.isNetworkException() -> "-1009"
                            else -> "502"
                        }
                        _state.update {
                            it.copy(
                                isLoading = false,
                                isLoaded = false,
                                success = false,
                                error = errMsg
                            )
                        }
                    }
                }
        }
    }

    fun loadAuthToken(authTokenEntity: AuthTokenEntity) {
        viewModelScope.launch {
            useCases.connectUseCase(authTokenEntity)
                .onStart {
                    _state.update { it.copy(isLoading = true, isLoaded = false, error = "") }
                }
                .collectLatest { result ->
                    result.onSuccess { connectData ->
                        _state.update {
                            it.copy(
                                isLoading = false,
                                connectData = connectData,
                                isLoaded = true,
                                success = true,
                                hasUser = true,
                                error = ""
                            )
                        }
                    }.onFailure { throwable ->
                        val errMsg = when {
                            throwable is ServerException -> throwable.message ?: "Server error"
                            throwable.isNetworkException() -> "-1009"
                            else -> "502"
                        }
                        _state.update {
                            it.copy(
                                isLoading = false,
                                isLoaded = false,
                                success = false,
                                hasUser = false,
                                error = errMsg
                            )
                        }
                    }
                }
        }
    }

    fun clearError() {
        _state.update {
            it.copy(error = "")
        }
    }
}
