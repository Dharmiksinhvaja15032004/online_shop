package com.example.onlineshop.activity.featucher.order

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.onlineshop.R
import com.example.onlineshop.activity.featucher.order.adapter.OrderAdapter
import com.example.onlineshop.activity.featucher.order.adapter.OrderViewAdapter
import com.example.onlineshop.activity.featucher.order.adapter.PlaceOrderAdapter
import com.example.onlineshop.activity.featucher.order.model.PlaceOrderModel
import com.example.onlineshop.activity.supabase.order.OrderData
import com.example.onlineshop.activity.supabase.order.OrderDataModel
import com.example.onlineshop.databinding.ActivityOrderStatusViewBinding
import kotlinx.coroutines.launch

class OrderStatusViewActivity : AppCompatActivity() {
    lateinit var binding : ActivityOrderStatusViewBinding
    var status = ""
    lateinit var OrderList : OrderDataModel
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
        lifecycleScope.launch {
            binding.progressBar.visibility = View.VISIBLE
            OrderList = intent.getSerializableExtra("status") as OrderDataModel
            binding.recPlacesCard.adapter = OrderViewAdapter(OrderList)
            binding.progressBar.visibility = View.GONE
        }
        binding.include.backButtton.setOnClickListener { backOnClick() }
        binding.close.setOnClickListener { closeOnClick() }
        binding.recPlacesCard.layoutManager = LinearLayoutManager(this)

    }

    fun closeOnClick() {
        finish()
    }

    fun backOnClick() {
        finish()
    }
}