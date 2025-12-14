package dam.pmdm.tarea2_lobo_jimenez_cristian

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import dam.pmdm.tarea2_lobo_jimenez_cristian.databinding.ItemPikminBinding


/**
 * Adapter del RecyclerView para mostrar Pikmin en formato cuadrícula.
 *
 * @param items Lista de Pikmin a representar.
 * @param onItemClick Callback que se ejecuta al pulsar un Pikmin.
 */
class PikminAdapter(
    private val pikminList: List<Pikmin>,
    private val onClick: (Pikmin) -> Unit
) : RecyclerView.Adapter<PikminAdapter.PikminViewHolder>() {

    /**
     * ViewHolder que mantiene las referencias a las vistas de un item del grid.
     *
     * @param binding ViewBinding del layout item_pikmin.
     */
    class PikminViewHolder(val binding: ItemPikminBinding)
        : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PikminViewHolder {
        val binding = ItemPikminBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return PikminViewHolder(binding)
    }

    /**
     * Enlaza los datos de un Pikmin con las vistas del item.
     *
     * @param holder ViewHolder del item.
     * @param position Posición del elemento dentro del adapter.
     */

    override fun onBindViewHolder(holder: PikminViewHolder, position: Int) {
        val pikmin = pikminList[position]

        holder.binding.txtPikminName.setText(pikmin.nameRes)
        holder.binding.imgPikmin.setImageResource(pikmin.imageRes)

        holder.binding.root.setOnClickListener {
            onClick(pikmin)
        }
    }

    override fun getItemCount(): Int = pikminList.size
}