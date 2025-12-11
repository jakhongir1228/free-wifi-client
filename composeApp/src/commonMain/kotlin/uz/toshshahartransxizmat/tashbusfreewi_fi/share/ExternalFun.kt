package uz.toshshahartransxizmat.tashbusfreewi_fi.share

/** Common (platform-agnostic) API: implementatsiyalar actual/JS va actual/Android/desktop kabi modularda bo‘ladi. */
expect fun encodeURIComponentSafe(s: String): String
expect fun decodeURIComponentSafe(s: String): String

/**
 * Brauzerni URLga yo'naltirish — web uchun real navigatsiya, boshqa platformalarda (Android/Desktop)
 * bu funksiya noop yoki mos implement bo'lishi mumkin.
 */
expect fun navigateToUrl(url: String)
