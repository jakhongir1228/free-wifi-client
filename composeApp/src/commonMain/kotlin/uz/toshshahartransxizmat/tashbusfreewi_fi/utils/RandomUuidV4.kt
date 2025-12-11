package uz.toshshahartransxizmat.tashbusfreewi_fi.utils

import kotlin.random.Random

// RFC4122 v4 ga mos kelishga harakat qiluvchi generator (commonMainda ishlaydi)
fun randomUuidV4(): String {
    val rnd = Random.Default
    val bytes = ByteArray(16) { rnd.nextInt(0, 256).toByte() }

    // set version = 4 (0100)
    bytes[6] = ((bytes[6].toInt() and 0x0F) or 0x40).toByte()
    // set variant = 10xx
    bytes[8] = ((bytes[8].toInt() and 0x3F) or 0x80).toByte()

    fun Byte.toHex(): String {
        val v = this.toInt() and 0xFF
        return v.toString(16).padStart(2, '0')
    }

    val s = bytes.joinToString(separator = "") { it.toHex() }
    return buildString {
        append(s.substring(0, 8)); append('-')
        append(s.substring(8, 12)); append('-')
        append(s.substring(12, 16)); append('-')
        append(s.substring(16, 20)); append('-')
        append(s.substring(20, 32))
    }
}
