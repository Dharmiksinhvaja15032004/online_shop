package com.example.onlineshop.activity.featucher.order

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.onlineshop.activity.featucher.order.adapter.OrderAdapter
import com.example.onlineshop.activity.featucher.order.model.OrdersModel
import com.example.onlineshop.activity.supabase.order.OrderData
import com.example.onlineshop.activity.supabase.order.OrderDataModel
import com.example.onlineshop.databinding.FragmentCompleteBinding
import kotlinx.coroutines.launch

private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

private var _binding : FragmentCompleteBinding? = null
private val binding get() = _binding!!

class CompleteFragment : Fragment() {
    private var param1: String? = null
    private var param2: String? = null
    lateinit var rec2List : List<OrderDataModel>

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
        _binding = FragmentCompleteBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        viewLifecycleOwner.lifecycleScope.launch {
            binding.progressBar.visibility = View.VISIBLE
            rec2List = OrderData().fatchData()
            binding.progressBar.visibility = View.GONE
            val completedOrders = rec2List.filter { it.status == "Complete" }
            binding.txtNoProduct2.visibility =
                if (completedOrders.isEmpty()) View.VISIBLE else View.GONE

            binding.rec1.visibility =
                if (completedOrders.isEmpty()) View.GONE else View.VISIBLE
            binding.rec1.adapter = OrderAdapter(completedOrders,)
        }
        binding.rec1.layoutManager = LinearLayoutManager(requireActivity())
    }

    companion object {
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            CompleteFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}