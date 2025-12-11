package uz.toshshahartransxizmat.tashbusfreewi_fi

class Greeting {
    private val platform = getPlatform()

    fun greet(): String {
        return "Hello, ${platform.name}!"
    }
}