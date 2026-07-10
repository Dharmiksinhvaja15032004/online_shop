package com.example.onlineshop.activity.featucher.order.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.onlineshop.R
import com.example.onlineshop.activity.supabase.order.OrderDataModel

class OrderViewAdapter(private val items: OrderDataModel) : RecyclerView.Adapter<OrderViewAdapter.myViewHolder>() {

    class myViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val nameText: TextView
        val priceText: TextView
        val image: ImageView

        init {
            nameText = view.findViewById(R.id.nameText)
            priceText = view.findViewById(R.id.pricesText)
            image = view.findViewById(R.id.image)
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): myViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.order_item, parent, false)
        return myViewHolder(view)
    }

    override fun onBindViewHolder(viewholder: myViewHolder, position: Int) {
        val item = items
        viewholder.nameText.text = item.name
        viewholder.priceText.text = item.price
        if (item.image.isNotEmpty()) {
            viewholder.image.load(item.image) {
                placeholder(R.drawable.cloth)
                error(R.drawable.baseline_error_24)
            }
        }
    }


    override fun getItemCount() = 1
}
