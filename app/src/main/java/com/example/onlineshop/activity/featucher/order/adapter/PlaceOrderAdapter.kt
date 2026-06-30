package com.example.onlineshop.activity.featucher.order.adapter
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.onlineshop.R
import com.example.onlineshop.activity.featucher.order.model.PlaceOrderModel

class PlaceOrderAdapter(private val items: List<PlaceOrderModel>): RecyclerView.Adapter<PlaceOrderAdapter.myViewHolder>(){
    class myViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val nameText : TextView
        val priceText : TextView
        init {
            nameText = view.findViewById(R.id.nameText)
            priceText = view.findViewById(R.id.pricesText)
        }
    }
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): myViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.order_item,parent,false)
        return myViewHolder(view)
    }

    override fun onBindViewHolder(viewholder: myViewHolder, position: Int) {
        val item = items[position]
        viewholder.nameText.text = item.name
        viewholder.priceText.text = item.price
    }


    override fun getItemCount() = items.size
}