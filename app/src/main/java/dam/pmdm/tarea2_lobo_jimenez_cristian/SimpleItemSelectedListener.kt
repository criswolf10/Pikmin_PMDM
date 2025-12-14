package dam.pmdm.tarea2_lobo_jimenez_cristian

import android.view.View
import android.widget.AdapterView

/**
 * Implementación simple de OnItemSelectedListener para Spinners.
 * Permite reaccionar a la selección mediante una lambda.
 *
 * @param onSelected Función que recibe la posición seleccionada.
 */
class SimpleItemSelectedListener(
    private val onSelected: (position: Int) -> Unit
) : AdapterView.OnItemSelectedListener {


    /**
     * Se ejecuta cuando el usuario selecciona un elemento del Spinner.
     *
     * @param parent Spinner que dispara el evento.
     * @param view Vista seleccionada.
     * @param position Posición seleccionada.
     * @param id Id del item seleccionado.
     */

    override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
        onSelected(position)
    }

    override fun onNothingSelected(parent: AdapterView<*>?) = Unit
}
