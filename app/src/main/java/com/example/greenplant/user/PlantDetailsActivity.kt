package com.example.greenplant.user

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.example.greenplant.R
import com.example.greenplant.common.LoadingDialog
import com.example.greenplant.model.Plant


class PlantDetailsActivity : AppCompatActivity() {

    private lateinit var ivPlant: ImageView
    private lateinit var ivBack: ImageView
    private lateinit var ivFavorite: ImageView

    private lateinit var tvPlantName: TextView
    private lateinit var tvScientificName: TextView
    private lateinit var tvStatus: TextView
    private lateinit var tvLocation: TextView
    private lateinit var tvAge: TextView
    private lateinit var tvPrice: TextView
    private lateinit var tvDescription: TextView

    private lateinit var btnAdopt: Button

    private lateinit var loadingDialog: LoadingDialog

    private var plantId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContentView(
            R.layout.activity_plant_details
        )

        loadingDialog = LoadingDialog(this)

        ViewCompat.setOnApplyWindowInsetsListener(
            findViewById(R.id.main)
        ) { view, insets ->

            val systemBars =
                insets.getInsets(
                    WindowInsetsCompat.Type.systemBars()
                )

            view.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )

            insets
        }

        initViews()

        plantId = intent.getIntExtra(
            "plant_id",
            -1
        )

        if (plantId == -1) {

            Toast.makeText(
                this,
                "Invalid plant",
                Toast.LENGTH_SHORT
            ).show()

            finish()

            return
        }

    //    loadPlant()

        setupClicks()
    }

    // =========================================================
    // INIT VIEWS
    // =========================================================

    private fun initViews() {

        ivPlant =
            findViewById(R.id.ivPlant)

        ivBack =
            findViewById(R.id.ivBack)

        ivFavorite =
            findViewById(R.id.ivFavorite)

        tvPlantName =
            findViewById(R.id.tvPlantName)

        tvScientificName =
            findViewById(R.id.tvScientificName)

        tvStatus =
            findViewById(R.id.tvStatus)

        tvLocation =
            findViewById(R.id.tvLocation)

        tvAge =
            findViewById(R.id.tvAge)

        tvPrice =
            findViewById(R.id.tvPrice)

        tvDescription =
            findViewById(R.id.tvDescription)

        btnAdopt =
            findViewById(R.id.btnAdopt)
    }

    // =========================================================
    // LOAD PLANT
    // =========================================================

//    private fun loadPlant() {
//
//        loadingDialog.show()
//
//        RetrofitClient.apiService
//            .getTreeById(plantId)
//            .enqueue(
//                object : Callback<Plant> {
//
//                    override fun onResponse(
//                        call: Call<Plant>,
//                        response: Response<Plant>
//                    ) {
//
//                        loadingDialog.dismiss()
//
//                        if (response.isSuccessful) {
//
//                            val plant =
//                                response.body()
//
//                            if (plant != null) {
//
//                                displayPlant(
//                                    plant
//                                )
//
//                            } else {
//
//                                showError(
//                                    "Plant not found"
//                                )
//                            }
//
//                        } else {
//
//                            showError(
//                                "Failed to load plant"
//                            )
//                        }
//                    }
//
//                    override fun onFailure(
//                        call: Call<Plant>,
//                        t: Throwable
//                    ) {
//
//                        loadingDialog.dismiss()
//
//                        showError(
//                            "Network error: ${t.message}"
//                        )
//                    }
//                }
//            )
//    }

    // =========================================================
    // DISPLAY PLANT
    // =========================================================

    private fun displayPlant(
        plant: Plant
    ) {

        // Image
        Glide.with(this)
            .load(plant.imageUrl)
            .placeholder(R.drawable.logo)
            .error(R.drawable.logo)
            .centerCrop()
            .into(ivPlant)

        // Name
        tvPlantName.text =
            plant.treeName ?: "Unknown Plant"

        // Scientific name / short description
        tvScientificName.text =
            plant.treeShortDesc ?: "No description"

        // Status
        tvStatus.text =
            when {

                plant.available == true ->
                    "Available"

                plant.available == false ->
                    "Unavailable"

                else ->
                    "Unknown"
            }

        // Location
        // Your current Plant model doesn't contain location.
        tvLocation.text =
            "Location not available"

        // Age
        tvAge.text =
            plant.age?.let {
                "$it Month${if (it != 1) "s" else ""}"
            } ?: "--"

        // Price
        tvPrice.text =
            plant.amount?.let {
                "₹%.0f".format(it)
            } ?: "₹ --"

        // Description
        tvDescription.text =
            plant.treeLongDesc
                ?: plant.treeShortDesc
                        ?: "No description available"

        // Favorite
        updateFavoriteIcon(
            plant.favorite == true
        )

        // Adopt button
        btnAdopt.isEnabled =
            plant.available == true

        if (plant.available == true) {

            btnAdopt.text =
                "Adopt Plant"

        } else {

            btnAdopt.text =
                "Unavailable"
        }
    }

    // =========================================================
    // FAVORITE
    // =========================================================

    private fun updateFavoriteIcon(
        isFavorite: Boolean
    ) {

        if (isFavorite) {

            ivFavorite.setImageResource(
                R.drawable.ic_favorite
            )

        } else {

            ivFavorite.setImageResource(
                R.drawable.ic_favorite
            )
        }
    }

    // =========================================================
    // CLICKS
    // =========================================================

    private fun setupClicks() {

        // Back
        ivBack.setOnClickListener {

            finish()
        }

        // Favorite
        ivFavorite.setOnClickListener {

            Toast.makeText(
                this,
                "Added to favorites",
                Toast.LENGTH_SHORT
            ).show()
        }

        // Adopt
        btnAdopt.setOnClickListener {

            Toast.makeText(
                this,
                "Plant adoption started",
                Toast.LENGTH_SHORT
            ).show()

            /*
             * Later:
             *
             * Adoption API
             *      ↓
             * Payment
             *      ↓
             * Adoption success
             *      ↓
             * My Plants
             */
        }
    }

    // =========================================================
    // ERROR
    // =========================================================

    private fun showError(
        message: String
    ) {

        Toast.makeText(
            this,
            message,
            Toast.LENGTH_SHORT
        ).show()
    }

    // =========================================================
    // DESTROY
    // =========================================================

    override fun onDestroy() {

        if (::loadingDialog.isInitialized) {
            loadingDialog.dismiss()
        }

        super.onDestroy()
    }
}