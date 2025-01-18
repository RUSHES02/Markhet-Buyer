package com.example.markhetbuyerclient.authentication.presentation

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.LocalOverscrollConfiguration
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.markhetbuyerclient.R
import kotlinx.coroutines.delay

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun AuthBgScreen(
	modifier: Modifier = Modifier
) {
	val advertisementsList = listOf(
		painterResource(id = R.drawable.img_auth1),
		painterResource(id = R.drawable.img_auth2),
		painterResource(id = R.drawable.img_auth3),
		painterResource(id = R.drawable.img_auth4)
	)
	
	val pagerState = rememberPagerState(pageCount = {
		10
	})
	
	LaunchedEffect(Unit) {
		var initPage = Int.MAX_VALUE / 2
		while (initPage % advertisementsList.size != 0){
			initPage ++
		}
		pagerState.scrollToPage(initPage)
	}
	
	LaunchedEffect(key1 = pagerState) {
		while (true) {
			delay(1700)
			val nextPage = (pagerState.currentPage + 1) % pagerState.pageCount
			pagerState.animateScrollToPage(nextPage)
		}
	}
	
	Box (
		modifier = modifier
			.fillMaxWidth(),
		contentAlignment = Alignment.Center
	){
		CompositionLocalProvider(value = LocalOverscrollConfiguration provides null) {
			HorizontalPager(
				modifier = Modifier,
				state = pagerState,
				pageSpacing = 0.dp,
			) { page ->
				advertisementsList.getOrNull(
					page % advertisementsList.size
				)?.let { item ->
					Image(
						painter = item,
						contentDescription = "",
						contentScale = ContentScale.Crop
					)
					
				}
			}
		}
	}
}

@Preview
@Composable
private fun AuthBgScreenPreview() {
	AuthBgScreen()
}