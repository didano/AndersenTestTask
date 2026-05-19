package com.vkernychnyi.abctask.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import com.vkernychnyi.abctask.core.theme.FocusedContainer
import com.vkernychnyi.abctask.core.theme.Sizes
import com.vkernychnyi.abctask.core.theme.Spaces
import com.vkernychnyi.abctask.core.theme.Typography
import com.vkernychnyi.abctask.domain.model.Product

@Composable
internal fun ListItemCard(item: Product) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(size = Sizes.m))
            .background(color = FocusedContainer)
            .padding(all = Spaces.s),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AsyncNetworkImage(
            url = item.imageUrl,
            modifier = Modifier
                .size(size = Sizes.xl9)
                .clip(RoundedCornerShape(size = Sizes.xs))
        )

        Spacer(modifier = Modifier.width(width = Spaces.m))

        Column {
            Text(
                text = item.title,
                style = Typography.titleMedium,
                color = Color.Black
            )
            Spacer(modifier = Modifier.height(height = Sizes.xs2))
            Text(
                text = item.subtitle,
                style = Typography.labelMedium,
                color = Color.DarkGray
            )
        }
    }
}