package com.vkernychnyi.abctask.presentation.adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.graphics.drawable.toDrawable
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.vkernychnyi.abctask.core.util.loadBitmapFromNetwork
import com.vkernychnyi.abctask.databinding.ItemProductBinding
import com.vkernychnyi.abctask.domain.model.Product
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

class ProductAdapter :
    ListAdapter<Product, ProductAdapter.ProductViewHolder>(ProductDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val binding = ItemProductBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ProductViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    override fun onViewRecycled(holder: ProductViewHolder) {
        super.onViewRecycled(holder)
        holder.recycle()
    }

    class ProductViewHolder(
        private val binding: ItemProductBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        private val viewHolderScope = CoroutineScope(
            SupervisorJob() + Dispatchers.Main.immediate
        )
        private var imageJob: Job? = null

        private val placeholder = Color.LTGRAY.toDrawable()
        private val errorDrawable = Color.RED.toDrawable()

        fun bind(product: Product) {
            binding.productTitle.text = product.title
            binding.productSubtitle.text = product.subtitle

            binding.productImage.setImageDrawable(placeholder)

            imageJob?.cancel()

            imageJob = viewHolderScope.launch {
                val bitmap = loadBitmapFromNetwork(product.imageUrl)

                if (isActive) {
                    if (bitmap != null) {
                        binding.productImage.setImageBitmap(bitmap)
                    } else {
                        binding.productImage.setImageDrawable(errorDrawable)
                    }
                }
            }
        }

        fun recycle() {
            imageJob?.cancel()
            binding.productImage.setImageDrawable(null)
        }
    }
}

class ProductDiffCallback : DiffUtil.ItemCallback<Product>() {
    override fun areItemsTheSame(oldItem: Product, newItem: Product) = oldItem.id == newItem.id
    override fun areContentsTheSame(oldItem: Product, newItem: Product) = oldItem == newItem
}