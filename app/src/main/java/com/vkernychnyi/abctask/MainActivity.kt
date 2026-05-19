package com.vkernychnyi.abctask

import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.addTextChangedListener
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.viewpager2.widget.ViewPager2
import com.vkernychnyi.abctask.databinding.ActivityMainBinding
import com.vkernychnyi.abctask.di.ProductViewModelFactory
import com.vkernychnyi.abctask.presentation.ProductUiState
import com.vkernychnyi.abctask.presentation.ProductsViewModel
import com.vkernychnyi.abctask.presentation.adapter.CategoryPagerAdapter
import com.vkernychnyi.abctask.presentation.adapter.ProductAdapter
import com.vkernychnyi.abctask.presentation.bottomsheet.StatisticsBottomSheet
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: ProductsViewModel by viewModels {
        ProductViewModelFactory((application as AbcApp).appModule)
    }
    private val pageChangeCallback = object : ViewPager2.OnPageChangeCallback() {
        override fun onPageSelected(position: Int) {
            super.onPageSelected(position)
            viewModel.onCategorySelected(position)
        }
    }
    private val categoryAdapter = CategoryPagerAdapter()
    private val productsAdapter = ProductAdapter()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupViewPager()
        setupSearch()
        setupFab()

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
                    render(state)
                }
            }
        }
    }

    private fun render(state: ProductUiState) {
        productsAdapter.submitList(state.products)
        categoryAdapter.submitList(state.categories)

        if (binding.dotsIndicator.childCount != state.categories.size) {
            setupDots(state.categories.size)
        }

        if (binding.searchEditText.text.toString() != state.searchQuery) {
            binding.searchEditText.setText(state.searchQuery)
        }

        if (binding.viewPager.currentItem != state.selectedCategoryId) {
            binding.viewPager.setCurrentItem(state.selectedCategoryId, true)
        }

        updateDots(state.selectedCategoryId)
    }

    private fun setupSearch() {
        binding.searchEditText.addTextChangedListener { text ->
            viewModel.onSearchQueryChanged(text?.toString() ?: "")
        }
    }

    private fun setupDots(count: Int) {
        binding.dotsIndicator.removeAllViews()

        val dotSize = resources.getDimensionPixelSize(R.dimen.spacing_8)
        val margin = resources.getDimensionPixelSize(R.dimen.spacing_4)

        (0 until count).forEach { _ ->
            val imageDot = ImageView(this).apply {
                layoutParams = LinearLayout.LayoutParams(dotSize, dotSize).apply {
                    setMargins(margin, 0, margin, 0)
                }
                scaleType = ImageView.ScaleType.FIT_XY
                setImageResource(R.drawable.dot_selector)
            }
            binding.dotsIndicator.addView(imageDot)
        }
    }

    private fun updateDots(position: Int) {
        val childCount = binding.dotsIndicator.childCount
        for (i in 0 until childCount) {
            val dot = binding.dotsIndicator.getChildAt(i) as ImageView
            dot.isSelected = (i == position)
        }
    }

    private fun setupViewPager() {
        binding.viewPager.adapter = categoryAdapter
        binding.viewPager.registerOnPageChangeCallback(pageChangeCallback)
    }

    private fun setupFab() {
        binding.fabStatistics.setOnClickListener {
            val currentState = viewModel.uiState.value
            val statsText = if (currentState.topCharactersFormatted.isEmpty()) {
                getString(R.string.no_data)
            } else {
                getString(
                    R.string.top_characters_args
                ) + "\n" + currentState.topCharactersFormatted
            }
            val bottomSheet = StatisticsBottomSheet.newInstance(
                itemCount = currentState.products.size,
                topCharactersText = statsText
            )

            bottomSheet.show(supportFragmentManager, StatisticsBottomSheet.TAG)
        }
    }

    private fun setupRecyclerView() {
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = productsAdapter
    }

    override fun onDestroy() {
        super.onDestroy()
        binding.viewPager.unregisterOnPageChangeCallback(pageChangeCallback)
    }
}