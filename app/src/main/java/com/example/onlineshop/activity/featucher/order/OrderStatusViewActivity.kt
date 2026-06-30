package com.example.onlineshop.activity.featucher.order

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.onlineshop.R
import com.example.onlineshop.activity.featucher.order.adapter.PlaceOrderAdapter
import com.example.onlineshop.activity.featucher.order.model.PlaceOrderModel
import com.example.onlineshop.databinding.ActivityOrderStatusViewBinding

class OrderStatusViewActivity : AppCompatActivity() {
    lateinit var binding : ActivityOrderStatusViewBinding

    lateinit var OrderList : List<PlaceOrderModel>
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityOrderStatusViewBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        binding.include.appbarText.setText("Order Status")
        OrderList = listOf(
            PlaceOrderModel("Cloth", "$30"),
            PlaceOrderModel("Cloth", "$30"),
            PlaceOrderModel("Cloth", "$30"),
            PlaceOrderModel("Cloth", "$30"),
        )

        binding.include.backButtton.setOnClickListener { backOnClick() }
        binding.close.setOnClickListener { closeOnClick() }
        binding.recPlacesCard.layoutManager = LinearLayoutManager(this)
        binding.recPlacesCard.adapter = PlaceOrderAdapter(OrderList)

    }

    fun closeOnClick() {
        finish()
    }

    fun backOnClick() {
        finish()
    }
}