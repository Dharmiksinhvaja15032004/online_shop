package com.example.onlineshop.activity.homepage

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.widget.AppCompatButton
import coil.load
import com.example.onlineshop.R
import com.example.onlineshop.activity.supabase.cardProduct.CardProduct
import com.example.onlineshop.activity.supabase.cardProduct.CardProductModel
import com.example.onlineshop.activity.supabase.data.SupabaseDataModel
import com.example.onlineshop.activity.viewModel.ShardView
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.google.android.material.textfield.TextInputEditText
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class AddToCartBottomSheet(
    private val item: SupabaseDataModel
) : BottomSheetDialogFragment() {

    private var selectedSize = ""
    private var quantity = 1

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.add_to_card_size, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val name = view.findViewById<TextView>(R.id.nameCloth)
        val price = view.findViewById<TextView>(R.id.pricesCloth)
        val description = view.findViewById<TextView>(R.id.descriptiontext)
        val sizeS = view.findViewById<AppCompatButton>(R.id.sizeS)
        val sizeM = view.findViewById<AppCompatButton>(R.id.sizeM)
        val sizeL = view.findViewById<AppCompatButton>(R.id.sizeL)
        val sizeXL = view.findViewById<AppCompatButton>(R.id.sizeXL)
        val btnPlus = view.findViewById<AppCompatButton>(R.id.btnPlus)
        val btnMinus = view.findViewById<AppCompatButton>(R.id.btnMinus)
        val quantityEt = view.findViewById<TextInputEditText>(R.id.Quantity)
        val add = view.findViewById<AppCompatButton>(R.id.addToCard)
        val QuantityLayout = view.findViewById<View>(R.id.QuantityLayout)
        var quantityNumber = "0"

        name.text = item.name
        price.text = "₹${item.price}"
        quantityEt.setText(quantity.toString())
        description.text = item.description
        if (item.s == "0"){
            sizeS.visibility = View.GONE
        }
        if (item.m == "0"){
            sizeM.visibility = View.GONE
        }
        if (item.l == "0"){
            sizeL.visibility = View.GONE
        }
        if (item.xl == "0"){
            sizeXL.visibility = View.GONE
        }
        fun updateSizeUI(selected: AppCompatButton) {
            val selectedBg = R.drawable.main_background
            val normal = R.drawable.bottom_background
            sizeS.setBackgroundResource(normal)
            sizeM.setBackgroundResource(normal)
            sizeL.setBackgroundResource(normal)
            sizeXL.setBackgroundResource(normal)
            selected.setBackgroundResource(selectedBg)
        }
        sizeS.setOnClickListener {
            quantityNumber = item.s ?: "0"
            selectedSize = "S"
            QuantityLayout.visibility = View.VISIBLE
            updateSizeUI(sizeS)
        }
        sizeM.setOnClickListener {
            quantityNumber = item.m ?: "0"
            selectedSize = "M"
            QuantityLayout.visibility = View.VISIBLE
            updateSizeUI(sizeM)
        }
        sizeL.setOnClickListener {
            quantityNumber = item.l ?: "0"
            selectedSize = "L"
            QuantityLayout.visibility = View.VISIBLE
            updateSizeUI(sizeL)
        }
        sizeXL.setOnClickListener {
            quantityNumber = item.xl ?: "0"
            selectedSize = "XL"
            QuantityLayout.visibility = View.VISIBLE
            updateSizeUI(sizeXL)
        }
        btnPlus.setOnClickListener {
            if (quantity < quantityNumber.toInt()){
                quantity++
                quantityEt.setText(quantity.toString())
            }else{
                Toast.makeText(
                    requireContext(),
                    "Only $quantityNumber items available",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
        btnMinus.setOnClickListener {
            if (quantity > 1) {
                quantity--
                quantityEt.setText(quantity.toString())
            }
        }
        add.setOnClickListener {
            CoroutineScope(Dispatchers.IO).launch {
                CardProduct().addData(
                    CardProductModel(
                        id = item.id,
                        name = item.name,
                        price = item.price,
                        quantity = quantity.toString(),
                        emailid = ShardView.email,
                        size = selectedSize,
                        productid = item.id ?: 0,
                        image = item.image.firstOrNull() ?: ""
                    )
                )
            }
            Toast.makeText(
                requireContext(),
                "Added to Cart",
                Toast.LENGTH_SHORT
            ).show()

            dismiss()
        }
    }
}