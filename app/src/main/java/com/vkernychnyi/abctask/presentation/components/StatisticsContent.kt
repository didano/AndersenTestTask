package com.vkernychnyi.abctask.presentation.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.vkernychnyi.abctask.R
import com.vkernychnyi.abctask.core.theme.Spaces
import com.vkernychnyi.abctask.core.theme.Typography
import com.vkernychnyi.abctask.presentation.ProductUiState

@Composable
internal fun StatisticsContent(state: ProductUiState) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                start = Spaces.xl,
                end = Spaces.xl,
                bottom = Spaces.xl7
            )
    ) {
        Text(
            text = stringResource(R.string.statistics_title),
            style = Typography.titleLarge
        )

        Spacer(modifier = Modifier.height(height = Spaces.m))

        Text(
            text = stringResource(
                R.string.total_items_args,
                state.products.size
            ),
            style = Typography.bodyLarge,
        )

        Spacer(modifier = Modifier.height(height = Spaces.s))

        if (state.topCharactersFormatted.isEmpty()) {
            Text(
                text = stringResource(R.string.no_characters_found_label),
                style = Typography.bodyLarge
            )
        } else {
            Text(
                text = stringResource(R.string.top_characters_title),
                style = Typography.bodyLarge,
            )

            Spacer(modifier = Modifier.height(height = Spaces.s))

            Text(
                modifier = Modifier.padding(vertical = Spaces.xs2),
                text = state.topCharactersFormatted,
                style = Typography.bodyLarge,
            )
        }
    }
}