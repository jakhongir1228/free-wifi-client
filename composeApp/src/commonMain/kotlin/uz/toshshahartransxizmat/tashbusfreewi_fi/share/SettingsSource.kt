package uz.toshshahartransxizmat.tashbusfreewi_fi.share

interface SettingsSource {
    fun saveValue(key: String, value: String?)
    fun getValue(key: String): String?
    fun removeValue(key: String): String?
}

expect fun getSettingsSource(): SettingsSource