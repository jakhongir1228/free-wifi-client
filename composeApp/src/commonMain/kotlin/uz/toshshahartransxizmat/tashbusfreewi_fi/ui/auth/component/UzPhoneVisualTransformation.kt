package uz.toshshahartransxizmat.tashbusfreewi_fi.ui.auth.component

import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.input.OffsetMapping
import androidx.compose.ui.text.input.TransformedText
import androidx.compose.ui.text.input.VisualTransformation

class UzPhoneVisualTransformation : VisualTransformation {
    override fun filter(text: AnnotatedString): TransformedText {
        val original = text.text.filter { it.isDigit() }

        val visibleDigits = when {
            original.startsWith("998") && original.length >= 12 -> original.takeLast(9)
            original.length > 9 -> original.takeLast(9)
            else -> original
        }

        val formattedBuilder = StringBuilder()
        val digitPositions = mutableListOf<Int>()

        formattedBuilder.append("+998")
        var curIndex = formattedBuilder.length
        if (visibleDigits.isNotEmpty()) {
            formattedBuilder.append(' ')
            curIndex += 1
        }

        fun appendDigit(ch: Char) {
            digitPositions.add(formattedBuilder.length)
            formattedBuilder.append(ch)
        }

        for (i in 0 until minOf(2, visibleDigits.length)) {
            appendDigit(visibleDigits[i])
        }
        if (visibleDigits.length >= 3) formattedBuilder.append(' ')
        // next up to 3 digits
        for (i in 2 until minOf(5, visibleDigits.length)) {
            appendDigit(visibleDigits[i])
        }
        if (visibleDigits.length >= 6) formattedBuilder.append(' ')
        // next up to 2 digits
        for (i in 5 until minOf(7, visibleDigits.length)) {
            appendDigit(visibleDigits[i])
        }
        if (visibleDigits.length >= 8) formattedBuilder.append(' ')
        // last up to 2 digits
        for (i in 7 until minOf(9, visibleDigits.length)) {
            appendDigit(visibleDigits[i])
        }

        val formatted = formattedBuilder.toString().trimEnd()

        val visibleLen = visibleDigits.length
        val originalStartIndex = original.length - visibleLen

        val originalToFormatted = IntArray(visibleLen + 1)
        val prefixPos = formatted.indexOfFirst { it == ' ' } // finds space after +998
        val startFormattedPos = if (prefixPos >= 0) prefixPos + 1 else 4 // fallback
        val beforeFirstDigitPos = if (digitPositions.isNotEmpty()) digitPositions[0] else formatted.length

        originalToFormatted[0] = beforeFirstDigitPos
        for (i in 1..visibleLen) {
            val prevDigitPos = digitPositions.getOrNull(i - 1) ?: formatted.length
            originalToFormatted[i] = prevDigitPos + 1
        }

        val offsetMapping = object : OffsetMapping {
            override fun originalToTransformed(offset: Int): Int {
                val visibleIndex = when {
                    offset <= originalStartIndex -> 0
                    offset >= original.length -> visibleLen
                    else -> (offset - originalStartIndex).coerceIn(0, visibleLen)
                }
                return originalToFormatted[visibleIndex].coerceIn(0, formatted.length)
            }

            override fun transformedToOriginal(offset: Int): Int {
                // We need to find the maximum i such that originalToFormatted[i] <= offset
                var i = 0
                for (idx in 0 until originalToFormatted.size) {
                    if (originalToFormatted[idx] <= offset) i = idx
                    else break
                }
                // map back to original caret: originalStartIndex + i
                val origCaret = (originalStartIndex + i).coerceIn(0, original.length)
                return origCaret
            }
        }

        return TransformedText(AnnotatedString(formatted), offsetMapping)
    }
}
