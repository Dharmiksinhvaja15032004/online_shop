package com.example.onlineshop.activity.product

import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.FrameLayout
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContentProviderCompat.requireContext
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import com.example.onlineshop.R
import com.example.onlineshop.activity.supabase.cardProduct.CardProduct
import com.example.onlineshop.activity.supabase.cardProduct.CardProductModel
import com.example.onlineshop.activity.viewModel.ShardView
import com.example.onlineshop.databinding.ActivityProductViewBinding
import kotlinx.coroutines.launch

class ProductViewActivity : AppCompatActivity() {
    lateinit var binding: ActivityProductViewBinding
    var name = ""
    var price = ""
    var description = ""
    var s = ""
    var m = ""
    var l = ""
    var xl = ""
    var id = ""
    var quantitySize = 1
    var quantity = 1
    var size = ""
    var images = listOf<String>()
    private var currentIndex = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityProductViewBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        name = intent.getStringExtra("name").toString()
        price = intent.getStringExtra("price").toString()
        description = intent.getStringExtra("description").toString()
        s = intent.getStringExtra("s").toString()
        m = intent.getStringExtra("m").toString()
        l = intent.getStringExtra("l").toString()
        xl = intent.getStringExtra("xl").toString()
        id = intent.getStringExtra("id").toString()
        images = intent.getStringArrayListExtra("images") ?: arrayListOf()

        binding.backButtton.setOnClickListener { backOnClick() }
        binding.nameCloth.setText(name)
        binding.pricesCloth.setText("₹${price}")
        binding.descriptiontext.setText(description)
        binding.sizeS.visibility = if (s != "0") View.VISIBLE else View.GONE
        binding.sizeM.visibility = if (m != "0") View.VISIBLE else View.GONE
        binding.sizeL.visibility = if (l != "0") View.VISIBLE else View.GONE
        binding.sizeXL.visibility = if (xl != "0") View.VISIBLE else View.GONE

        binding.sizeS.text = "S"
        binding.sizeM.text = "M"
        binding.sizeL.text = "L"
        binding.sizeXL.text = "XL"

        binding.sizeM.setOnClickListener {
            setTextView(m)
            size = "M"
            it.setBackgroundResource(R.drawable.main_background)
            binding.sizeL.setBackgroundResource(R.drawable.bottom_background)
            binding.sizeS.setBackgroundResource(R.drawable.bottom_background)
            binding.sizeXL.setBackgroundResource(R.drawable.bottom_background)
        }
        binding.sizeL.setOnClickListener {
            setTextView(l)
            size = "L"
            it.setBackgroundResource(R.drawable.main_background)
            binding.sizeM.setBackgroundResource(R.drawable.bottom_background)
            binding.sizeS.setBackgroundResource(R.drawable.bottom_background)
            binding.sizeXL.setBackgroundResource(R.drawable.bottom_background)
        }
        binding.sizeS.setOnClickListener {
            setTextView(s)
            size = "S"
            it.setBackgroundResource(R.drawable.main_background)
            binding.sizeL.setBackgroundResource(R.drawable.bottom_background)
            binding.sizeM.setBackgroundResource(R.drawable.bottom_background)
            binding.sizeXL.setBackgroundResource(R.drawable.bottom_background)
        }
        binding.sizeXL.setOnClickListener {
            setTextView(xl)
            size = "XL"
            it.setBackgroundResource(R.drawable.main_background)
            binding.sizeL.setBackgroundResource(R.drawable.bottom_background)
            binding.sizeS.setBackgroundResource(R.drawable.bottom_background)
            binding.sizeM.setBackgroundResource(R.drawable.bottom_background)
        }
        binding.imageView.setFactory {
            ImageView(this).apply {
                layoutParams = FrameLayout.LayoutParams(
                    FrameLayout.LayoutParams.MATCH_PARENT,
                    FrameLayout.LayoutParams.MATCH_PARENT
                )
                scaleType = ImageView.ScaleType.CENTER_CROP
            }
        }
        images = intent.getStringArrayListExtra("images") ?: arrayListOf()
        if (images.isNotEmpty()) {
            Glide.with(this)
                .load(images[0])
                .into(binding.imageView.nextView as ImageView)

            binding.imageView.showNext()
        }
        binding.nextImageButton.setOnClickListener { nextButtonOnClick() }
        binding.previousImageButton.setOnClickListener { previousButtonOnClick() }
        binding.addToCard.setOnClickListener {
            lifecycleScope.launch {
                id = intent.getStringExtra("id").toString()
                addToCard(email = ShardView.email, productid = id)
            }
        }
        binding.btnPlus.setOnClickListener {
            var qty = binding.Quantity.text.toString().toIntOrNull() ?: 1
            if (qty < quantitySize) {
                qty++
                binding.Quantity.setText(qty.toString())
                binding.QuantityLayout.error = null
            } else {
                binding.QuantityLayout.error = "Only $quantitySize items available"
            }
        }

        binding.btnMinus.setOnClickListener {
            var qty = binding.Quantity.text.toString().toIntOrNull() ?: 1
            if (qty > 1) {
                qty--
                binding.Quantity.setText(qty.toString())
                binding.QuantityLayout.error = null
            }
        }
    }

    fun nextButtonOnClick() {

        if (images.isNotEmpty()) {

            currentIndex++

            if (currentIndex >= images.size)
                currentIndex = 0

            Glide.with(this)
                .load(images[currentIndex])
                .into(binding.imageView.nextView as ImageView)

            binding.imageView.showNext()
        }

    }

    fun previousButtonOnClick() {

        if (images.isNotEmpty()) {

            currentIndex--

            if (currentIndex < 0)
                currentIndex = images.size - 1

            Glide.with(this)
                .load(images[currentIndex])
                .into(binding.imageView.nextView as ImageView)

            binding.imageView.showNext()
        }
    }
    suspend fun addToCard(email: String, productid: String) {
        val qty = binding.Quantity.text.toString().toIntOrNull()
        when {
            qty == null -> {
                binding.QuantityLayout.error = "Enter quantity"
                return
            }
            qty < 1 -> {
                binding.QuantityLayout.error = "Minimum quantity is 1"
                return
            }
            qty > quantitySize -> {
                binding.QuantityLayout.error = "Only $quantitySize items available"
                return
            }
            else -> {
                binding.QuantityLayout.error = null

                val addProduct = CardProductModel(
                    emailid = email,
                    productid = productid.toInt(),
                    quantity = qty.toString(),
                    size = size,
                    name = name,
                    price = price,
                    image = images[0]
                )
                CardProduct().addData(addProduct)
                finish()
            }
        }
    }

    fun setTextView(s: String) {
        quantitySize = s.toInt()
        binding.Quantity.setText("1")
        binding.QuantityLayout.visibility = View.VISIBLE
    }

    fun backOnClick() {
        finish()
    }
}