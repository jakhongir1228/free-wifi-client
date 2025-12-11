package uz.toshshahartransxizmat.tashbusfreewi_fi.ui.auth.component

fun formatUzPhone(digitsOnly: String): String {
    // Убираем ведущие 998, если пользователь сам ввёл их или оставляем
    var d = digitsOnly
    // Если пользователь ввёл полный с leading country 998+... (то есть 12 цифр), примем последние 9 как local
    // Принимаем несколько вариантов:
    // - если введено 9 цифр -> считаем как local (operator + subscriber)
    // - если введено 12 цифр и начинается с 998 -> используем tail 9
    if (d.length >= 12 && d.startsWith("998")) {
        d = d.substring(3) // берем последние 9
    } else if (d.length > 9) {
        // если пользователь ввёл больше, возьмем последние 9 цифр
        d = d.takeLast(9)
    }
    // теперь d должно быть <=9
    val p = d.padEnd(9, ' ') // временная, для безопасной подстроки
    val part1 = p.substring(0, 2) // operator (2)
    val part2 = p.substring(2, 5) // next 3
    val part3 = p.substring(5, 7) // next 2
    val part4 = p.substring(7, 9) // last 2

    // если нет цифр — вернуть "+998 "
    val builder = StringBuilder("+998")
    if (d.isEmpty()) return "+998 "
    builder.append(" ")
    builder.append(part1.trim())
    if (d.length >= 2) builder.append(" ")
    if (d.length >= 3) builder.append(part2.trim())
    if (d.length >= 6) builder.append(" ")
    if (d.length >= 6) builder.append(part3.trim())
    if (d.length >= 8) builder.append(" ")
    if (d.length >= 8) builder.append(part4.trim())

    return builder.toString().trimEnd()
}


fun isFullUzPhone(digitsOnly: String): Boolean {
    val d = when {
        digitsOnly.startsWith("998") && digitsOnly.length >= 12 -> digitsOnly.substring(digitsOnly.length - 9)
        digitsOnly.length >= 9 -> digitsOnly.takeLast(9)
        else -> digitsOnly
    }
    return d.length == 9 && d.all { it.isDigit() }
}
