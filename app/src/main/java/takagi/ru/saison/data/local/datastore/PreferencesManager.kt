package takagi.ru.saison.data.local.datastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "saison_preferences")

/**
 * 仅保存外观相关偏好（主题、深色模式、动态取色）。
 */
@Singleton
class PreferencesManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val dataStore = context.dataStore

    private object PreferencesKeys {
        val THEME = stringPreferencesKey("theme")
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val IS_DARK_MODE = booleanPreferencesKey("is_dark_mode") // 兼容旧版本数据
        val USE_DYNAMIC_COLOR = booleanPreferencesKey("use_dynamic_color")
    }

    val themePreferences: Flow<ThemePreferences> = dataStore.data
        .catch { exception ->
            if (exception is IOException) emit(emptyPreferences()) else throw exception
        }
        .map { preferences ->
            val themeModeString = preferences[PreferencesKeys.THEME_MODE]
            val themeMode = if (themeModeString != null) {
                ThemeMode.fromString(themeModeString)
            } else {
                when (preferences[PreferencesKeys.IS_DARK_MODE]) {
                    true -> ThemeMode.DARK
                    false -> ThemeMode.LIGHT
                    null -> ThemeMode.FOLLOW_SYSTEM
                }
            }

            val theme = try {
                SeasonalTheme.valueOf(preferences[PreferencesKeys.THEME] ?: SeasonalTheme.DYNAMIC.name)
            } catch (e: IllegalArgumentException) {
                SeasonalTheme.DYNAMIC
            }

            ThemePreferences(
                theme = theme,
                themeMode = themeMode,
                useDynamicColor = preferences[PreferencesKeys.USE_DYNAMIC_COLOR] ?: true
            )
        }

    suspend fun setTheme(theme: SeasonalTheme) {
        dataStore.edit { it[PreferencesKeys.THEME] = theme.name }
    }

    suspend fun setThemeMode(mode: ThemeMode) {
        dataStore.edit {
            it[PreferencesKeys.THEME_MODE] = mode.name
            it.remove(PreferencesKeys.IS_DARK_MODE)
        }
    }

    suspend fun setUseDynamicColor(enabled: Boolean) {
        dataStore.edit { it[PreferencesKeys.USE_DYNAMIC_COLOR] = enabled }
    }
}
