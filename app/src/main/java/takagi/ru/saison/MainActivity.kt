package takagi.ru.saison

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.core.view.WindowCompat
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.rememberNavController
import dagger.hilt.android.AndroidEntryPoint
import takagi.ru.saison.data.local.datastore.ThemeMode
import takagi.ru.saison.ui.navigation.SaisonNavHost
import takagi.ru.saison.ui.theme.SaisonTheme
import takagi.ru.saison.ui.theme.ThemeViewModel
import takagi.ru.saison.util.LocaleHelper
import takagi.ru.saison.util.TimeOfDayHelper

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)

        // 沉浸式（边到边）
        WindowCompat.setDecorFitsSystemWindows(window, false)

        setContent {
            SaisonAppWithTheme()
        }
    }

    override fun attachBaseContext(newBase: Context) {
        // 与原版一致：强制使用中文
        super.attachBaseContext(LocaleHelper.setLocale(newBase, "zh"))
    }
}

@Composable
fun SaisonAppWithTheme() {
    val themeViewModel = hiltViewModel<ThemeViewModel>()
    val currentTheme by themeViewModel.currentTheme.collectAsState()
    val themeMode by themeViewModel.themeMode.collectAsState()
    val useDynamicColor by themeViewModel.useDynamicColor.collectAsState()

    val systemInDarkTheme = isSystemInDarkTheme()

    // 动态时间模式：根据时间段决定配色和明暗
    val timeOfDayConfig = if (themeMode == ThemeMode.AUTO_TIME) {
        TimeOfDayHelper.getCurrentConfig()
    } else {
        null
    }

    val actualTheme = timeOfDayConfig?.theme ?: currentTheme
    val darkTheme = when (themeMode) {
        ThemeMode.FOLLOW_SYSTEM -> systemInDarkTheme
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
        ThemeMode.AUTO_TIME -> timeOfDayConfig?.isDark ?: false
    }

    SaisonTheme(
        seasonalTheme = actualTheme,
        darkTheme = darkTheme,
        dynamicColor = useDynamicColor
    ) {
        val navController = rememberNavController()
        Scaffold(
            contentWindowInsets = WindowInsets(0.dp),
            containerColor = MaterialTheme.colorScheme.background
        ) { innerPadding ->
            SaisonNavHost(
                navController = navController,
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}
