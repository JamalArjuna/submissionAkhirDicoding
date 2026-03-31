package learn.jamalarjuna.dicodingsubmision1

import android.app.AlertDialog
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.bottomnavigation.BottomNavigationView
import learn.jamalarjuna.dicodingsubmision1.viewmodel.ThemeViewModel
import learn.jamalarjuna.dicodingsubmision1.FavoritesFragment

class MainActivity : AppCompatActivity() {
    private val themeViewModel: ThemeViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNav)

        themeViewModel.isDarkTheme.observe(this) { isDark ->
            val mode = if (isDark) AppCompatDelegate.MODE_NIGHT_YES else AppCompatDelegate.MODE_NIGHT_NO
            AppCompatDelegate.setDefaultNightMode(mode)
        }

        bottomNav.setOnItemSelectedListener {
            val fragment = when (it.itemId) {
                R.id.nav_active -> ActiveFragment()
                R.id.nav_finished -> FinishedFragment()
                R.id.nav_favorite -> FavoritesFragment()
                R.id.nav_theme -> {
                    showThemeDialog()
                    null
                }
                else -> ActiveFragment()
            }
            fragment?.let {
                supportFragmentManager.beginTransaction()
                    .replace(R.id.container, it)
                    .commit()
            }
            true
        }
        bottomNav.selectedItemId = R.id.nav_active
    }

    private fun showThemeDialog() {
        val options = arrayOf("Light", "Dark")
        AlertDialog.Builder(this)
            .setTitle("Choose Theme")
            .setItems(options) { _, which ->
                themeViewModel.saveThemeSetting(which == 1)
            }
            .show()
    }
}