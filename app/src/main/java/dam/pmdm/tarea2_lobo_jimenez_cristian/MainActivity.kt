package dam.pmdm.tarea2_lobo_jimenez_cristian

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import com.google.android.material.snackbar.Snackbar
import dam.pmdm.tarea2_lobo_jimenez_cristian.databinding.ActivityMainBinding
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen



/**
 * Pantalla principal de la aplicación.
 * Muestra el listado de Pikmin en una cuadrícula y permite navegar al detalle.
 */
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)

        val pikminList = PikminRepository.getPikminList()

        binding.rvPikmin.layoutManager = GridLayoutManager(this, 3)
        binding.rvPikmin.adapter = PikminAdapter(pikminList) { pikmin ->
            val intent = Intent(this, DetailActivity::class.java).apply {
                putExtra(DetailActivity.EXTRA_NAME_RES, pikmin.nameRes)
                putExtra(DetailActivity.EXTRA_DESC_RES, pikmin.descRes)
                putExtra(DetailActivity.EXTRA_IMG_RES, pikmin.imageRes)
            }
            startActivity(intent)
        }

        Snackbar.make(
            binding.root,
            R.string.snackbar_welcome,
            Snackbar.LENGTH_LONG
        ).show()
    }

    override fun onCreateOptionsMenu(menu: android.view.Menu): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: android.view.MenuItem): Boolean {
        return when (item.itemId) {
            R.id.menu_about -> {
                showAboutDialog()
                true
            }
            R.id.menu_settings -> {
                startActivity(Intent(this, SettingsActivity::class.java))
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    /**
     * Muestra un diálogo "Acerca de" con información de autoría y versión.
     */
    private fun showAboutDialog() {
        com.google.android.material.dialog.MaterialAlertDialogBuilder(this)
            .setIcon(R.mipmap.ic_launcher)
            .setTitle(R.string.about_title)
            .setMessage(getString(R.string.about_text, getString(R.string.author_name)))

            .setPositiveButton(android.R.string.ok, null)
            .show()
    }


}