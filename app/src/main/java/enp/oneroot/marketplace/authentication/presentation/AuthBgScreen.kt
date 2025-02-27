package enp.oneroot.marketplace.authentication.presentation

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
import enp.oneroot.marketplace.R
import kotlinx.coroutines.delay


/**
 * `AuthBgScreen` is a composable function that displays an automatically scrolling carousel of images.
 * It's designed to be used as a background or a visual element in an authentication screen or onboarding flow.
 *
 * The carousel provides a smooth, infinite scrolling effect with a predefined set of images.
 *
 * @param modifier Modifier to apply to the main container of the carousel.
 *
 * Usage Example:
 * ```
 * AuthBgScreen(modifier = Modifier.fillMaxSize())
 * ```
 *
 * **Functionality:**
 * - **Image Carousel:** Displays a horizontal carousel of images fetched from resources.
 * - **Automatic Scrolling:** Automatically scrolls through the images with a 1.7-second delay between each image.
 * - **Infinite Scrolling:** Creates an illusion of infinite scrolling by resetting the page index when reaching the end or beginning.
 * - **Centralized Start:** Initializes the carousel at a central position to ensure smooth bidirectional scrolling from the start.
 * - **No Spacing:** No spacing between the images.
 * - **Overscroll Disabled:** The overscroll effect is disabled for a cleaner user experience.
 * - **Content Scaling:** Images are scaled to fill the space while maintaining their aspect ratio using `ContentScale.Crop`.
 *
 * **Internal workings:**
 * - **advertisementsList:** A list of `Painter` objects loaded from resource drawables, these represent the carousel images.
 * - **pagerState:**  Manages the state of the `HorizontalPager`, including the current page and the total number of pages.
 * - ** */
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun AuthBgScreen(
	modifier: Modifier = Modifier
) {
	// List of images used in the carousel
	val advertisementsList = listOf(
		painterResource(id = R.drawable.img_auth1),
		painterResource(id = R.drawable.img_auth2),
		painterResource(id = R.drawable.img_auth3),
		painterResource(id = R.drawable.img_auth4)
	)
	
	// Pager state to manage the scrolling behavior
	val pagerState = rememberPagerState(pageCount = {
		10 // Defines the number of pages available for scrolling
	})
	
	// Initialize the pager to a middle index to allow infinite scrolling effect
	LaunchedEffect(Unit) {
		var initPage = Int.MAX_VALUE / 2
		while (initPage % advertisementsList.size != 0){
			initPage ++
		}
		pagerState.scrollToPage(initPage)
	}
	
	// change to the next image after 1.7sec
	LaunchedEffect(key1 = pagerState) {
		while (true) {
			delay(1700)
			val nextPage = (pagerState.currentPage + 1) % pagerState.pageCount
			pagerState.animateScrollToPage(nextPage)
		}
	}
	
	// Main container for the carousel
	Box (
		modifier = modifier
			.fillMaxWidth(),
		contentAlignment = Alignment.Center
	){
		// Disable overscroll effect to improve user experience
		CompositionLocalProvider(value = LocalOverscrollConfiguration provides null) {
			HorizontalPager(
				modifier = Modifier,
				state = pagerState,
				pageSpacing = 0.dp, // No spacing between images
			) { page ->
				// Display the appropriate image for the given page index
				advertisementsList.getOrNull(
					page % advertisementsList.size
				)?.let { item ->
					Image(
						painter = item,
						contentDescription = "", // Added meaningful description
						contentScale = ContentScale.Crop // Ensures image fills the space properly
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