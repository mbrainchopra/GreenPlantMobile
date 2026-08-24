package com.example.greenplant.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.greenplant.R
import com.example.greenplant.model.Plant
import java.util.Locale

class PlantAdapter(
    private var plants: List<Plant>,
    private val onPlantClick: (Plant) -> Unit
) : RecyclerView.Adapter<PlantAdapter.PlantViewHolder>() {

    inner class PlantViewHolder(
        itemView: View
    ) : RecyclerView.ViewHolder(itemView) {

        val ivPlant: ImageView =
            itemView.findViewById(R.id.ivPlant)

        val tvPlantName: TextView =
            itemView.findViewById(R.id.tvPlantName)

        val tvScientificName: TextView =
            itemView.findViewById(R.id.tvScientificName)

        val tvPrice: TextView =
            itemView.findViewById(R.id.tvPrice)

        val tvStatus: TextView =
            itemView.findViewById(R.id.tvStatus)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): PlantViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(
                R.layout.item_plant,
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

        // =========================
        // Image
        // =========================

        Glide.with(holder.itemView.context)
            .load(plant.imageUrl)
            .placeholder(R.drawable.logo)
            .error(R.drawable.logo)
            .centerCrop()
            .into(holder.ivPlant)

        // =========================
        // Plant Name
        // =========================

        holder.tvPlantName.text =
            plant.treeName ?: "Unknown Plant"

        // =========================
        // Description
        // =========================

        holder.tvScientificName.text =
            plant.treeShortDesc ?: "No description"

        // =========================
        // Price
        // =========================

        holder.tvPrice.text =
            plant.amount?.let {

                String.format(
                    Locale.getDefault(),
                    "₹%.0f",
                    it
                )

            } ?: "₹ --"

        // =========================
        // Status
        // =========================

        holder.tvStatus.text =
            when {
                plant.available == true ->
                    "Available"

                plant.available == false ->
                    "Unavailable"

                else ->
                    "Unknown"
            }

        // =========================
        // Click
        // =========================

        holder.itemView.setOnClickListener {

            onPlantClick(plant)
        }
    }

    override fun getItemCount(): Int {
        return plants.size
    }

    fun updateList(
        newList: List<Plant>
    ) {

        plants = newList

        notifyDataSetChanged()
    }
}