package dam.pmdm.tarea2_lobo_jimenez_cristian

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import dam.pmdm.tarea2_lobo_jimenez_cristian.databinding.ActivityDetailBinding

/**
 * Pantalla de detalle que muestra la información completa del Pikmin seleccionado.
 * Recibe los datos mediante extras en el Intent.
 */
class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Toolbar (no ActionBar)
        setSupportActionBar(binding.toolbarDetail)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = getString(R.string.detail_title)

        // Recoger datos del Intent
        val nameRes = intent.getIntExtra(EXTRA_NAME_RES, 0)
        val descRes = intent.getIntExtra(EXTRA_DESC_RES, 0)
        val imgRes = intent.getIntExtra(EXTRA_IMG_RES, 0)

        // Pintar UI
        if (nameRes != 0) binding.txtDetailName.setText(nameRes)
        if (descRes != 0) binding.txtDetailDesc.setText(descRes)
        if (imgRes != 0) binding.imgDetail.setImageResource(imgRes)

        // Toast (Apartado G)
        if (nameRes != 0) {
            Toast.makeText(
                this,
                getString(R.string.toast_selected, getString(nameRes)),
                Toast.LENGTH_SHORT
            ).show()
        }
    }


    /**
     * Gestiona el botón de retroceso de la Toolbar para volver a la pantalla anterior.
     *
     * @return true si se ha getionado el evento.
     */

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }

    companion object {
        const val EXTRA_NAME_RES = "extra_name_res"
        const val EXTRA_DESC_RES = "extra_desc_res"
        const val EXTRA_IMG_RES = "extra_img_res"
    }
}
