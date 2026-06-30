package com.example.onlineshop.activity.featucher.order.adapter

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.core.content.ContextCompat.startActivity
import androidx.recyclerview.widget.RecyclerView
import com.example.onlineshop.R
import com.example.onlineshop.activity.featucher.order.OrderStatusViewActivity
import com.example.onlineshop.activity.featucher.order.PlaceOrderActivity
import com.example.onlineshop.activity.featucher.order.model.CardModel
import com.example.onlineshop.activity.featucher.order.model.OrdersModel

class OrderAdapter(private val items: List<OrdersModel>): RecyclerView.Adapter<OrderAdapter.myViewHolder>(){
    class myViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val nameText : TextView
        val priceText : TextView
        val statusText : TextView
        init {
            nameText = view.findViewById(R.id.titleText)
            priceText = view.findViewById(R.id.infoText)
            statusText = view.findViewById(R.id.statusText)
        }
    }
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): myViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.order_completed_layout,parent,false)
        return myViewHolder(view)
    }

    override fun onBindViewHolder(viewholder: myViewHolder, position: Int) {
        val item = items[position]
        viewholder.nameText.text = item.name
        viewholder.priceText.text = item.price
        viewholder.statusText.text = item.status

        viewholder.itemView.setOnClickListener {
            val intent = Intent(viewholder.itemView.context, OrderStatusViewActivity::class.java)
            viewholder.itemView.context.startActivity(intent)
        }
    }


    override fun getItemCount() = items.size
}