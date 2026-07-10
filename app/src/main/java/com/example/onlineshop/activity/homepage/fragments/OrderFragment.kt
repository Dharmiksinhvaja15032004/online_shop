package com.example.onlineshop.activity.homepage.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.onlineshop.R
import com.example.onlineshop.activity.featucher.order.CancelledFragment
import com.example.onlineshop.activity.featucher.order.CompleteFragment
import com.example.onlineshop.activity.featucher.order.PendingFragment
import com.example.onlineshop.databinding.FragmentOrderBinding
import com.google.android.material.tabs.TabLayout

private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"
private var _binding : FragmentOrderBinding? = null
private val binding get() = _binding!!
class OrderFragment : Fragment() {
    private var param1: String? = null
    private var param2: String? = null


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
        _binding = FragmentOrderBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding.include.tabLayout.selectTab(binding.include.tabLayout.getTabAt(0))
        binding.include.tabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab) {
                when (tab.position) {
                    0 -> {
                        fragmentOne()
                    }
                    1 -> {
                        fragmentTwo()
                    }
                    2 -> {
                        fragmentThree()
                    }
                }

            }

            override fun onTabUnselected(p0: TabLayout.Tab?) {}

            override fun onTabReselected(p0: TabLayout.Tab?) {}

        })
        binding.include.appbarText.setText("Orders")
        binding.include.backButtton.visibility = View.GONE
        fragmentOne()

    }

    fun fragmentThree(){
        val fragment = CancelledFragment()
        childFragmentManager.beginTransaction()
            .replace(R.id.framrLayout, fragment, "ChildFragmentA")
            .commit()
    }

    fun fragmentTwo() {
        val fragment = PendingFragment()
        childFragmentManager.beginTransaction()
            .replace(R.id.framrLayout, fragment, "ChildFragmentA")
            .commit()
    }

    fun fragmentOne(){
        val fragment = CompleteFragment()
        childFragmentManager.beginTransaction()
            .replace(R.id.framrLayout, fragment, "ChildFragmentA")
            .commit()
    }
    companion object {
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            OrderFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}