package com.example.onlineshop.activity.homepage.adapter

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatImageButton
import androidx.core.net.toUri
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.onlineshop.R
import com.example.onlineshop.activity.homepage.AddToCartBottomSheet
import com.example.onlineshop.activity.homepage.model.homepageRec2
import com.example.onlineshop.activity.product.ProductViewActivity
import com.example.onlineshop.activity.supabase.cardProduct.CardProduct
import com.example.onlineshop.activity.supabase.cardProduct.CardProductModel
import com.example.onlineshop.activity.supabase.data.SupabaseDataModel
import com.example.onlineshop.activity.viewModel.ShardView
import com.google.android.material.bottomsheet.BottomSheetDialog
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class rec2Adapter(private val items: MutableList<SupabaseDataModel>): RecyclerView.Adapter<rec2Adapter.myViewHolder>() {

    fun updateData(newItems: List<SupabaseDataModel>) {
        items.clear()
        items.addAll(newItems)
        notifyDataSetChanged()
    }

    class myViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val name : TextView
        val price : TextView
        var  image : ImageView
        val btnView : Button
        val btnAddToCart : Button

        init {
            name = view.findViewById(R.id.name)
            price = view.findViewById(R.id.prices)
            image = view.findViewById(R.id.imageView)
            btnView = view.findViewById(R.id.btnView)
            btnAddToCart = view.findViewById(R.id.btnAddToCart)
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
        viewholder.name.text = item.name
        viewholder.price.text = "₹${item.price}"
        if (item.image.isNotEmpty()) {
            viewholder.image.load(item.image[0]) {
                placeholder(R.drawable.cloth)
                error(R.drawable.baseline_error_24)
            }
        }
        viewholder.btnView.setOnClickListener {
            val intent = Intent(viewholder.itemView.context, ProductViewActivity::class.java).apply {
                putExtra("name",item.name)
                putExtra("price",item.price)
                putExtra("description",item.description)
                putExtra("s",item.s)
                putExtra("m",item.m)
                putExtra("l",item.l)
                putExtra("xl",item.xl)
                putExtra("id",item.id.toString())
                putStringArrayListExtra("images", ArrayList(item.image))
            }
            viewholder.itemView.context.startActivity(intent)
        }
        viewholder.btnAddToCart.setOnClickListener {
                val activity = viewholder.itemView.context as? AppCompatActivity
                    ?: return@setOnClickListener

                AddToCartBottomSheet(item)
                    .show(activity.supportFragmentManager, "AddToCart")
        }

    }

    override fun getItemCount() = items.size

}