package com.gdg.nits.merchandisestore

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.gdg.nits.merchandisestore.databinding.ActivityOrderConfirmationBinding
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID

class OrderConfirmationActivity : AppCompatActivity() {

    private lateinit var binding: ActivityOrderConfirmationBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOrderConfirmationBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Get data from intent
        val totalAmount = intent.getIntExtra("TOTAL_AMOUNT", 0)
        val productName = intent.getStringExtra("PRODUCT_NAME") ?: "Your order"
        val quantity = intent.getIntExtra("PRODUCT_QUANTITY", 1)
        val productSize = intent.getStringExtra("PRODUCT_SIZE") ?: "M"
        val paymentMethod = intent.getStringExtra("PAYMENT_METHOD") ?: "Credit Card"

        setupOrderDetails(totalAmount, productName, quantity, productSize, paymentMethod)
        setupClickListeners()
    }

    private fun setupOrderDetails(totalAmount: Int, productName: String, quantity: Int, productSize: String, paymentMethod: String) {
        // Generate random order ID
        val orderId = "#${UUID.randomUUID().toString().substring(0, 8).uppercase()}"

        // Calculate delivery date (3-5 days from now)
        val deliveryDate = calculateDeliveryDate()

        binding.orderIdText.text = orderId
        binding.productNameText.text = productName
        binding.sizeText.text = productSize
        binding.quantityText.text = quantity.toString()
        binding.totalAmountText.text = "₹$totalAmount"
        binding.paymentMethodText.text = paymentMethod
        binding.deliveryDateText.text = deliveryDate
    }

    private fun calculateDeliveryDate(): String {
        val calendar = java.util.Calendar.getInstance()
        calendar.add(java.util.Calendar.DAY_OF_YEAR, 3) // Minimum 3 days
        val minDate = calendar.time

        calendar.add(java.util.Calendar.DAY_OF_YEAR, 2) // Maximum 5 days
        val maxDate = calendar.time

        val dateFormat = SimpleDateFormat("MMM dd", Locale.getDefault())
        return "${dateFormat.format(minDate)} - ${dateFormat.format(maxDate)}"
    }

    private fun setupClickListeners() {
        binding.trackOrderButton.setOnClickListener {
            Toast.makeText(this, "Track order feature coming soon!", Toast.LENGTH_SHORT).show()
        }

        binding.continueShoppingButton.setOnClickListener {
            // Go back to main store activity and clear the back stack
            val intent = Intent(this, StoreActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            }
            startActivity(intent)
            finish()
        }
    }

    // Handle back button press
    override fun onBackPressed() {
        // Prevent going back to cart, go directly to store
        val intent = Intent(this, StoreActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
        }
        startActivity(intent)
        finish()
    }
}