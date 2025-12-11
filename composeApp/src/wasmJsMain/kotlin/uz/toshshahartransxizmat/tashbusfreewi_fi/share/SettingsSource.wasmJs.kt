package uz.toshshahartransxizmat.tashbusfreewi_fi.share

import kotlinx.browser.window
import org.w3c.dom.Storage

class WebSettingsSource : SettingsSource {
    private val storage: Storage? = runCatching {
        window.localStorage
    }.getOrNull()

    private val inMemory = mutableMapOf<String, String?>()

    override fun saveValue(key: String, value: String?) {
        try {
            if (storage != null) {
                if (value == null) {
                    storage.removeItem(key)
                } else {
                    storage.setItem(key, value)
                }
            } else {
                inMemory[key] = value
            }
        } catch (t: Throwable) {
            inMemory[key] = value
        }
    }

    override fun getValue(key: String): String? {
        return try {
            if (storage != null) {
                storage.getItem(key)
            } else {
                inMemory[key]
            }
        } catch (t: Throwable) {
            inMemory[key]
        }
    }

    override fun removeValue(key: String): String? {
        return try {
            val prev = if (storage != null) storage.getItem(key) else inMemory[key]
            if (storage != null) {
                storage.removeItem(key)
            } else {
                inMemory.remove(key)
            }
            prev
        } catch (t: Throwable) {
            inMemory.remove(key)
        }
    }
}

actual fun getSettingsSource(): SettingsSource = WebSettingsSource()

