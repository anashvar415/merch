package com.gdg.nits.merchandisestore

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.gdg.nits.merchandisestore.databinding.ActivityProductDetailBinding
import com.google.android.material.button.MaterialButton

class ProductDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProductDetailBinding
    private var quantity = 1
    private lateinit var productName: String
    private var productPrice: Int = 0
    private var productImageRes: Int = 0
    private var selectedSize: String = "M" // Default size

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProductDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Get product data from intent
        productName = intent.getStringExtra("PRODUCT_NAME") ?: "Product"
        productPrice = intent.getIntExtra("PRODUCT_PRICE", 0)
        productImageRes = intent.getIntExtra("PRODUCT_IMAGE", android.R.drawable.ic_menu_gallery)

        // Set up UI with product data
        setupUI()
        setupSizeSelection()
        setupClickListeners()
    }

    private fun setupUI() {
        binding.productDetailName.text = productName
        binding.productDetailPrice.text = "₹$productPrice"
        binding.productDetailImage.setImageResource(productImageRes)
        binding.quantityText.text = quantity.toString()

        // Set up quantity controls
        binding.btnDecrease.setOnClickListener {
            if (quantity > 1) {
                quantity--
                binding.quantityText.text = quantity.toString()
            }
        }

        binding.btnIncrease.setOnClickListener {
            quantity++
            binding.quantityText.text = quantity.toString()
        }
    }

    private fun setupSizeSelection() {
        // Set default selection (Medium) - Use post to ensure UI is ready
        binding.root.post {
            updateSizeButtonAppearance(binding.btnSizeM, true)
        }

        val sizeButtons = listOf(
            binding.btnSizeS,
            binding.btnSizeM,
            binding.btnSizeL,
            binding.btnSizeXL
        )

        sizeButtons.forEach { button ->
            button.setOnClickListener {
                selectedSize = button.tag.toString()
                // Update all buttons appearance
                sizeButtons.forEach { btn ->
                    updateSizeButtonAppearance(btn, btn == button)
                }
            }
        }
    }

    private fun updateSizeButtonAppearance(button: MaterialButton, isSelected: Boolean) {
        if (isSelected) {
            // Selected state - Blue background with white text
            button.setBackgroundColor(0xFF1976D2.toInt())
            button.setTextColor(0xFFFFFFFF.toInt())
        } else {
            // Unselected state - Light gray background with black text
            button.setBackgroundColor(0xFFE0E0E0.toInt())
            button.setTextColor(0xFF000000.toInt())
        }

        // Ensure the button is visible by setting corner radius and removing any tint
        button.cornerRadius = 52 // Make it circular
        button.strokeWidth = 0 // Remove any border
    }

    private fun setupClickListeners() {
        // Add to cart button - Navigates to CartActivity
        binding.addToCartDetailButton.setOnClickListener {
            val intent = Intent(this, CartActivity::class.java).apply {
                putExtra("PRODUCT_NAME", productName)
                putExtra("PRODUCT_PRICE", productPrice)
                putExtra("PRODUCT_IMAGE", productImageRes)
                putExtra("PRODUCT_QUANTITY", quantity)
                putExtra("PRODUCT_SIZE", selectedSize)
            }
            startActivity(intent)
        }

        // Buy now button - Directly goes to checkout
        binding.buyNowButton.setOnClickListener {
            val totalAmount = productPrice * quantity

            val intent = Intent(this, CartActivity::class.java).apply {
                putExtra("PRODUCT_NAME", productName)
                putExtra("PRODUCT_PRICE", productPrice)
                putExtra("PRODUCT_IMAGE", productImageRes)
                putExtra("PRODUCT_QUANTITY", quantity)
                putExtra("PRODUCT_SIZE", selectedSize)
                putExtra("TOTAL_AMOUNT", totalAmount)
                putExtra("DIRECT_CHECKOUT", true)
            }
            startActivity(intent)
            Toast.makeText(this, "Proceeding to checkout", Toast.LENGTH_SHORT).show()
        }
    }
}