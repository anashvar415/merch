package com.gdg.nits.merchandisestore

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.gdg.nits.merchandisestore.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupClickListeners()
    }

    private fun setupClickListeners() {
        binding.signInButton.setOnClickListener {
            val email = binding.emailEditText.text.toString().trim()
            val password = binding.passwordEditText.text.toString()

            if (validateInputs(email, password)) {
                // For demo purposes, we'll just navigate to the store
                // In a real app, you would authenticate with a backend here
                navigateToStore()
            }
        }

        binding.signUpText.setOnClickListener {
            // Switch to sign up mode or navigate to sign up screen
            Toast.makeText(this, "Sign up functionality coming soon", Toast.LENGTH_SHORT).show()
        }
    }

    private fun validateInputs(email: String, password: String): Boolean {
        if (email.isEmpty()) {
            binding.emailEditText.error = "Email is required"
            binding.emailEditText.requestFocus()
            return false
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.emailEditText.error = "Please enter a valid email"
            binding.emailEditText.requestFocus()
            return false
        }

        if (password.isEmpty()) {
            binding.passwordEditText.error = "Password is required"
            binding.passwordEditText.requestFocus()
            return false
        }

        if (password.length < 6) {
            binding.passwordEditText.error = "Password must be at least 6 characters"
            binding.passwordEditText.requestFocus()
            return false
        }

        return true
    }

    private fun navigateToStore() {
        val intent = Intent(this, StoreActivity::class.java)
        startActivity(intent)
        finish() // Close the login activity so user can't go back
    }

    // Optional: You can add this method to handle back button press
    override fun onBackPressed() {
        // Exit the app when back button is pressed from login screen
        finishAffinity()
    }
}