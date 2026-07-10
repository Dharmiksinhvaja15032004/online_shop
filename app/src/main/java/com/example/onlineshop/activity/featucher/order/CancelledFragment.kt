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
import com.example.onlineshop.databinding.FragmentCancelledBinding
import kotlinx.coroutines.launch

private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

private var _binding : FragmentCancelledBinding? = null
private val binding get() = _binding!!
class CancelledFragment : Fragment() {
    private var param1: String? = null
    private var param2: String? = null
    lateinit var rec1List : List<OrderDataModel>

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
        _binding = FragmentCancelledBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        viewLifecycleOwner.lifecycleScope.launch {
            binding.progressBar.visibility = View.VISIBLE
            rec1List = OrderData().fatchData()
            binding.progressBar.visibility = View.GONE
            val cancelledOrders = rec1List.filter { it.status == "Cancelled" }
            binding.txtNoProduct2.visibility =
                if (cancelledOrders.isEmpty()) View.VISIBLE else View.GONE

            binding.rec1.visibility =
                if (cancelledOrders.isEmpty()) View.GONE else View.VISIBLE
            binding.rec1.adapter = OrderAdapter(cancelledOrders)
        }
        binding.rec1.layoutManager = LinearLayoutManager(requireActivity())
    }

    companion object {
        fun newInstance(param1: String, param2: String) =
            CancelledFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}