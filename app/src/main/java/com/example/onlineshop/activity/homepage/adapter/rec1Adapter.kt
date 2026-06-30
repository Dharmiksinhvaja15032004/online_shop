package com.example.onlineshop.activity.homepage.adapter

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.onlineshop.R
import com.example.onlineshop.activity.homepage.model.homepageRec1

class rec1Adapter(private val items: List<homepageRec1>): RecyclerView.Adapter<rec1Adapter.myViewHolder>(){
    class myViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val text1 : TextView
        val text2 : TextView
        val text3 : TextView
        init {
            text1 = view.findViewById<TextView>(R.id.text1)
            text2 = view.findViewById<TextView>(R.id.text2)
            text3 = view.findViewById<TextView>(R.id.text3)
        }
    }
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): myViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.card_view_home_page,parent,false)
        return myViewHolder(view)
    }

    override fun onBindViewHolder(viewholder: myViewHolder, position: Int) {
        val item = items[position]
        viewholder.text1.text = item.text1
        viewholder.text2.text = item.text2
        viewholder.text3.text = item.text3

    }


    override fun getItemCount() = items.size
}