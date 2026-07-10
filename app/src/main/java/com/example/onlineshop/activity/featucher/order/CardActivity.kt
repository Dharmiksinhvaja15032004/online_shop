package com.example.onlineshop.activity.featucher.order

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.onlineshop.R
import com.example.onlineshop.activity.featucher.order.adapter.recCardAdaptzer
import com.example.onlineshop.activity.featucher.order.model.CardModel
import com.example.onlineshop.activity.supabase.cardProduct.CardProduct
import com.example.onlineshop.activity.supabase.cardProduct.CardProductModel
import com.example.onlineshop.databinding.ActivityCardBinding
import kotlinx.coroutines.launch

class CardActivity : AppCompatActivity() {
    lateinit var binding : ActivityCardBinding
    lateinit var cardList : List<CardProductModel>
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityCardBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        lifecycleScope.launch {
            binding.progressBar.visibility = View.VISIBLE
            loadCart()
            binding.progressBar.visibility = View.GONE
        }
        binding.include.appbarText.setText("Card Page")
        binding.include.backButtton.setOnClickListener { backOnClick() }
        binding.recCard.layoutManager = LinearLayoutManager(this)
        binding.placeOrder.setOnClickListener {
            binding.progressBar.visibility = View.VISIBLE
            placeOrderOnClick()
            binding.progressBar.visibility = View.GONE
        }
    }
    private fun loadCart() {
        lifecycleScope.launch {
            binding.progressBar.visibility = View.VISIBLE
            cardList = CardProduct().fatchData()
            binding.progressBar.visibility = View.GONE
            if (cardList.isEmpty()){
                binding.relativeLayout.visibility = View.GONE
                binding.txtNoProduct2.visibility = View.VISIBLE
                binding.recCard.visibility = View.GONE
            }else{
                binding.relativeLayout.visibility = View.VISIBLE
                binding.txtNoProduct2.visibility = View.GONE
                binding.recCard.visibility = View.VISIBLE
                binding.recCard.adapter = recCardAdaptzer(
                    cardList.toMutableList(),
                    onDelete = { loadCart() },
                    onQuantityChanged = { updatePrice() }
                )
                updatePrice()
            }
        }
    }

    private fun placeOrderOnClick() {
        if (cardList.isEmpty()) {
            Toast.makeText(this, "Cart is empty", Toast.LENGTH_SHORT).show()
        } else {
            val intent = Intent(this, PlaceOrderActivity::class.java).apply {
                putExtra("cardList", ArrayList(cardList))
            }
            startActivity(intent)
        }
    }
    private fun backOnClick() {
        finish()
    }
    private fun updatePrice() {
        val itemCount = cardList.size
        var subtotal = 0.0
        cardList.forEach { item ->
            val price = item.price.toDoubleOrNull() ?: 0.0
            val quantity = item.quantity.toIntOrNull() ?: 1
            subtotal += price * quantity
        }
        val discount = 0.0
        val delivery = 0.0
        val total = subtotal - discount + delivery
        binding.text5.text = itemCount.toString()
        binding.text6.text = "$subtotal"
        binding.text10.text = "$total"
    }
}