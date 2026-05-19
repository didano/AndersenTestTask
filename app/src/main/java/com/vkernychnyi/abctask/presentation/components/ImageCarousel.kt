package com.vkernychnyi.abctask.presentation.components

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.vkernychnyi.abctask.core.theme.Sizes
import com.vkernychnyi.abctask.core.theme.Spaces

private val IMAGE_PAGER_HEIGHT = 200.dp

@OptIn(ExperimentalFoundationApi::class)
@Composable
internal fun ImagesCarousel(
    imageCount: Int,
    onPageChanged: (Int) -> Unit
) {
    val pagerState = rememberPagerState(pageCount = { imageCount })

    LaunchedEffect(pagerState) {
        snapshotFlow { pagerState.settledPage }.collect { page ->
            onPageChanged(page)
        }
    }

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .fillMaxWidth()
                .height(IMAGE_PAGER_HEIGHT),
            pageSpacing = Spaces.m
        ) { page ->
            AsyncNetworkImage(
                url = "https://picsum.photos/seed/category_$page/600/300",
                modifier = Modifier
                    .fillMaxSize()
                    .clip(RoundedCornerShape(size = Sizes.m))
            )
        }
        Spacer(
            modifier = Modifier.height(
                height = Spaces.xs
            )
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(space = Spaces.xs),
            verticalAlignment = Alignment.CenterVertically
        ) {
            repeat(imageCount) { iteration ->
                val color =
                    if (pagerState.currentPage == iteration) Color(0xFF2196F3) else Color.LightGray
                Box(
                    modifier = Modifier
                        .size(size = Sizes.xs)
                        .clip(CircleShape)
                        .background(color)
                )
            }
        }
    }
}