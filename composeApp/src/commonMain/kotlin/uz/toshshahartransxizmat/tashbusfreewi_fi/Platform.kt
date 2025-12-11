package uz.toshshahartransxizmat.tashbusfreewi_fi

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform