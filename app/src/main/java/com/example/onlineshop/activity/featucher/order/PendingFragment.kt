package com.example.onlineshop.activity.featucher.order

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.onlineshop.activity.featucher.order.adapter.OrderAdapter
import com.example.onlineshop.activity.featucher.order.model.OrdersModel
import com.example.onlineshop.databinding.FragmentPendingBinding

private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

private var _binding : FragmentPendingBinding? = null
private val binding get() = _binding!!


class PendingFragment : Fragment() {
    private var param1: String? = null
    private var param2: String? = null

    lateinit var rec1List : List<OrdersModel>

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
        _binding = FragmentPendingBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        rec1List = listOf(
            OrdersModel("Cloth","$30","Pending"),
            OrdersModel("Cloth","$30","Pending"),
            OrdersModel("Cloth","$30","Pending"),
            OrdersModel("Cloth", "$30", "Pending"),
        )
        binding.rec1.layoutManager = LinearLayoutManager(requireActivity())
        binding.rec1.adapter = OrderAdapter(rec1List)
    }

    companion object {
        fun newInstance(param1: String, param2: String) =
            PendingFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}