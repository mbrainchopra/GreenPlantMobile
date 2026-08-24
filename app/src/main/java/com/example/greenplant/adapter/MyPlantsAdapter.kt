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

class MyPlantsAdapter(
    private val plants: List<Plant>,
    private val onPlantClick: (Plant) -> Unit
) : RecyclerView.Adapter<MyPlantsAdapter.ViewHolder>() {

    inner class ViewHolder(
        itemView: View
    ) : RecyclerView.ViewHolder(itemView) {

        val ivPlant: ImageView =
            itemView.findViewById(R.id.ivPlant)

        val tvPlantName: TextView =
            itemView.findViewById(R.id.tvPlantName)

        val tvAdoptedDate: TextView =
            itemView.findViewById(R.id.tvAdoptedDate)

        val tvStatus: TextView =
            itemView.findViewById(R.id.tvStatus)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(
                R.layout.item_my_plant,
                parent,
                false
            )

        return ViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {

        val plant = plants[position]

        // Plant image
        Glide.with(holder.itemView.context)
            .load(plant.imageUrl)
            .placeholder(R.drawable.logo)
            .error(R.drawable.logo)
            .centerCrop()
            .into(holder.ivPlant)

        // Plant name
        holder.tvPlantName.text =
            plant.treeName ?: "Unknown Plant"

        // Adopted date
        // Currently API Plant model doesn't contain adoptedDate,
        // so don't hardcode based on ID.
        holder.tvAdoptedDate.text =
            "Adopted recently"

        // Status
        holder.tvStatus.text =
            when (plant.reqStatus) {

                1 -> "Requested"

                2 -> "Approved"

                3 -> "Rejected"

                else -> {
                    if (plant.available == true) {
                        "Available"
                    } else {
                        "Unavailable"
                    }
                }
            }

        // Click
        holder.itemView.setOnClickListener {

            onPlantClick(plant)
        }
    }

    override fun getItemCount(): Int =
        plants.size
}