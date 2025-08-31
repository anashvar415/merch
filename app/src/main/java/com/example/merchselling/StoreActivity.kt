package com.gdg.nits.merchandisestore

import android.content.Intent
import android.graphics.Rect
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.gdg.nits.merchandisestore.databinding.ActivityStoreBinding

class StoreActivity : AppCompatActivity() {

    private lateinit var binding: ActivityStoreBinding
    private lateinit var productAdapter: ProductAdapter
    private val products = mutableListOf<Product>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityStoreBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupProducts()
        setupRecyclerView()
    }

    private fun setupProducts() {
        products.add(Product("GDGC T-Shirt White", 499, R.drawable.tshirt_white))
        products.add(Product("GDGC T-Shirt Black", 499, R.drawable.tshirt_black))
    }

    private fun setupRecyclerView() {
        productAdapter = ProductAdapter(products)

        productAdapter.setOnItemClickListener(object : ProductAdapter.OnItemClickListener {
            override fun onItemClick(product: Product) {
                val intent = Intent(this@StoreActivity, ProductDetailActivity::class.java).apply {
                    putExtra("PRODUCT_NAME", product.name)
                    putExtra("PRODUCT_PRICE", product.price)
                    putExtra("PRODUCT_IMAGE", product.imageRes)
                }
                startActivity(intent)
            }
        })

        binding.productsRecyclerView.apply {
            layoutManager = LinearLayoutManager(this@StoreActivity)
            adapter = productAdapter
            addItemDecoration(SpacingItemDecoration(16))
        }
    }
}

data class Product(
    val name: String,
    val price: Int,
    val imageRes: Int
)

class SpacingItemDecoration(private val spacing: Int) : RecyclerView.ItemDecoration() {
    override fun getItemOffsets(
        outRect: Rect,
        view: View,
        parent: RecyclerView,
        state: RecyclerView.State
    ) {
        outRect.left = spacing
        outRect.right = spacing
        outRect.bottom = spacing
        outRect.top = spacing
    }
}