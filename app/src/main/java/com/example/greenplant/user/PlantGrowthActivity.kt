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
import com.example.greenplant.R

class PlantGrowthActivity : AppCompatActivity() {

    private lateinit var ivBack: ImageView
    private lateinit var ivPlant: ImageView

    private lateinit var tvHeaderTitle: TextView
    private lateinit var tvAdoptedDate: TextView
    private lateinit var tvPlantId: TextView
    private lateinit var tvCurrentStatus: TextView
    private lateinit var tvCurrentHeight: TextView

    private lateinit var btnCertificate: Button


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContentView(
            R.layout.activity_plant_growth
        )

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

        loadPlantData()

        setupClicks()
    }


    private fun initViews() {

        ivBack =
            findViewById(R.id.ivBack)

        ivPlant =
            findViewById(R.id.ivPlant)

        tvHeaderTitle =
            findViewById(R.id.tvHeaderTitle)

        tvAdoptedDate =
            findViewById(R.id.tvAdoptedDate)

        tvPlantId =
            findViewById(R.id.tvPlantId)

        tvCurrentStatus =
            findViewById(R.id.tvCurrentStatus)

        tvCurrentHeight =
            findViewById(R.id.tvCurrentHeight)

        btnCertificate =
            findViewById(R.id.btnCertificate)
    }


    private fun loadPlantData() {

        val plantId =
            intent.getIntExtra(
                "plant_id",
                1
            )

        when (plantId) {

            1 -> {

                tvHeaderTitle.text =
                    "Neem Tree"

                ivPlant.setImageResource(
                    R.drawable.ic_plant
                )

                tvAdoptedDate.text =
                    "01 Aug 2026"

                tvPlantId.text =
                    "PLT001"

                tvCurrentStatus.text =
                    "Growing 🌱"

                tvCurrentHeight.text =
                    "45 cm"
            }

            2 -> {

                tvHeaderTitle.text =
                    "Mango Tree"

                ivPlant.setImageResource(
                    R.drawable.ic_plant
                )

                tvAdoptedDate.text =
                    "10 Jul 2026"

                tvPlantId.text =
                    "PLT002"

                tvCurrentStatus.text =
                    "Growing 🌱"

                tvCurrentHeight.text =
                    "32 cm"
            }

            3 -> {

                tvHeaderTitle.text =
                    "Peepal Tree"

                ivPlant.setImageResource(
                    R.drawable.ic_plant
                )

                tvAdoptedDate.text =
                    "05 Jun 2026"

                tvPlantId.text =
                    "PLT003"

                tvCurrentStatus.text =
                    "Growing 🌱"

                tvCurrentHeight.text =
                    "38 cm"
            }
        }
    }


    private fun setupClicks() {

        ivBack.setOnClickListener {

            finish()
        }


        btnCertificate.setOnClickListener {

            Toast.makeText(
                this,
                "Certificate will open here",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}