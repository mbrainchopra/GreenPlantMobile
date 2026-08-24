package com.example.greenplant.user


import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.greenplant.R
import com.example.greenplant.adapter.MyPlantsAdapter
import com.example.greenplant.model.Plant


class MyPlantsActivity : AppCompatActivity() {

    private lateinit var recyclerMyPlants: RecyclerView

    private lateinit var ivBack: ImageView

    private lateinit var navHome: LinearLayout
    private lateinit var navPlants: LinearLayout
    private lateinit var navMyPlants: LinearLayout
    private lateinit var navProfile: LinearLayout

    private val myPlants = listOf(

        Plant(
            id = 1,
            treeName = "Neem Tree",
            treeShortDesc = "Neem",
            available = true,
            amount = 299.0,
            age = 1,
            treeLongDesc =
                "Neem tree purifies the air and provides a lot of health benefits.",
            favorite = false,
            reqStatus = 2,
            imageUrl = null
        ),

        Plant(
            id = 2,
            treeName = "Mango Tree",
            treeShortDesc = "Mangifera indica",
            available = true,
            amount = 399.0,
            age = 2,
            treeLongDesc =
                "Mango tree is a beautiful fruit-bearing tree.",
            favorite = false,
            reqStatus = 2,
            imageUrl = null
        ),

        Plant(
            id = 3,
            treeName = "Peepal Tree",
            treeShortDesc = "Ficus religiosa",
            available = true,
            amount = 299.0,
            age = 3,
            treeLongDesc =
                "Peepal tree provides excellent environmental benefits.",
            favorite = false,
            reqStatus = 2,
            imageUrl = null
        )
    )


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContentView(R.layout.activity_my_plants)

        ViewCompat.setOnApplyWindowInsetsListener(
            findViewById(R.id.main)
        ) { view, insets ->

            val systemBars = insets.getInsets(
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

        setupRecyclerView()

        setupNavigation()
    }


    private fun initViews() {

        recyclerMyPlants =
            findViewById(R.id.recyclerMyPlants)

        ivBack =
            findViewById(R.id.ivBack)

        navHome =
            findViewById(R.id.navHome)

        navPlants =
            findViewById(R.id.navPlants)

        navMyPlants =
            findViewById(R.id.navMyPlants)

        navProfile =
            findViewById(R.id.navProfile)
    }


    private fun setupRecyclerView() {

        val adapter = MyPlantsAdapter(
            myPlants
        ) { plant ->

            val intent = Intent(
                this,
                PlantGrowthActivity::class.java
            )

            intent.putExtra(
                "plant_id",
                plant.id
            )

            startActivity(intent)
        }

        recyclerMyPlants.layoutManager =
            LinearLayoutManager(this)

        recyclerMyPlants.adapter = adapter
    }


    private fun setupNavigation() {

        ivBack.setOnClickListener {
            finish()
        }


        navHome.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    HomeActivity::class.java
                )
            )

            finish()
        }


        navPlants.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    PlantsActivity::class.java
                )
            )

            finish()
        }


        navMyPlants.setOnClickListener {
            // Already here
        }


        navProfile.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    ProfileActivity::class.java
                )
            )
        }
    }
}