package learn.jamalarjuna.dicodingsubmision1.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import learn.jamalarjuna.dicodingsubmision1.model.ThemePreference

class ThemeViewModel(application: Application) : AndroidViewModel(application) {
    private val pref = ThemePreference(application)
    val isDarkTheme = pref.getThemeSetting.asLiveData()

    fun saveThemeSetting(isDarkModeActive: Boolean) {
        viewModelScope.launch {
            pref.saveThemeSetting(isDarkModeActive)
        }
    }
}
