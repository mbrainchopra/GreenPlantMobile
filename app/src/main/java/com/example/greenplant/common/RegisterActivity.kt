package com.example.greenplant.common

import android.os.Bundle
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.util.Log
import android.view.MotionEvent
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.greenplant.R
import com.example.greenplant.model.AuthResponse
import com.example.greenplant.model.RegisterRequest
import com.google.gson.Gson


import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class RegisterActivity : AppCompatActivity() {

    private lateinit var etFullName: EditText
    private lateinit var etEmail: EditText
    private lateinit var etMobile: EditText
    private lateinit var etPassword: EditText
    private lateinit var etConfirmPassword: EditText
    private lateinit var loadingDialog: LoadingDialog
    private lateinit var btnRegister: Button

    private lateinit var tvLogin: TextView
    private lateinit var ivBack: ImageView

    private var isPasswordVisible = false
    private var isConfirmPasswordVisible = false


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContentView(R.layout.activity_register)
        loadingDialog = LoadingDialog(this)
        ViewCompat.setOnApplyWindowInsetsListener(
            findViewById(R.id.main)
        ) { v, insets ->

            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars()
            )

            v.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )

            insets
        }

        // Initialize views
        initViews()

        // Click listeners
        setupClickListeners()
    }


    // =========================================================
    // Initialize Views
    // =========================================================

    private fun initViews() {

        etFullName = findViewById(R.id.etFullName)

        etEmail = findViewById(R.id.etEmail)

        etMobile = findViewById(R.id.etMobile)

        etPassword = findViewById(R.id.etPassword)

        etConfirmPassword =
            findViewById(R.id.etConfirmPassword)

        btnRegister =
            findViewById(R.id.btnRegister)

        tvLogin =
            findViewById(R.id.tvLogin)

        ivBack =
            findViewById(R.id.ivBack)
    }


    // =========================================================
    // Click Listeners
    // =========================================================

    private fun setupClickListeners() {

        // -----------------------------------------------------
        // Back
        // -----------------------------------------------------

        ivBack.setOnClickListener {

            finish()
        }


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

                    if (event.x >=
                        etPassword.width -
                        drawableWidth -
                        50
                    ) {

                        togglePasswordVisibility()

                        return@setOnTouchListener true
                    }
                }
            }

            false
        }


        // -----------------------------------------------------
        // Confirm Password Visibility
        // -----------------------------------------------------

        etConfirmPassword.setOnTouchListener { _, event ->

            if (event.action == MotionEvent.ACTION_UP) {

                val drawableEnd =
                    etConfirmPassword.compoundDrawables[2]

                if (drawableEnd != null) {

                    val drawableWidth =
                        drawableEnd.bounds.width()

                    if (event.x >=
                        etConfirmPassword.width -
                        drawableWidth -
                        50
                    ) {

                        toggleConfirmPasswordVisibility()

                        return@setOnTouchListener true
                    }
                }
            }

            false
        }


        // -----------------------------------------------------
        // Register
        // -----------------------------------------------------

        btnRegister.setOnClickListener {

            validateAndRegister()
        }


        // -----------------------------------------------------
        // Login
        // -----------------------------------------------------

        tvLogin.setOnClickListener {

            finish()
        }
    }


    // =========================================================
    // Password Visibility
    // =========================================================

    private fun togglePasswordVisibility() {

        if (isPasswordVisible) {

            // Hide password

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

            // Show password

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

        etPassword.setSelection(
            etPassword.text.length
        )
    }


    // =========================================================
    // Confirm Password Visibility
    // =========================================================

    private fun toggleConfirmPasswordVisibility() {

        if (isConfirmPasswordVisible) {

            // Hide password

            etConfirmPassword.transformationMethod =
                PasswordTransformationMethod.getInstance()

            etConfirmPassword.setCompoundDrawablesWithIntrinsicBounds(
                0,
                0,
                R.drawable.ic_visibility_off,
                0
            )

            isConfirmPasswordVisible = false

        } else {

            // Show password

            etConfirmPassword.transformationMethod =
                HideReturnsTransformationMethod.getInstance()

            etConfirmPassword.setCompoundDrawablesWithIntrinsicBounds(
                0,
                0,
                R.drawable.ic_visibility,
                0
            )

            isConfirmPasswordVisible = true
        }

        etConfirmPassword.setSelection(
            etConfirmPassword.text.length
        )
    }


    // =========================================================
    // Validation
    // =========================================================

    private fun validateAndRegister() {

        val fullName =
            etFullName.text.toString().trim()

        val email =
            etEmail.text.toString().trim()

        val mobile =
            etMobile.text.toString().trim()

        val password =
            etPassword.text.toString().trim()

        val confirmPassword =
            etConfirmPassword.text.toString().trim()


        // Full Name
        if (fullName.isEmpty()) {

            etFullName.error =
                "Enter full name"

            etFullName.requestFocus()

            return
        }


        // Email
        if (email.isEmpty()) {

            etEmail.error =
                "Enter email"

            etEmail.requestFocus()

            return
        }


        if (!android.util.Patterns.EMAIL_ADDRESS
                .matcher(email)
                .matches()
        ) {

            etEmail.error =
                "Enter a valid email"

            etEmail.requestFocus()

            return
        }


        // Mobile
        if (mobile.isEmpty()) {

            etMobile.error =
                "Enter mobile number"

            etMobile.requestFocus()

            return
        }


        if (mobile.length != 10) {

            etMobile.error =
                "Enter valid 10 digit mobile number"

            etMobile.requestFocus()

            return
        }


        // Password
        if (password.isEmpty()) {

            etPassword.error =
                "Enter password"

            etPassword.requestFocus()

            return
        }


        if (password.length < 6) {

            etPassword.error =
                "Password must be at least 6 characters"

            etPassword.requestFocus()

            return
        }


        // Confirm Password
        if (confirmPassword.isEmpty()) {

            etConfirmPassword.error =
                "Confirm password"

            etConfirmPassword.requestFocus()

            return
        }


        // Password Match
        if (password != confirmPassword) {

            etConfirmPassword.error =
                "Passwords do not match"

            etConfirmPassword.requestFocus()

            return
        }


        // Everything valid
        registerUser(
            fullName = fullName,
            email = email,
            mobile = mobile,
            password = password
        )
    }


    // =========================================================
    // Register User
    // =========================================================

    private fun registerUser(
        fullName: String,
        email: String,
        mobile: String,
        password: String
    ) {

        val request = RegisterRequest(
            name = fullName,
            email = email,
            mobileNumber = mobile,
            password = password
        )
        loadingDialog.show()
        RetrofitClient.apiService
            .register(request)
            .enqueue(object : Callback<AuthResponse> {

                override fun onResponse(
                    call: Call<AuthResponse>,
                    response: Response<AuthResponse>
                ) {
                    loadingDialog.dismiss()

                    if (response.isSuccessful) {

                        val result = response.body()

                        if (result?.success == true) {

                            Toast.makeText(
                                this@RegisterActivity,
                                result.message,
                                Toast.LENGTH_SHORT
                            ).show()

                            finish()

                        } else {

                            Toast.makeText(
                                this@RegisterActivity,
                                result?.message ?: "Registration failed",
                                Toast.LENGTH_SHORT
                            ).show()
                        }

                    } else {

                        // Backend error response
                        val errorBody = response.errorBody()?.string()

                        try {

                            val errorResponse = Gson().fromJson(
                                errorBody,
                                AuthResponse::class.java
                            )

                            Toast.makeText(
                                this@RegisterActivity,
                                errorResponse.message,
                                Toast.LENGTH_SHORT
                            ).show()

                        } catch (e: Exception) {

                            Toast.makeText(
                                this@RegisterActivity,
                                "Registration failed: ${response.code()}",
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
                        "REGISTER_API",
                        "Error: ${t.message}",
                        t
                    )

                    Toast.makeText(
                        this@RegisterActivity,
                        "Network error: ${t.message}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            })
    }
}