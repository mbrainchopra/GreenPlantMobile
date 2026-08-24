package com.example.greenplant.user


import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.greenplant.R
import com.example.greenplant.common.LoginActivity
import com.example.greenplant.common.SessionManager


class ProfileActivity : AppCompatActivity() {

    private lateinit var navHome: LinearLayout
    private lateinit var navPlants: LinearLayout
    private lateinit var navMyPlants: LinearLayout
    private lateinit var navProfile: LinearLayout

    private lateinit var menuEditProfile: LinearLayout
    private lateinit var menuMyPlants: LinearLayout
    private lateinit var menuCertificates: LinearLayout
    private lateinit var menuNotifications: LinearLayout
    private lateinit var menuAbout: LinearLayout
    private lateinit var menuLogout: LinearLayout

    private lateinit var tvName: TextView
    private lateinit var tvEmail: TextView


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContentView(R.layout.activity_profile)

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

        setupMenuClicks()

        setupBottomNavigation()
    }


    private fun initViews() {

        tvName =
            findViewById(R.id.tvName)

        tvEmail =
            findViewById(R.id.tvEmail)


        menuEditProfile =
            findViewById(R.id.menuEditProfile)

        menuMyPlants =
            findViewById(R.id.menuMyPlants)

        menuCertificates =
            findViewById(R.id.menuCertificates)

        menuNotifications =
            findViewById(R.id.menuNotifications)

        menuAbout =
            findViewById(R.id.menuAbout)

        menuLogout =
            findViewById(R.id.menuLogout)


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
    // Profile Menu
    // =========================================================

    private fun setupMenuClicks() {

        // Edit Profile
        menuEditProfile.setOnClickListener {

            Toast.makeText(
                this,
                "Edit Profile",
                Toast.LENGTH_SHORT
            ).show()

            // Later:
            // startActivity(Intent(this, EditProfileActivity::class.java))
        }


        // My Plants
        menuMyPlants.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    MyPlantsActivity::class.java
                )
            )
        }


        // Certificates
        menuCertificates.setOnClickListener {

            Toast.makeText(
                this,
                "My Certificates",
                Toast.LENGTH_SHORT
            ).show()

            // Later:
            // CertificateActivity
        }


        // Notifications
        menuNotifications.setOnClickListener {

            Toast.makeText(
                this,
                "Notifications",
                Toast.LENGTH_SHORT
            ).show()
        }


        // About
        menuAbout.setOnClickListener {

            Toast.makeText(
                this,
                "Green Planet",
                Toast.LENGTH_SHORT
            ).show()
        }


        // Logout
        menuLogout.setOnClickListener {

            logout()
        }
    }


    // =========================================================
    // Bottom Navigation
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

            startActivity(
                Intent(
                    this,
                    PlantsActivity::class.java
                )
            )

            finish()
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
            // Already here
        }
    }


    // =========================================================
    // Logout
    // =========================================================

    private fun logout() {

        AlertDialog.Builder(this)
            .setTitle("Logout")
            .setMessage("Are you sure you want to logout?")
            .setCancelable(false)
            .setNegativeButton("Cancel") { dialog, _ ->
                dialog.dismiss()
            }
            .setPositiveButton("Logout") { dialog, _ ->

                dialog.dismiss()

                // Clear saved login session
                SessionManager(this).clearSession()

                Toast.makeText(
                    this,
                    "Logged out successfully",
                    Toast.LENGTH_SHORT
                ).show()

                // Clear activity stack and go to Login
                val intent = Intent(
                    this,
                    LoginActivity::class.java
                )

                intent.flags =
                    Intent.FLAG_ACTIVITY_NEW_TASK or
                            Intent.FLAG_ACTIVITY_CLEAR_TASK

                startActivity(intent)
            }
            .show()
    }
}