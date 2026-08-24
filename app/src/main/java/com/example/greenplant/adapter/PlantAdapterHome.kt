package com.example.greenplant.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.greenplant.R
import com.example.greenplant.model.Plant
import java.util.Locale

class PlantAdapterHome(
    private var plants: List<Plant>
) : RecyclerView.Adapter<PlantAdapterHome.PlantViewHolder>() {

    inner class PlantViewHolder(
        itemView: View
    ) : RecyclerView.ViewHolder(itemView) {

        val image: ImageView =
            itemView.findViewById(R.id.ivPlant)

        val name: TextView =
            itemView.findViewById(R.id.tvPlantName)

        val description: TextView =
            itemView.findViewById(R.id.tvPlantDescription)

        val price: TextView =
            itemView.findViewById(R.id.tvPlantPrice)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): PlantViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(
                R.layout.item_featured_plant,
                parent,
                false
            )

        return PlantViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: PlantViewHolder,
        position: Int
    ) {

        val plant = plants[position]

        // Name
        holder.name.text =
            plant.treeName ?: "Unknown Plant"

        // Description
        holder.description.text =
            plant.treeShortDesc ?: "No description"

        // Price
        holder.price.text =
            plant.amount?.let {

                String.format(
                    Locale.getDefault(),
                    "₹%.0f",
                    it
                )

            } ?: "₹ --"

        // Image
        Glide.with(holder.itemView.context)
            .load(plant.imageUrl)
            .placeholder(R.drawable.logo)
            .error(R.drawable.logo)
            .centerCrop()
            .into(holder.image)

        // Click
        holder.itemView.setOnClickListener {

            Toast.makeText(
                holder.itemView.context,
                plant.treeName ?: "Plant selected",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    override fun getItemCount(): Int {
        return plants.size
    }

    fun updatePlants(
        newPlants: List<Plant>
    ) {

        plants = newPlants

        notifyDataSetChanged()
    }
}