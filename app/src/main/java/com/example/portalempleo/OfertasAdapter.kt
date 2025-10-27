package com.example.portalempleo

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.portalempleo.datos.OfertaLaboral
import com.example.portalempleo.R

class OfertasAdapter(private val ofertasList: List<OfertaLaboral>) :
    RecyclerView.Adapter<OfertasAdapter.OfertaViewHolder>() {

    class OfertaViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTitulo: TextView = itemView.findViewById(R.id.tvTituloOferta)
        val tvEmpresa: TextView = itemView.findViewById(R.id.tvEmpresa)
        val tvUbicacion: TextView = itemView.findViewById(R.id.tvUbicacion)
        val tvSalario: TextView = itemView.findViewById(R.id.tvSalario)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OfertaViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_oferta, parent, false)
        return OfertaViewHolder(view)
    }

    override fun onBindViewHolder(holder: OfertaViewHolder, position: Int) {
        val oferta = ofertasList[position]
        holder.tvTitulo.text = oferta.title
        holder.tvEmpresa.text = oferta.company
        holder.tvUbicacion.text = oferta.location
        holder.tvSalario.text = "Salario: ${oferta.salary}"
    }

    override fun getItemCount(): Int = ofertasList.size
}