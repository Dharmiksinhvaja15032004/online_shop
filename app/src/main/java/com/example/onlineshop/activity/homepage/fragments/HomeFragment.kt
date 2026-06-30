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
import androidx.core.os.postDelayed
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.onlineshop.activity.featucher.order.CardActivity
import com.example.onlineshop.activity.featucher.NotificationActivity
import com.example.onlineshop.activity.homepage.adapter.rec1Adapter
import com.example.onlineshop.activity.homepage.adapter.rec2Adapter
import com.example.onlineshop.activity.homepage.model.homepageRec1
import com.example.onlineshop.activity.homepage.model.homepageRec2
import com.example.onlineshop.activity.product.ProductActivity
import com.example.onlineshop.activity.product.ProductViewActivity
import com.example.onlineshop.activity.profile.ProfileActivity
import com.example.onlineshop.databinding.FragmentHomeBinding

private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"
private var _binding : FragmentHomeBinding? = null
private val binding get() = _binding!!
class HomeFragment : Fragment() {
    private var param1: String? = null
    private var param2: String? = null
    lateinit var rec1List : List<homepageRec1>
    lateinit var rec2List : List<homepageRec2>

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
        binding.include.notificationImage.setOnClickListener { notificationOnClick()  }
        binding.seeAllText.setOnClickListener { allProductPage() }
        binding.rec2.setLayoutManager(LinearLayoutManager(requireActivity(), LinearLayoutManager.HORIZONTAL,false));
        binding.rec1.setLayoutManager(LinearLayoutManager(requireActivity(), LinearLayoutManager.HORIZONTAL,false));
        binding.rec3.setLayoutManager(LinearLayoutManager(requireActivity(), LinearLayoutManager.HORIZONTAL,false));

        rec1List = listOf(
            homepageRec1("Get Winter Discount","20% off","For Childern"),
            homepageRec1("Get Summer Discount","20% off","For Childern"),
            homepageRec1("Get Extra Discount","20% off","For Childern")
        )
        rec2List = listOf(
            homepageRec2("Cloth","$30"),
            homepageRec2("Cloth","$30"),
            homepageRec2("Cloth","$30"),
            homepageRec2("Cloth","$30"),
            homepageRec2("Cloth","$30"),
            homepageRec2("Cloth","$30"),
        )
        val handler = Handler(Looper.getMainLooper())
        val delay: Long = 5000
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
        binding.rec2.adapter = rec2Adapter(rec2List)
        binding.rec3.adapter = rec2Adapter(rec2List)
        binding.rec1.adapter = rec1Adapter(rec1List)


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
}