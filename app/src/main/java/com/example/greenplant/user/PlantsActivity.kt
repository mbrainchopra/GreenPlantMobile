package com.example.greenplant.user

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.greenplant.R
import com.example.greenplant.adapter.PlantAdapter
import com.example.greenplant.common.LoadingDialog
import com.example.greenplant.common.SessionManager
import com.example.greenplant.model.Plant

import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class PlantsActivity : AppCompatActivity() {

    private lateinit var recyclerPlants: RecyclerView

    private lateinit var navHome: LinearLayout
    private lateinit var navPlants: LinearLayout
    private lateinit var navMyPlants: LinearLayout
    private lateinit var navProfile: LinearLayout

    private lateinit var etSearch: EditText

    private lateinit var adapter: PlantAdapter

    private lateinit var sessionManager: SessionManager
    private lateinit var loadingDialog: LoadingDialog

    // Keep complete API list for searching
    private var allPlants: List<Plant> = emptyList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContentView(
            R.layout.activity_plants
        )

        loadingDialog =
            LoadingDialog(this)

        sessionManager =
            SessionManager(this)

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

        setupRecyclerView()

        setupSearch()

        setupBottomNavigation()

        loadPlants()
    }

    // =========================================================
    // INIT
    // =========================================================

    private fun initViews() {

        recyclerPlants =
            findViewById(R.id.recyclerPlants)

        etSearch =
            findViewById(R.id.etSearch)

        navHome =
            findViewById(R.id.navHome)

        navPlants =
            findViewById(R.id.navPlants)

        navMyPlants =
            findViewById(R.id.navMyPlants)

        navProfile =
            findViewById(R.id.navProfile)
    }

    // =========================================================
    // RECYCLER VIEW
    // =========================================================

    private fun setupRecyclerView() {

        adapter = PlantAdapter(
            emptyList()
        ) { plant ->

            val intent = Intent(
                this,
                PlantDetailsActivity::class.java
            )

            intent.putExtra(
                "plant_id",
                plant.id
            )

            startActivity(intent)
        }

        recyclerPlants.layoutManager =
            LinearLayoutManager(this)

        recyclerPlants.adapter =
            adapter

        recyclerPlants.setHasFixedSize(true)
    }

    // =========================================================
    // GET PLANTS
    // =========================================================

    private fun loadPlants() {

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

        loadingDialog.show()

        RetrofitClient.apiService
            .getTrees(
                userId.toLong()
            )
            .enqueue(
                object : Callback<List<Plant>> {

                    override fun onResponse(
                        call: Call<List<Plant>>,
                        response: Response<List<Plant>>
                    ) {

                        loadingDialog.dismiss()

                        if (response.isSuccessful) {

                            allPlants =
                                response.body().orEmpty()

                            adapter.updateList(
                                allPlants
                            )

                        } else {

                            Toast.makeText(
                                this@PlantsActivity,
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
                            this@PlantsActivity,
                            "Network error: ${t.message}",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }
            )
    }

    // =========================================================
    // SEARCH
    // =========================================================

    private fun setupSearch() {

        etSearch.addTextChangedListener(
            object : TextWatcher {

                override fun beforeTextChanged(
                    s: CharSequence?,
                    start: Int,
                    count: Int,
                    after: Int
                ) {
                }

                override fun onTextChanged(
                    s: CharSequence?,
                    start: Int,
                    before: Int,
                    count: Int
                ) {

                    val query =
                        s?.toString()
                            ?.trim()
                            ?.lowercase()
                            ?: ""

                    if (query.isEmpty()) {

                        adapter.updateList(
                            allPlants
                        )

                        return
                    }

                    val filtered =
                        allPlants.filter { plant ->

                            val name =
                                plant.treeName
                                    ?.lowercase()
                                    ?: ""

                            val description =
                                plant.treeShortDesc
                                    ?.lowercase()
                                    ?: ""

                            name.contains(query) ||
                                    description.contains(query)
                        }

                    adapter.updateList(
                        filtered
                    )
                }

                override fun afterTextChanged(
                    s: Editable?
                ) {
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

            startActivity(
                Intent(
                    this,
                    HomeActivity::class.java
                )
            )

            finish()
        }

        // Plants
        navPlants.setOnClickListener {
            // Already here
        }

        // My Plants
        navMyPlants.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    MyPlantsActivity::class.java
                )
            )

            finish()
        }

        // Profile
        navProfile.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    ProfileActivity::class.java
                )
            )

            finish()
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