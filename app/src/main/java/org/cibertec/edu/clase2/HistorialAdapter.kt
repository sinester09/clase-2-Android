package org.cibertec.edu.clase2

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class HistorialAdapter(private var historialList: MutableList<HistorialItem>) :
    RecyclerView.Adapter<HistorialAdapter.HistorialViewHolder>() {

    class HistorialViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imageViewTipoOperacion: ImageView = itemView.findViewById(R.id.imageViewTipoOperacion)
        val textViewTextoIngresado: TextView = itemView.findViewById(R.id.textViewTextoIngresado)
        val textViewFecha: TextView = itemView.findViewById(R.id.textViewFecha)
        val textViewTipoOperacion: TextView = itemView.findViewById(R.id.textViewTipoOperacion)
        val textViewResultado: TextView = itemView.findViewById(R.id.textViewResultado)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HistorialViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_historial, parent, false)
        return HistorialViewHolder(view)
    }

    override fun onBindViewHolder(holder: HistorialViewHolder, position: Int) {
        val item = historialList[position]

        // Configurar los datos en las vistas
        holder.textViewTextoIngresado.text = item.textoIngresado
        holder.textViewFecha.text = item.getFechaFormateada()
        holder.textViewResultado.text = item.resultado

        // Configurar según el tipo de operación
        when (item.tipoOperacion) {
            TipoOperacion.FACTORIAL -> {
                holder.imageViewTipoOperacion.setImageResource(R.drawable.icon_factorial)
                holder.textViewTipoOperacion.text = "Factorial"
            }
            TipoOperacion.PALINDROMO -> {
                holder.imageViewTipoOperacion.setImageResource(R.drawable.icon_palindromo)
                holder.textViewTipoOperacion.text = "Palíndromo"
            }
        }
    }

    override fun getItemCount(): Int = historialList.size

    // Método para agregar un nuevo item al historial
    fun agregarItem(item: HistorialItem) {
        historialList.add(0, item) // Agregar al inicio para mostrar lo más reciente primero
        notifyItemInserted(0)
    }

    // Método para limpiar el historial
    fun limpiarHistorial() {
        historialList.clear()
        notifyDataSetChanged()
    }

    // Método para actualizar toda la lista
    fun actualizarLista(nuevaLista: MutableList<HistorialItem>) {
        historialList = nuevaLista
        notifyDataSetChanged()
    }
}