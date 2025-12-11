package uz.toshshahartransxizmat.tashbusfreewi_fi.di

import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module
import uz.toshshahartransxizmat.tashbusfreewi_fi.data.network.client.KtorClient
import uz.toshshahartransxizmat.tashbusfreewi_fi.data.network.client.KtorService
import uz.toshshahartransxizmat.tashbusfreewi_fi.data.repository.NetworkRepositoryImpl
import uz.toshshahartransxizmat.tashbusfreewi_fi.domain.repository.NetworkRepository
import uz.toshshahartransxizmat.tashbusfreewi_fi.domain.usecase.AllUseCases
import uz.toshshahartransxizmat.tashbusfreewi_fi.domain.usecase.auth.ConnectUseCase
import uz.toshshahartransxizmat.tashbusfreewi_fi.domain.usecase.auth.SignUpUseCase
import uz.toshshahartransxizmat.tashbusfreewi_fi.share.SettingsSource
import uz.toshshahartransxizmat.tashbusfreewi_fi.share.createHttpClient
import uz.toshshahartransxizmat.tashbusfreewi_fi.share.getSettingsSource
import uz.toshshahartransxizmat.tashbusfreewi_fi.ui.auth.viewModel.AuthViewModel

val appModule = module {
    single {
        createHttpClient()
    }

    single<SettingsSource> {
        getSettingsSource()
    }

    factory<KtorService> {
        KtorClient(client = get(), settings = get())
    }

    singleOf(::NetworkRepositoryImpl){
        bind<NetworkRepository>()
    }

    factory {
        AllUseCases(
            signUpUseCase = SignUpUseCase(),
            connectUseCase = ConnectUseCase()
        )
    }

    factory {
        AuthViewModel(useCases = get(), ktorService = get())
    }
}