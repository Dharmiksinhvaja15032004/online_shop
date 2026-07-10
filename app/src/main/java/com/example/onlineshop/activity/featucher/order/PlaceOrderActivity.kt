package com.example.onlineshop.activity.featucher.order

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.onlineshop.R
import com.example.onlineshop.activity.featucher.order.adapter.PlaceOrderAdapter
import com.example.onlineshop.activity.homepage.HomePageActivity
import com.example.onlineshop.activity.supabase.cardProduct.CardProductModel
import com.example.onlineshop.activity.supabase.order.OrderData
import com.example.onlineshop.activity.supabase.order.OrderDataModel
import com.example.onlineshop.databinding.ActivityPlaceOrderBinding
import kotlinx.coroutines.launch
import org.json.JSONObject
import com.razorpay.Checkout
import com.razorpay.PaymentResultWithDataListener
import com.razorpay.PaymentData
import com.razorpay.PaymentResultListener
import com.razorpay.Checkout.*
import org.json.JSONException
import android.widget.Toast

class PlaceOrderActivity : AppCompatActivity() , PaymentResultWithDataListener {
    lateinit var binding : ActivityPlaceOrderBinding
    lateinit var placeOrderList : List<CardProductModel>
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
        placeOrderList = intent.getSerializableExtra("cardList") as List<CardProductModel>
        updatePrice()
        binding.autoCompleteTextView2.setAdapter(adapterCard)
        binding.include.backButtton.setOnClickListener { backOnClick() }
        binding.placeOrder.setOnClickListener {
            binding.progressBar.visibility = View.VISIBLE
            placeOrderOnClick()
            binding.progressBar.visibility = View.GONE
        }
        binding.recPlacesCard.layoutManager = LinearLayoutManager(this)
        binding.recPlacesCard.adapter = PlaceOrderAdapter(placeOrderList)
    }
    override fun onPaymentSuccess(razorpayPaymentId: String?, paymentData: PaymentData?) {
        Toast.makeText(this, "Payment Success", Toast.LENGTH_SHORT).show()
        lifecycleScope.launch {
            val orderData = OrderData()
            placeOrderList.forEach { item ->
                orderData.addData(
                    OrderDataModel(
                        email = item.emailid,
                        quantity = item.quantity,
                        size = item.size,
                        name = item.name,
                        price = item.price,
                        status = "Complete",
                        image = item.image
                    )
                )
            }
            val intent = Intent(this@PlaceOrderActivity, HomePageActivity::class.java)
            startActivity(intent)
            finishAffinity()
        }
    }

    override fun onPaymentError(code: Int, response: String?, paymentData: PaymentData?) {
        Toast.makeText(this, "Payment Failed: $response", Toast.LENGTH_SHORT).show()
    }
    fun placeOrderOnClick() {
        val amt = binding.text6.text.toString()
        val amount = Math.round(amt.toFloat() * 100).toInt()
        val checkout = Checkout()
        checkout.setKeyID("rzp_test_TBMCobjCUcK2OU")
        val obj = JSONObject()
        try {
            obj.put("name", "Geeks for Geeks")
            obj.put("description", "Test payment")
            obj.put("theme.color", "")
            obj.put("currency", "INR")
            obj.put("amount", amount)
            obj.put("prefill.contact", "9284064503")
            obj.put("prefill.email", "chaitanyamunje@gmail.com")
            checkout.open(this, obj)
        } catch (e: JSONException) {
            e.printStackTrace()
        }


    }
    fun backOnClick() {
        finish()
    }
    private fun updatePrice() {
        val itemCount = placeOrderList.size
        var subtotal = 0.0
        placeOrderList.forEach { item ->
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