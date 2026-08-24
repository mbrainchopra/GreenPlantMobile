package com.example.greenplant.common

import android.content.Intent
import android.os.Bundle
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.util.Log
import android.view.MotionEvent
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.greenplant.R
import com.example.greenplant.model.AuthResponse
import com.example.greenplant.model.LoginRequest

import com.example.greenplant.user.HomeActivity
import com.google.gson.Gson
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class LoginActivity : AppCompatActivity() {
    private lateinit var sessionManager: SessionManager
    private lateinit var etEmailMobile: EditText
    private lateinit var etPassword: EditText
    private lateinit var btnLogin: Button
    private lateinit var loadingDialog: LoadingDialog
    private lateinit var tvForgotPassword: TextView
    private lateinit var tvRegister: TextView

    private var isPasswordVisible = false


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContentView(R.layout.activity_login)
        loadingDialog = LoadingDialog(this)
        sessionManager = SessionManager(this)
        // Handle status bar and navigation bar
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


        // IMPORTANT
        initViews()
        setupClickListeners()
    }


    // ---------------------------------------------------------
    // Initialize Views
    // ---------------------------------------------------------

    private fun initViews() {

        etEmailMobile = findViewById(R.id.etEmailMobile)

        etPassword = findViewById(R.id.etPassword)

        btnLogin = findViewById(R.id.btnLogin)

        tvForgotPassword =
            findViewById(R.id.tvForgotPassword)

        tvRegister =
            findViewById(R.id.tvRegister)
    }


    // ---------------------------------------------------------
    // Click Listeners
    // ---------------------------------------------------------

    private fun setupClickListeners() {


        // -----------------------------------------------------
        // Password Visibility
        // -----------------------------------------------------

        etPassword.setOnTouchListener { _, event ->

            if (event.action == MotionEvent.ACTION_UP) {

                val drawableEnd =
                    etPassword.compoundDrawables[2]

                if (drawableEnd != null) {

                    val drawableWidth =
                        drawableEnd.bounds.width()

                    val touchPosition =
                        event.x

                    val editTextWidth =
                        etPassword.width

                    if (touchPosition >=
                        editTextWidth - drawableWidth - 50
                    ) {

                        togglePasswordVisibility()

                        return@setOnTouchListener true
                    }
                }
            }

            false
        }


        // -----------------------------------------------------
        // Login
        // -----------------------------------------------------

        btnLogin.setOnClickListener {

            val emailMobile =
                etEmailMobile.text
                    .toString()
                    .trim()

            val password =
                etPassword.text
                    .toString()
                    .trim()


            // Email / Mobile validation

            if (emailMobile.isEmpty()) {

                etEmailMobile.error =
                    "Enter email or mobile"

                etEmailMobile.requestFocus()

                return@setOnClickListener
            }


            // Password validation

            if (password.isEmpty()) {

                etPassword.error =
                    "Enter password"

                etPassword.requestFocus()

                return@setOnClickListener
            }


            // Minimum password length

            if (password.length < 6) {

                etPassword.error =
                    "Password must be at least 6 characters"

                etPassword.requestFocus()

                return@setOnClickListener
            }


            // Login

            login(
                emailMobile,
                password
            )
        }


        // -----------------------------------------------------
        // Register
        // -----------------------------------------------------

        tvRegister.setOnClickListener {
            val intent = Intent(
                this,
                RegisterActivity::class.java
            )

            startActivity(intent)
        }


        // -----------------------------------------------------
        // Forgot Password
        // -----------------------------------------------------

        tvForgotPassword.setOnClickListener {

            Toast.makeText(
                this,
                "Forgot password clicked",
                Toast.LENGTH_SHORT
            ).show()
        }
    }


    // ---------------------------------------------------------
    // Toggle Password Visibility
    // ---------------------------------------------------------

    private fun togglePasswordVisibility() {

        if (isPasswordVisible) {

            // ---------------------------------------------
            // Hide password
            // ---------------------------------------------

            etPassword.transformationMethod =
                PasswordTransformationMethod.getInstance()

            etPassword.setCompoundDrawablesWithIntrinsicBounds(
                0,
                0,
                R.drawable.ic_visibility_off,
                0
            )

            isPasswordVisible = false

        } else {

            // ---------------------------------------------
            // Show password
            // ---------------------------------------------

            etPassword.transformationMethod =
                HideReturnsTransformationMethod.getInstance()

            etPassword.setCompoundDrawablesWithIntrinsicBounds(
                0,
                0,
                R.drawable.ic_visibility,
                0
            )

            isPasswordVisible = true
        }


        // Keep cursor at the end

        etPassword.setSelection(
            etPassword.text.length
        )
    }


    // ---------------------------------------------------------
    // Login Function
    // ---------------------------------------------------------

    private fun login(
        emailMobile: String,
        password: String
    ) {

        val request = LoginRequest(
            email = emailMobile,
            password = password
        )
        loadingDialog.show()
        RetrofitClient.apiService
            .login(request)
            .enqueue(object : Callback<AuthResponse> {

                override fun onResponse(
                    call: Call<AuthResponse>,
                    response: Response<AuthResponse>
                ) {
                    loadingDialog.dismiss()

                    if (response.isSuccessful) {

                        val result = response.body()

                        if (result?.success == true) {

                            val user = result.data

                            if (user != null && user.userId != null) {

                                sessionManager.saveUser(
                                    userId = user.userId,
                                    name = user.name ?: "",
                                    email = user.email ?: ""
                                )

                                Toast.makeText(
                                    this@LoginActivity,
                                    result.message,
                                    Toast.LENGTH_SHORT
                                ).show()

                                val intent = Intent(
                                    this@LoginActivity,
                                    HomeActivity::class.java
                                )

                                startActivity(intent)
                                finish()

                            } else {

                                Toast.makeText(
                                    this@LoginActivity,
                                    "Invalid user data",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }

                        } else {

                            Toast.makeText(
                                this@LoginActivity,
                                result?.message ?: "Login failed",
                                Toast.LENGTH_SHORT
                            ).show()
                        }

                    } else {

                        val errorBody = response.errorBody()?.string()

                        try {

                            val errorResponse = Gson().fromJson(
                                errorBody,
                                AuthResponse::class.java
                            )

                            Toast.makeText(
                                this@LoginActivity,
                                errorResponse.message,
                                Toast.LENGTH_SHORT
                            ).show()

                        } catch (e: Exception) {

                            Toast.makeText(
                                this@LoginActivity,
                                "Login failed: ${response.code()}",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }
                }
                override fun onFailure(
                    call: Call<AuthResponse>,
                    t: Throwable
                ) {
                    loadingDialog.dismiss()

                    Log.e(
                        "LOGIN_API",
                        "Error: ${t.message}",
                        t
                    )

                    Toast.makeText(
                        this@LoginActivity,
                        "Network error: ${t.message}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            })
    }
}