package com.example.bubalcheappf.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.bubalcheappf.R
import com.example.bubalcheappf.model.Item

class ItemAdapter(
    private val lista: List<Item>,
    private val onClick: (Item) -> Unit
) : RecyclerView.Adapter<ItemAdapter.ViewHolder>() {

    // 🔹 ViewHolder: representa UNA tarjeta (item_card.xml)
    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {

        val title: TextView = view.findViewById(R.id.title)
        val button: Button = view.findViewById(R.id.btnInfo)
    }

    // 🔹 Se ejecuta cuando se crea una nueva vista (tarjeta)
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_card, parent, false)

        return ViewHolder(view)
    }

    // 🔹 Cantidad de elementos en la lista
    override fun getItemCount(): Int {
        return lista.size
    }

    // 🔹 Se ejecuta para llenar cada item con datos
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val item = lista[position]

        // Asignar datos
        holder.title.text = item.title

        // Evento click del botón
        holder.button.setOnClickListener {
            onClick(item)
        }
    }
}