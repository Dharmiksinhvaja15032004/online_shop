package com.example.onlineshop.activity.featucher.order.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.widget.AppCompatButton
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.onlineshop.R
import com.example.onlineshop.activity.featucher.order.model.CardModel
import com.example.onlineshop.activity.supabase.cardProduct.CardProduct
import com.example.onlineshop.activity.supabase.cardProduct.CardProductModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlin.collections.isNotEmpty

class recCardAdaptzer(private val items: MutableList<CardProductModel>,private val onDelete: () -> Unit,private val onQuantityChanged: () -> Unit) : RecyclerView.Adapter<recCardAdaptzer.myViewHolder>() {
    class myViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val nameText : TextView
        val priceText : TextView
        val countText : TextView
        val buttonSubtraction : Button
        val buttonAddition : Button
        val deletButton : AppCompatButton
        val image : ImageView
        init {
            nameText = view.findViewById(R.id.nameText)
            priceText = view.findViewById(R.id.pricesText)
            countText = view.findViewById(R.id.countText)
            buttonSubtraction = view.findViewById(R.id.subtraction)
            buttonAddition = view.findViewById(R.id.addition)
            deletButton = view.findViewById(R.id.delet)
            image = view.findViewById(R.id.image)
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
        viewholder.countText.text = item.quantity
        if (item.image.isNotEmpty()) {
            viewholder.image.load(item.image) {
                placeholder(R.drawable.cloth)
                error(R.drawable.baseline_error_24)
            }
        }
        viewholder.deletButton.setOnClickListener {
            CoroutineScope(Dispatchers.IO).launch {
                CardProduct().deletData(item.id.toString())
            }
            CoroutineScope(Dispatchers.Main).launch {
                onDelete()
            }
            CoroutineScope(Dispatchers.Main).launch {
                items.removeAt(position)
                notifyItemRemoved(position)
                notifyItemRangeChanged(position, items.size)
            }
        }
        viewholder.buttonAddition.setOnClickListener {
            val count = viewholder.countText.text.toString().toInt() + 1
            viewholder.countText.text = count.toString()
            item.quantity = count.toString()
            CoroutineScope(Dispatchers.IO).launch {
                CardProduct().updateData(item,item.id.toString())
            }
            onQuantityChanged()
        }
        viewholder.buttonSubtraction.setOnClickListener {
            val count = viewholder.countText.text.toString().toInt() - 1
            if (count >= 1) {
                viewholder.countText.text = count.toString()
                item.quantity = count.toString()
                CoroutineScope(Dispatchers.IO).launch {
                    CardProduct().updateData(item,item.id.toString())
                }
                onQuantityChanged()
            }
        }
    }
    override fun getItemCount() = items.size
}