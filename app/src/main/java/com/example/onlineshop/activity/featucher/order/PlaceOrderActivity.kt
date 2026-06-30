package com.example.onlineshop.activity.featucher.order

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.onlineshop.R
import com.example.onlineshop.activity.featucher.order.adapter.PlaceOrderAdapter
import com.example.onlineshop.activity.featucher.order.adapter.recCardAdaptzer
import com.example.onlineshop.activity.featucher.order.model.PlaceOrderModel
import com.example.onlineshop.activity.homepage.HomePageActivity
import com.example.onlineshop.databinding.ActivityPlaceOrderBinding

class PlaceOrderActivity : AppCompatActivity() {
    lateinit var binding : ActivityPlaceOrderBinding
    lateinit var placeOrderList : List<PlaceOrderModel>
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityPlaceOrderBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        binding.include.appbarText.setText("Place Order")
        val languages = resources.getStringArray(R.array.programming_languages)
        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_dropdown_item_1line,
            languages
        )
        binding.autoCompleteTextView.setAdapter(adapter)
        val languagesCard = resources.getStringArray(R.array.card_method)
        val adapterCard = ArrayAdapter(
            this,
            android.R.layout.simple_dropdown_item_1line,
            languagesCard
        )
        placeOrderList = listOf(
            PlaceOrderModel("Cloth", "$30"),
            PlaceOrderModel("Cloth", "$30"),
            PlaceOrderModel("Cloth", "$30"),
            PlaceOrderModel("Cloth", "$30"),
        )
        binding.autoCompleteTextView2.setAdapter(adapterCard)
        binding.include.backButtton.setOnClickListener { backOnClick() }
        binding.placeOrder.setOnClickListener { placeOrderOnClick() }
        binding.recPlacesCard.layoutManager = LinearLayoutManager(this)
        binding.recPlacesCard.adapter = PlaceOrderAdapter(placeOrderList)
    }

    fun placeOrderOnClick() {
        val intent = Intent(this, HomePageActivity::class.java)
        startActivity(intent)
        finishAffinity()
    }

    fun backOnClick() {
        finish()
    }
}