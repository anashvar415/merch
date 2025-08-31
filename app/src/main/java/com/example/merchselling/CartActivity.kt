package com.gdg.nits.merchandisestore

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.gdg.nits.merchandisestore.databinding.ActivityCartBinding

class CartActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCartBinding
    private var subtotal = 0
    private val shipping = 50
    private var quantity = 1
    private var itemPrice = 0
    private var productName = ""
    private var productSize = "M" // Default size

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCartBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Get product data from intent
        productName = intent.getStringExtra("PRODUCT_NAME") ?: "Product"
        itemPrice = intent.getIntExtra("PRODUCT_PRICE", 0)
        val productImageRes = intent.getIntExtra("PRODUCT_IMAGE", android.R.drawable.ic_menu_gallery)
        quantity = intent.getIntExtra("PRODUCT_QUANTITY", 1)
        productSize = intent.getStringExtra("PRODUCT_SIZE") ?: "M" // Get the selected size

        // Set up the single cart item
        setupCartItem(productName, itemPrice, productSize)
        setupClickListeners()
        updateOrderSummary()

        // Show message for Buy Now purchases
        val isBuyNow = intent.getBooleanExtra("DIRECT_CHECKOUT", false)
        if (isBuyNow) {
            Toast.makeText(this, "Review your order and proceed to checkout", Toast.LENGTH_LONG).show()
        }
    }

    private fun setupCartItem(name: String, price: Int, size: String) {
        binding.cartItemName.text = name
        binding.cartItemPrice.text = "₹$price"
        binding.quantityText.text = quantity.toString()

        // You can display the size in the cart item if you want
        // For example, you could add a TextView for size in your layout
        // binding.cartItemSize.text = "Size: $size"

        // Set up quantity controls
        binding.btnDecrease.setOnClickListener {
            if (quantity > 1) {
                quantity--
                binding.quantityText.text = quantity.toString()
                updateOrderSummary()
            }
        }

        binding.btnIncrease.setOnClickListener {
            quantity++
            binding.quantityText.text = quantity.toString()
            updateOrderSummary()
        }
    }

    private fun updateOrderSummary() {
        subtotal = itemPrice * quantity
        binding.subtotalText.text = "₹$subtotal"
        binding.shippingText.text = "₹$shipping"
        val total = subtotal + shipping
        binding.totalText.text = "₹$total"
    }

    private fun setupClickListeners() {
        binding.checkoutButton.setOnClickListener {
            if (quantity == 0) {
                Toast.makeText(this, "Your cart is empty", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Calculate total amount including shipping
            val totalAmount = subtotal + shipping

            // Create intent to go to OrderConfirmationActivity
            val intent = Intent(this, OrderConfirmationActivity::class.java).apply {
                putExtra("TOTAL_AMOUNT", totalAmount)
                putExtra("PRODUCT_NAME", productName)
                putExtra("PRODUCT_QUANTITY", quantity)
                putExtra("PRODUCT_SIZE", productSize) // Pass the size to order confirmation
                putExtra("PAYMENT_METHOD", "Credit Card")
            }
            startActivity(intent)
        }

        binding.continueShoppingButton.setOnClickListener {
            // Go back to store activity
            val intent = Intent(this, StoreActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }
    }

    // Handle back button press
    override fun onBackPressed() {
        super.onBackPressed()
    }
}