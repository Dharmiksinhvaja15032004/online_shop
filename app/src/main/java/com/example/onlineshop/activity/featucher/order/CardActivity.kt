package com.example.onlineshop.activity.featucher.order

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.onlineshop.R
import com.example.onlineshop.activity.featucher.order.adapter.recCardAdaptzer
import com.example.onlineshop.activity.featucher.order.model.CardModel
import com.example.onlineshop.databinding.ActivityCardBinding

class CardActivity : AppCompatActivity() {
    lateinit var binding : ActivityCardBinding
    lateinit var cardList : List<CardModel>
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
        cardList = listOf(
            CardModel("Cloth", "$30", "1"),
            CardModel("Cloth", "$30", "1"),
            CardModel("Cloth", "$30", "1"),
            CardModel("Cloth", "$30", "1"),
        )
        binding.include.appbarText.setText("Card Page")
        binding.include.backButtton.setOnClickListener { backOnClick() }
        binding.recCard.layoutManager = LinearLayoutManager(this)
        binding.recCard.adapter = recCardAdaptzer(cardList)
        binding.placeOrder.setOnClickListener { placeOrderOnClick() }
    }

    private fun placeOrderOnClick() {
        val intent = Intent(this, PlaceOrderActivity::class.java)
        startActivity(intent)
    }

    private fun backOnClick() {
        finish()
    }
}