package com.example.onlineshop.activity.featucher.order.adapter

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat.startActivity
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.onlineshop.R
import com.example.onlineshop.activity.featucher.order.OrderStatusViewActivity
import com.example.onlineshop.activity.featucher.order.PlaceOrderActivity
import com.example.onlineshop.activity.featucher.order.model.CardModel
import com.example.onlineshop.activity.featucher.order.model.OrdersModel
import com.example.onlineshop.activity.supabase.order.OrderDataModel
import kotlin.collections.isNotEmpty

class OrderAdapter(private val items: List<OrderDataModel>, ) :
    RecyclerView.Adapter<OrderAdapter.myViewHolder>() {
    class myViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val nameText: TextView
        val priceText: TextView
        val statusText: TextView
        val image: ImageView

        init {
            nameText = view.findViewById(R.id.titleText)
            priceText = view.findViewById(R.id.infoText)
            statusText = view.findViewById(R.id.statusText)
            image = view.findViewById(R.id.image)
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): myViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.order_completed_layout, parent, false)
        return myViewHolder(view)
    }

    override fun onBindViewHolder(viewholder: myViewHolder, position: Int) {
        val item = items[position]
        viewholder.nameText.text = item.name
        viewholder.priceText.text = "₹${item.price}"
        viewholder.statusText.text = item.status
        if (item.image.isNotEmpty()) {
            viewholder.image.load(item.image) {
                placeholder(R.drawable.cloth)
                error(R.drawable.baseline_error_24)
            }
        }
        viewholder.itemView.setOnClickListener {
            val intent =
                Intent(viewholder.itemView.context, OrderStatusViewActivity::class.java).apply {
                    putExtra("status", item)
                }
            viewholder.itemView.context.startActivity(intent)
        }
    }


    override fun getItemCount() = items.size
}