package com.vkernychnyi.abctask.presentation.adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.core.graphics.drawable.toDrawable
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.vkernychnyi.abctask.R
import com.vkernychnyi.abctask.core.util.loadBitmapFromNetwork
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

class CategoryPagerAdapter :
    ListAdapter<Int, CategoryPagerAdapter.PageViewHolder>(CategoryDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PageViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(
            R.layout.item_page,
            parent,
            false
        )
        return PageViewHolder(view)
    }

    override fun onBindViewHolder(holder: PageViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    override fun onViewRecycled(holder: PageViewHolder) {
        super.onViewRecycled(holder)
        holder.recycle()
    }

    class PageViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val image: ImageView = view.findViewById(R.id.pageImage)

        private val viewHolderScope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)
        private var imageJob: Job? = null

        fun bind(categoryId: Int) {
            image.setImageDrawable(Color.LTGRAY.toDrawable())

            imageJob?.cancel()

            imageJob = viewHolderScope.launch {
                val bitmap = loadBitmapFromNetwork(
                    "https://picsum.photos/seed/category_$categoryId/600/300"
                )

                if (isActive) {
                    if (bitmap != null) {
                        image.setImageBitmap(bitmap)
                    } else {
                        image.setImageDrawable(Color.RED.toDrawable())
                    }
                }
            }
        }

        fun recycle() {
            imageJob?.cancel()
            image.setImageDrawable(null)
        }
    }
}

class CategoryDiffCallback : DiffUtil.ItemCallback<Int>() {
    override fun areItemsTheSame(oldItem: Int, newItem: Int) = oldItem == newItem
    override fun areContentsTheSame(oldItem: Int, newItem: Int) = oldItem == newItem
}