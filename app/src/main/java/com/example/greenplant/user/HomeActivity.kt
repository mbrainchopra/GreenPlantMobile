package com.example.greenplant.user

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import com.example.greenplant.R
import com.example.greenplant.adapter.PlantAdapterHome
import com.example.greenplant.common.LoadingDialog
import com.example.greenplant.common.SessionManager
import com.example.greenplant.model.Plant

import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class HomeActivity : AppCompatActivity() {

    private lateinit var navHome: LinearLayout
    private lateinit var navPlants: LinearLayout
    private lateinit var navMyPlants: LinearLayout
    private lateinit var navProfile: LinearLayout

    private lateinit var tvHello: TextView
    private lateinit var tvSeeAll: TextView
    private lateinit var btnExplorePlants: Button

    private lateinit var rvFeaturedPlants: RecyclerView


    private lateinit var plantAdapter: PlantAdapterHome

    private lateinit var sessionManager: SessionManager
    private lateinit var loadingDialog: LoadingDialog

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContentView(R.layout.activity_home)

        loadingDialog = LoadingDialog(this)
        sessionManager = SessionManager(this)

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

        setupUser()

        setupRecyclerView()



        setupClickListeners()

        setupBottomNavigation()

        loadFeaturedPlants()
    }

    // =========================================================
    // INIT VIEWS
    // =========================================================

    private fun initViews() {

        navHome =
            findViewById(R.id.navHome)

        navPlants =
            findViewById(R.id.navPlants)

        navMyPlants =
            findViewById(R.id.navMyPlants)

        navProfile =
            findViewById(R.id.navProfile)

        tvHello =
            findViewById(R.id.tvHello)

        tvSeeAll =
            findViewById(R.id.tvSeeAll)

        btnExplorePlants =
            findViewById(R.id.btnExplorePlants)

        rvFeaturedPlants =
            findViewById(R.id.rvFeaturedPlants)

    }

    // =========================================================
    // USER
    // =========================================================

    private fun setupUser() {

        val name =
            sessionManager.getUserName()

        tvHello.text =
            if (name.isNotBlank()) {
                "Hello, $name 🌱"
            } else {
                "Hello 🌱"
            }
    }

    // =========================================================
    // RECYCLER VIEW
    // =========================================================

    private fun setupRecyclerView() {

        plantAdapter =
            PlantAdapterHome(emptyList())

        rvFeaturedPlants.apply {

            layoutManager =
                LinearLayoutManager(
                    this@HomeActivity,
                    LinearLayoutManager.HORIZONTAL,
                    false
                )

            adapter = plantAdapter

            setHasFixedSize(true)

            isNestedScrollingEnabled = false
        }
    }



    // =========================================================
    // BUTTONS
    // =========================================================

    private fun setupClickListeners() {

        btnExplorePlants.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    PlantsActivity::class.java
                )
            )
        }

        tvSeeAll.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    PlantsActivity::class.java
                )
            )
        }
    }

    // =========================================================
    // GET TREES
    // =========================================================

    private fun loadFeaturedPlants(
        showLoading: Boolean = true
    ) {

        val userId =
            sessionManager.getUserId()

        if (userId == -1) {



            Toast.makeText(
                this,
                "User session expired",
                Toast.LENGTH_SHORT
            ).show()

            return
        }

        if (showLoading) {
            loadingDialog.show()
        }

        RetrofitClient.apiService
            .getTrees(userId.toLong())
            .enqueue(
                object : Callback<List<Plant>> {

                    override fun onResponse(
                        call: Call<List<Plant>>,
                        response: Response<List<Plant>>
                    ) {

                        loadingDialog.dismiss()


                        if (response.isSuccessful) {

                            val plants =
                                response.body().orEmpty()

                            // Only first 10
                            val featuredPlants =
                                plants.take(10)

                            plantAdapter.updatePlants(
                                featuredPlants
                            )

                        } else {

                            Toast.makeText(
                                this@HomeActivity,
                                "Failed to load plants: ${response.code()}",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }

                    override fun onFailure(
                        call: Call<List<Plant>>,
                        t: Throwable
                    ) {

                        loadingDialog.dismiss()


                        Toast.makeText(
                            this@HomeActivity,
                            "Network error: ${t.message}",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }
            )
    }

    // =========================================================
    // BOTTOM NAVIGATION
    // =========================================================

    private fun setupBottomNavigation() {

        // Home
        navHome.setOnClickListener {
            // Already Home
        }

        // Plants
        navPlants.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    PlantsActivity::class.java
                )
            )
        }

        // My Plants
        navMyPlants.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    MyPlantsActivity::class.java
                )
            )
        }

        // Profile
        navProfile.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    ProfileActivity::class.java
                )
            )
        }
    }

    // =========================================================
    // REFRESH WHEN COMING BACK
    // =========================================================

    override fun onResume() {
        super.onResume()

        // Refresh user name in case profile/session changed
        if (::sessionManager.isInitialized &&
            ::tvHello.isInitialized
        ) {
            setupUser()
        }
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