package uz.toshshahartransxizmat.tashbusfreewi_fi.data.mapper

import uz.toshshahartransxizmat.tashbusfreewi_fi.data.model.auth.DataSignUp
import uz.toshshahartransxizmat.tashbusfreewi_fi.data.model.main.DataSuccess
import uz.toshshahartransxizmat.tashbusfreewi_fi.domain.model.response.ConnectData
import uz.toshshahartransxizmat.tashbusfreewi_fi.domain.model.response.SignUpData

fun DataSignUp.toSignUpData(): SignUpData {
    return SignUpData(
        hash = this.hash,
        sentOtp = this.sentOtp
    )
}

fun DataSuccess.toConnectData(): ConnectData{
    return ConnectData(
        message = message,
        code = code,
        error = error,
        success = success,
        timeout = timeout
    )
}
