package com.example.onlineshop.activity.product

import android.os.Bundle
import android.view.View
import android.widget.SearchView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.GridLayoutManager
import com.example.onlineshop.R
import com.example.onlineshop.activity.homepage.adapter.rec2Adapter
import com.example.onlineshop.activity.homepage.model.homepageRec2
import com.example.onlineshop.activity.supabase.data.SupabaseData
import com.example.onlineshop.activity.supabase.data.SupabaseDataModel
import com.example.onlineshop.databinding.ActivityProductBinding
import kotlinx.coroutines.launch
import kotlin.collections.mutableListOf

class ProductActivity : AppCompatActivity() {
    var rec2List = mutableListOf<SupabaseDataModel>()
    lateinit var binding: ActivityProductBinding
    var originalRec2List = mutableListOf<SupabaseDataModel>()
    private val pageSize = 20L
    private var currentOffset = 0L
    private var isLoading = false
    private var isLastPage = false
    private val productList = mutableListOf<SupabaseDataModel>()
    lateinit var adapter: rec2Adapter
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
        adapter = rec2Adapter(productList)
        binding.gridView.adapter = adapter
        lifecycleScope.launch {
            binding.progressBar.visibility = View.VISIBLE
            fatchData()
            binding.progressBar.visibility = View.GONE
            if (rec2List.isEmpty()) {
                binding.txtNoProduct2.visibility = View.VISIBLE
                binding.gridView.visibility = View.GONE
            } else {
                binding.gridView.visibility = View.VISIBLE
            }
        }
        binding.include.appbarText.setText("Products")
        binding.include.backButtton.setOnClickListener { backOnClick() }
        binding.gridView.layoutManager = GridLayoutManager(this, 2)
        binding.searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                filterProducts(query)
                return false
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                filterProducts(newText)
                return false
            }
        })
        binding.gridView.addOnScrollListener(object :
            androidx.recyclerview.widget.RecyclerView.OnScrollListener() {
            override fun onScrolled(
                recyclerView: androidx.recyclerview.widget.RecyclerView,
                dx: Int,
                dy: Int
            ) {
                super.onScrolled(recyclerView, dx, dy)
                val layoutManager =
                    recyclerView.layoutManager as GridLayoutManager
                val lastVisibleItem = layoutManager.findLastVisibleItemPosition()
                if (!isLoading &&
                    !isLastPage &&
                    lastVisibleItem >= adapter.itemCount - 2
                ) {
                    lifecycleScope.launch {
                        binding.progressBar.visibility = View.VISIBLE
                        fatchData()
                        binding.progressBar.visibility = View.GONE
                    }
                }
            }
        })
    }

    private suspend fun fatchData() {
        if (isLoading || isLastPage) return
        isLoading = true
        val newProducts = SupabaseData().fatchData(currentOffset, pageSize)
        if (newProducts.isEmpty()) {
            isLastPage = true
        } else {
            val oldSize = productList.size
            rec2List.addAll(newProducts)
            productList.addAll(newProducts)
            originalRec2List.clear()
            originalRec2List.addAll(productList)
            adapter.notifyItemRangeInserted(oldSize, newProducts.size)
            currentOffset += pageSize
        }
        isLoading = false
    }

    fun backOnClick() {
        finish()
    }

    private fun filterProducts(query: String?) {
        if (query.isNullOrBlank()) {
            adapter.updateData(originalRec2List)
            binding.txtNoProduct2.visibility = View.GONE
            return
        }else {
            val filteredList = originalRec2List.filter {
                it.name.contains(query, ignoreCase = true)
            }
            if (filteredList.isEmpty()) {
                binding.txtNoProduct2.visibility = View.VISIBLE
            } else {
                binding.txtNoProduct2.visibility = View.GONE
            }
            adapter.updateData(filteredList)
        }
    }
}