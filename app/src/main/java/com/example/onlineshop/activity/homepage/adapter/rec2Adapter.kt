package com.example.onlineshop.activity.homepage.adapter

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.onlineshop.R
import com.example.onlineshop.activity.homepage.model.homepageRec2
import com.example.onlineshop.activity.product.ProductViewActivity

class rec2Adapter(private val items: List<homepageRec2>): RecyclerView.Adapter<rec2Adapter.myViewHolder>() {
    class myViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val text2 : TextView
        val text3 : TextView
        init {
            text2 = view.findViewById<TextView>(R.id.name)
            text3 = view.findViewById<TextView>(R.id.prices)
        }
    }
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): myViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.card_view_products,parent,false)
        return myViewHolder(view)
    }

    override fun onBindViewHolder(viewholder: myViewHolder, position: Int) {
        val item = items[position]
        viewholder.text2.text = item.name
        viewholder.text3.text = item.price

        viewholder.itemView.setOnClickListener {
            val intent = Intent(viewholder.itemView.context, ProductViewActivity::class.java)
            viewholder.itemView.context.startActivity(intent)
        }
    }

    override fun getItemCount() = items.size
}