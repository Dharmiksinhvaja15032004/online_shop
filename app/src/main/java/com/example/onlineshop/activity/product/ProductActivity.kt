package com.example.onlineshop.activity.product

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import com.example.onlineshop.R
import com.example.onlineshop.activity.homepage.adapter.rec2Adapter
import com.example.onlineshop.activity.homepage.model.homepageRec2
import com.example.onlineshop.databinding.ActivityProductBinding

class ProductActivity : AppCompatActivity() {
    lateinit var rec2List : List<homepageRec2>
    lateinit var binding : ActivityProductBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityProductBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        rec2List = listOf(
            homepageRec2("Cloth","$30"),
            homepageRec2("Cloth","$30"),
            homepageRec2("Cloth","$30"),
            homepageRec2("Cloth","$30"),
            homepageRec2("Cloth","$30"),
            homepageRec2("Cloth","$30"),
            homepageRec2("Cloth","$30"),
            homepageRec2("Cloth","$30"),
            homepageRec2("Cloth","$30"),
            homepageRec2("Cloth","$30"),
            homepageRec2("Cloth","$30"),
            homepageRec2("Cloth","$30"),
            homepageRec2("Cloth","$30"),
            homepageRec2("Cloth","$30"),
            homepageRec2("Cloth","$30"),
            homepageRec2("Cloth","$30"),
            homepageRec2("Cloth","$30"),
            homepageRec2("Cloth","$30"),
            homepageRec2("Cloth","$30"),
            homepageRec2("Cloth","$30"),
            homepageRec2("Cloth","$30"),
            homepageRec2("Cloth","$30"),
            homepageRec2("Cloth","$30"),
            homepageRec2("Cloth","$30"),
            homepageRec2("Cloth","$30"),
            homepageRec2("Cloth","$30"),
            homepageRec2("Cloth","$30"),
            homepageRec2("Cloth","$30"),
            homepageRec2("Cloth","$30"),
            homepageRec2("Cloth","$30"),
        )
        binding.include.appbarText.setText("Products")
        binding.include.backButtton.setOnClickListener { backOnClick() }
        binding.gridView.layoutManager = GridLayoutManager(this, 2)
        binding.gridView.adapter = rec2Adapter(rec2List)
    }

    fun backOnClick() {
        finish()
    }
}