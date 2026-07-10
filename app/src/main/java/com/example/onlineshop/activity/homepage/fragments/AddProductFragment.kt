package com.example.onlineshop.activity.homepage.fragments

import android.net.Uri
import android.widget.FrameLayout
import android.widget.ImageView
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.text.SpannableString
import android.text.style.UnderlineSpan
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.view.isEmpty
import androidx.lifecycle.lifecycleScope
import com.example.onlineshop.activity.supabase.SupabaseClient.Client
import com.example.onlineshop.activity.supabase.data.SupabaseData
import com.example.onlineshop.activity.supabase.data.SupabaseDataModel
import com.example.onlineshop.databinding.FragmentAddProductBinding
import com.example.onlineshop.databinding.FragmentHomeBinding
import io.github.jan.supabase.storage.storage
import kotlinx.coroutines.launch

private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

private var _binding: FragmentAddProductBinding? = null
private val binding get() = _binding!!
private val imageUris = mutableListOf<Uri>()
private var currentIndex = 0
val imageUrls = mutableListOf<String>()
var s = "0"
var l = "0"
var m = "0"
var xl = "0"
class AddProductFragment : Fragment() {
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
        _binding = FragmentAddProductBinding.inflate(inflater, container, false)
        return binding.root
    }

    companion object {
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            AddProductFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding.include.appbarText.setText("Add Product")
        binding.include.backButtton.visibility = View.GONE
        binding.addImageButton.setOnClickListener {
            pickMultipleMedia.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageAndVideo))
        }
        binding.imageView.setFactory {
            ImageView(requireContext()).apply {
                layoutParams = FrameLayout.LayoutParams(
                    FrameLayout.LayoutParams.MATCH_PARENT,
                    FrameLayout.LayoutParams.MATCH_PARENT
                )
                scaleType = ImageView.ScaleType.CENTER_CROP
            }
        }
        binding.nextImageButton.setOnClickListener {

            if (imageUris.isNotEmpty()) {
                currentIndex++

                if (currentIndex >= imageUris.size)
                    currentIndex = 0

                binding.imageView.setImageURI(imageUris[currentIndex])
            }
        }
        binding.previousImageButton.setOnClickListener {

            if (imageUris.isNotEmpty()) {
                currentIndex--

                if (currentIndex < 0)
                    currentIndex = imageUris.size - 1

                binding.imageView.setImageURI(imageUris[currentIndex])
            }
        }
        binding.submit.setOnClickListener {
            viewLifecycleOwner.lifecycleScope.launch {
                binding.progressBar.visibility = View.VISIBLE
                submitOnClick()
                binding.progressBar.visibility = View.GONE
            }
        }
        binding.checkbox1.setOnCheckedChangeListener { _, isChecked ->
            binding.sQuantityLayout.visibility =
                if (isChecked) View.VISIBLE else View.GONE
        }

        binding.checkbox2.setOnCheckedChangeListener { _, isChecked ->
            binding.mQuantityLayout.visibility =
                if (isChecked) View.VISIBLE else View.GONE
        }

        binding.checkbox3.setOnCheckedChangeListener { _, isChecked ->
            binding.lQuantityLayout.visibility =
                if (isChecked) View.VISIBLE else View.GONE
        }

        binding.checkbox4.setOnCheckedChangeListener { _, isChecked ->
            binding.xlQuantityLayout.visibility =
                if (isChecked) View.VISIBLE else View.GONE
        }
    }

    suspend fun submitOnClick() {
        if (binding.nameText.text.toString().isEmpty() || binding.descriptionText.text.toString()
                .isEmpty() || binding.priceText.text.toString()
                .isEmpty() || !binding.checkbox1.isChecked() && !binding.checkbox2.isChecked() && !binding.checkbox3.isChecked() && !binding.checkbox4.isChecked()
        ) {
            if (binding.nameText.text.toString().isEmpty()) {
                binding.name.error = "Required"
                Toast.makeText(requireContext(), "Name is required", Toast.LENGTH_SHORT).show()
            } else if (binding.descriptionText.text.toString().isEmpty()) {
                binding.description.error = "Required"
                Toast.makeText(requireContext(), "Description is required", Toast.LENGTH_SHORT)
                    .show()
            } else if (binding.priceText.text.toString().isEmpty()) {
                binding.price.error = "Required"
                Toast.makeText(requireContext(), "Price is required", Toast.LENGTH_SHORT).show()
            } else if (!binding.checkbox1.isChecked() && !binding.checkbox2.isChecked() && !binding.checkbox3.isChecked() && !binding.checkbox4.isChecked()) {
                binding.checkbox1.error = "Required"
                Toast.makeText(requireContext(), "Size is required", Toast.LENGTH_SHORT).show()
            }
        } else {
            addImageSupabase()
            if (!binding.nameText.text.toString().isEmpty()) {
                binding.name.error = null
            } else if (!binding.descriptionText.text.toString().isEmpty()) {
                binding.description.error = null
            } else if (!binding.priceText.text.toString().isEmpty()) {
                binding.price.error = null
            }
            if (binding.checkbox1.isChecked()) {
                s = binding.sQuantity.text.toString()
            }
            if (binding.checkbox2.isChecked()) {
                m = binding.mQuantity.text.toString()
            }
            if (binding.checkbox3.isChecked()) {
                l = binding.lQuantity.text.toString()
            }
            if (binding.checkbox4.isChecked()) {
                xl = binding.xlQuantity.text.toString()
            }
            val data = SupabaseDataModel(
                name = binding.nameText.text.toString(),
                description = binding.descriptionText.text.toString(),
                price = binding.priceText.text.toString(),
                image = imageUrls.toList(),
                s = s,
                m = m,
                l = l,
                xl = xl
            )
            val result = SupabaseData().addData(data)

            if (result == true) {
                Toast.makeText(requireContext(), "Product Added", Toast.LENGTH_SHORT).show()
                binding.nameText.setText("")
                binding.descriptionText.setText("")
                binding.priceText.setText("")
                binding.checkbox1.setChecked(false)
                binding.checkbox2.setChecked(false)
                binding.checkbox3.setChecked(false)
                binding.checkbox4.setChecked(false)
                imageUrls.clear()
                binding.imageView.setImageURI(null)
            }
        }
    }

    private fun uriToByteArray(uri: Uri): ByteArray? {
        return requireContext().contentResolver.openInputStream(uri)?.use {
            it.readBytes()
        }
    }

    private suspend fun addImageSupabase() {
        val bucket = Client.storage.from("store")
        imageUris.forEachIndexed { index, uri ->
            val bytes = uriToByteArray(uri)
            if (bytes != null) {
                val path = "products/${System.currentTimeMillis()}_$index.png"
                try {
                    try {
                        bucket.upload(path, bytes) {
                            upsert = true
                        }
                        Log.d("UPLOAD", "Uploaded: $path")
                        imageUrls.add(bucket.publicUrl(path))
                    } catch (e: Exception) {
                        Log.e("UPLOAD", "Upload failed", e)
                    }

                } catch (e: Exception) {
                    Log.e("UPLOAD", e.message.toString())
                }
            }
        }
    }

    private val pickMultipleMedia =
        registerForActivityResult(ActivityResultContracts.PickMultipleVisualMedia(5)) { uris ->

            if (uris.isNotEmpty()) {
                imageUris.clear()
                imageUris.addAll(uris)

                currentIndex = 0
                binding.imageView.setImageURI(imageUris[currentIndex])

                Log.d("PhotoPicker", "Selected ${uris.size} images")
            }
        }

}