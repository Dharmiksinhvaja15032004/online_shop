package com.example.onlineshop.activity.featucher.order.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.onlineshop.R
import com.example.onlineshop.activity.featucher.order.model.CardModel

class recCardAdaptzer(private val items: List<CardModel>): RecyclerView.Adapter<recCardAdaptzer.myViewHolder>(){
    class myViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val nameText : TextView
        val priceText : TextView
        val countText : TextView
        val buttonSubtraction : Button
        val buttonAddition : Button
        init {
            nameText = view.findViewById<TextView>(R.id.nameText)
            priceText = view.findViewById<TextView>(R.id.pricesText)
            countText = view.findViewById<TextView>(R.id.countText)
            buttonSubtraction = view.findViewById<Button>(R.id.subtraction)
            buttonAddition = view.findViewById<Button>(R.id.addition)
        }
    }
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): myViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.order_item_view,parent,false)
        return myViewHolder(view)
    }

    override fun onBindViewHolder(viewholder: myViewHolder, position: Int) {
        val item = items[position]
        viewholder.nameText.text = item.name
        viewholder.priceText.text = item.price
        viewholder.countText.text = item.count

        viewholder.buttonAddition.setOnClickListener {
            val count = viewholder.countText.text.toString().toInt() + 1
            viewholder.countText.text = count.toString()
        }
        viewholder.buttonSubtraction.setOnClickListener {
            val count = viewholder.countText.text.toString().toInt() - 1
            if (count >= 1) {
                viewholder.countText.text = count.toString()
            }
        }

    }


    override fun getItemCount() = items.size
}