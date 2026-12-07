package takagi.ru.saison.ui.screens.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import takagi.ru.saison.data.local.datastore.SeasonalTheme
import takagi.ru.saison.data.local.datastore.ThemeMode
import takagi.ru.saison.ui.theme.ThemeManager
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val themeManager: ThemeManager
) : ViewModel() {

    val currentTheme: StateFlow<SeasonalTheme> = themeManager.currentTheme
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), SeasonalTheme.DYNAMIC)

    val themeMode: StateFlow<ThemeMode> = themeManager.themeMode
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), ThemeMode.FOLLOW_SYSTEM)

    val useDynamicColor: StateFlow<Boolean> = themeManager.useDynamicColor
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), true)

    fun setTheme(theme: SeasonalTheme) {
        viewModelScope.launch { themeManager.setTheme(theme) }
    }

    fun setThemeMode(mode: ThemeMode) {
        viewModelScope.launch { themeManager.setThemeMode(mode) }
    }

    fun setUseDynamicColor(enabled: Boolean) {
        viewModelScope.launch { themeManager.setUseDynamicColor(enabled) }
    }
}
