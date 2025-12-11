package uz.toshshahartransxizmat.tashbusfreewi_fi.navigation

import androidx.compose.animation.AnimatedContent
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier

// 1) ekranlarni sealed-class orqali aniqlash
sealed class Screen {
    object Logo : Screen()
    data class PhoneEntry(val gwId: String) : Screen()
    data class VerifyOtp(val phone: String, val hash: String, val gwId: String, val digits: Int = 5) : Screen()
    object Connected : Screen()
    object Ad : Screen()
    object Loading : Screen()
    object Success : Screen()
}

class Navigator(initial: Screen = Screen.Logo) {
    private val _stack: SnapshotStateList<Screen> = mutableStateListOf(initial)
    val stack: List<Screen> get() = _stack

    val current: Screen get() = _stack.last()

    fun push(screen: Screen) {
        _stack.add(screen)
    }

    fun pop() {
        if (_stack.size > 1) _stack.removeAt(_stack.lastIndex)
    }

    fun replace(screen: Screen) {
        _stack[_stack.lastIndex] = screen
    }

    fun clearAndPush(screen: Screen) {
        _stack.clear()
        _stack.add(screen)
    }
}

@Composable
fun rememberNavigator(initial: Screen = Screen.Logo): Navigator {
    return remember { Navigator(initial) }
}

@Composable
fun NavHost(navigator: Navigator, modifier: Modifier = Modifier, content: @Composable (Screen, Navigator) -> Unit) {
    AnimatedContent(targetState = navigator.current, modifier = modifier) { screen ->
        content(screen, navigator)
    }
}
