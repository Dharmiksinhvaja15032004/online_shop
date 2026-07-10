package com.example.onlineshop.activity.homepage.fragments

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.text.SpannableString
import android.text.style.UnderlineSpan
import android.util.Log.v
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.SearchView
import androidx.core.os.postDelayed
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.onlineshop.activity.featucher.order.CardActivity
import com.example.onlineshop.activity.featucher.NotificationActivity
import com.example.onlineshop.activity.homepage.adapter.rec1Adapter
import com.example.onlineshop.activity.homepage.adapter.rec2Adapter
import com.example.onlineshop.activity.homepage.model.homepageRec1
import com.example.onlineshop.activity.homepage.model.homepageRec2
import com.example.onlineshop.activity.product.ProductActivity
import com.example.onlineshop.activity.product.ProductViewActivity
import com.example.onlineshop.activity.profile.ProfileActivity
import com.example.onlineshop.activity.supabase.data.SupabaseData
import com.example.onlineshop.activity.supabase.data.SupabaseDataModel
import com.example.onlineshop.databinding.FragmentHomeBinding
import kotlinx.coroutines.launch

private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"
private var _binding: FragmentHomeBinding? = null
private val binding get() = _binding!!

class HomeFragment : Fragment() {
    private var param1: String? = null
    private var param2: String? = null
    val productName: String? = null
    lateinit var rec1List: List<homepageRec1>
    private var rec2List = mutableListOf<SupabaseDataModel>()
    private var originalRec2List = mutableListOf<SupabaseDataModel>()
    private val pageSize = 20L
    private var currentOffset = 0L
    private var isLoading = false
    private var isLastPage = false

    private val productList = mutableListOf<SupabaseDataModel>()
    lateinit var adapter: rec2Adapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding.include.Profile.setOnClickListener { profileOnClick() }
        val content = SpannableString("See All")
        content.setSpan(UnderlineSpan(), 0, content.length, 0)
        binding.seeAllText.setText(content)
        if (isLoading == true){
            binding.progressBar.visibility = View.VISIBLE
        }else{
            binding.progressBar.visibility = View.GONE
        }
        binding.include.notificationImage.setOnClickListener { notificationOnClick() }
        binding.seeAllText.setOnClickListener { allProductPage() }
        binding.seeAllText2.setOnClickListener { allProductPage() }
        binding.rec2.setLayoutManager(
            LinearLayoutManager(
                requireActivity(),
                LinearLayoutManager.HORIZONTAL,
                false
            )
        );
        binding.rec1.setLayoutManager(
            LinearLayoutManager(
                requireActivity(),
                LinearLayoutManager.HORIZONTAL,
                false
            )
        );
        binding.rec3.setLayoutManager(
            LinearLayoutManager(
                requireActivity(),
                LinearLayoutManager.HORIZONTAL,
                false
            )
        );
        binding.include.searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                filterProducts(query)
                return false
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                filterProducts(newText)
                return false
            }
        })
        rec1List = listOf(
            homepageRec1("Get Winter Discount", "20% off", "For Children"),
            homepageRec1("Get Summer Discount", "20% off", "For Children"),
            homepageRec1("Get Extra Discount", "20% off", "For Children")
        )
        adapter = rec2Adapter(productList)
        binding.rec2.adapter = adapter
        binding.rec3.adapter = adapter
        viewLifecycleOwner.lifecycleScope.launch {
            binding.progressBar.visibility = View.VISIBLE
            fatchData()
            binding.progressBar.visibility = View.GONE
            if (productList.isEmpty()) {
                binding.txtNoProduct2.visibility = View.VISIBLE
                binding.rec2.visibility = View.GONE
            } else {
                binding.txtNoProduct2.visibility = View.GONE
                binding.rec2.visibility = View.VISIBLE
            }
        }
        val handler = Handler(Looper.getMainLooper())
        val delay: Long = 7000
        var currentPage = 0

        val runnable = object : Runnable {
            override fun run() {
                val adapter = binding.rec1.adapter
                if (adapter != null && adapter.itemCount > 0) {
                    currentPage = if (currentPage == adapter.itemCount - 1) {
                        0
                    } else {
                        currentPage + 1
                    }
                    binding.rec1.smoothScrollToPosition(currentPage)
                    handler.postDelayed(this, delay)
                }
            }
        }
        handler.postDelayed(runnable, delay)
        binding.rec1.adapter = rec1Adapter(rec1List)
        binding.rec2.addOnScrollListener(object : RecyclerView.OnScrollListener() {
            override fun onScrolled(
                recyclerView: RecyclerView,
                dx: Int,
                dy: Int
            ) {
                super.onScrolled(recyclerView, dx, dy)
                val layoutManager = recyclerView.layoutManager as LinearLayoutManager
                val lastVisibleItem = layoutManager.findLastVisibleItemPosition()
                if (!isLoading &&
                    !isLastPage &&
                    lastVisibleItem >= adapter.itemCount - 2
                ) {
                    viewLifecycleOwner.lifecycleScope.launch {
                        fatchData()
                    }
                }
            }
        })
        binding.rec3.addOnScrollListener(object : RecyclerView.OnScrollListener() {
            override fun onScrolled(
                recyclerView: RecyclerView,
                dx: Int,
                dy: Int
            ) {
                super.onScrolled(recyclerView, dx, dy)
                val layoutManager = recyclerView.layoutManager as LinearLayoutManager
                val lastVisibleItem = layoutManager.findLastVisibleItemPosition()
                if (!isLoading &&
                    !isLastPage &&
                    lastVisibleItem >= adapter.itemCount - 2
                ) {
                    viewLifecycleOwner.lifecycleScope.launch {
                        fatchData()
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

    fun allProductPage() {
        val intent = Intent(requireActivity(), ProductActivity::class.java)
        startActivity(intent)
    }

    companion object {
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            HomeFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }

    fun notificationOnClick() {
        val intent = Intent(requireActivity(), CardActivity::class.java)
        startActivity(intent)
    }

    fun profileOnClick() {
        val intent = Intent(requireActivity(), ProfileActivity::class.java)
        startActivity(intent)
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