package br.com.trybe.solarsystem.domain

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import br.com.trybe.solarsystem.R

class PlanetAdapter(
    private val planets: List<Planet>,
    private val onClick : (View, Int) -> Unit
): RecyclerView.Adapter<PlanetAdapter.PlanetViewHolder>() {
    inner class PlanetViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        fun bind(planet: Planet) {
            itemView.findViewById<TextView>(R.id.textView).text = planet.name
            itemView.findViewById<TextView>(R.id.textView2).text = planet.description

            itemView.setOnClickListener {
                onClick(it, adapterPosition)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PlanetViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_planet, parent, false)
        return PlanetViewHolder(view)
    }

    override fun getItemCount(): Int {
        return planets.size
    }

    override fun onBindViewHolder(holder: PlanetViewHolder, position: Int) {
        holder.bind(planets[position])
    }

}