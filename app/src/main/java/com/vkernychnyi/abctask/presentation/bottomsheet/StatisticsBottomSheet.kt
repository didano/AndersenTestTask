package com.vkernychnyi.abctask.presentation.bottomsheet

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.vkernychnyi.abctask.R

class StatisticsBottomSheet : BottomSheetDialogFragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.layout_statistics, container, false)
    }

    override fun getTheme(): Int {
        return R.style.TransparentBottomSheetTheme
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tvItemCount = view.findViewById<TextView>(R.id.tvItemCount)
        val tvTopCharacters = view.findViewById<TextView>(R.id.tvTopCharacters)

        val itemCount = arguments?.getInt(ARG_ITEM_COUNT) ?: 0
        val topCharsText = arguments?.getString(ARG_TOP_CHARS) ?: ""

        tvItemCount.text = getString(R.string.total_items_args, itemCount)
        tvTopCharacters.text = topCharsText
    }

    companion object {
        private const val ARG_ITEM_COUNT = "arg_item_count"
        private const val ARG_TOP_CHARS = "arg_top_chars"
        const val TAG = "StatisticsBottomSheet"

        fun newInstance(itemCount: Int, topCharactersText: String): StatisticsBottomSheet {
            val fragment = StatisticsBottomSheet()
            val args = Bundle()
            args.putInt(ARG_ITEM_COUNT, itemCount)
            args.putString(ARG_TOP_CHARS, topCharactersText)
            fragment.arguments = args
            return fragment
        }
    }
}