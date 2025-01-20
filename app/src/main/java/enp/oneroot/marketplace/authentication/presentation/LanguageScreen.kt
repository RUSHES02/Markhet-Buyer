package enp.oneroot.marketplace.authentication.presentation

import android.util.DisplayMetrics
import android.util.Log
import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContent
import androidx.compose.foundation.layout.safeGestures
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.os.LocaleListCompat
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.authentication.presentation.components.LanguageHolder
import enp.oneroot.marketplace.authentication.presentation.modal.Language
import enp.oneroot.marketplace.core.presentation.components.CustomButton
import enp.oneroot.marketplace.core.presentation.components.LoadingOverlay
import enp.oneroot.marketplace.ui.theme.greyPrimary1
import enp.oneroot.marketplace.ui.theme.surfaceColor
import kotlin.code

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun LanguageScreen(
	onNextClick: (String) -> Unit,
) {
	val languageList = listOf(
		Language("English", "en"),
		Language("Hindi", "hi"),
		Language("Tamil", "ta"),
		Language("Kanada", "kn")
	)
	val TAG = "LanguageScreen"
	var selected by remember {
		mutableIntStateOf(0)
	}
	val loadingIndicator by remember {
		mutableStateOf(false)
	}
	var selectedLanguage by remember {
		mutableStateOf(
			AppCompatDelegate.getApplicationLocales()
				.toLanguageTags()
				.takeIf { it.isNotBlank() } ?: "en"
		)
	}
	val context = LocalContext.current
	val displayMetrics = context.resources.displayMetrics.widthPixels
	val resultingWidth = displayMetrics * 0.15f
	
	Box {
		Column(
			modifier = Modifier
				.fillMaxSize()
				.background(surfaceColor)
				.statusBarsPadding()
				.padding(horizontal = 16.dp)
				.windowInsetsPadding(WindowInsets.safeGestures),
			horizontalAlignment = Alignment.CenterHorizontally,
			verticalArrangement = Arrangement.SpaceBetween
		) {
			Text(
				modifier = Modifier
					.fillMaxWidth(),
				text = stringResource(R.string.select_lang),
				style = MaterialTheme.typography.headlineLarge,
				color = greyPrimary1,
				textAlign = TextAlign.Left
			)
			
			FlowRow(
				modifier = Modifier
					.fillMaxWidth(),
				maxItemsInEachRow = 2,
				horizontalArrangement = Arrangement.SpaceAround,
				verticalArrangement = Arrangement.spacedBy(16.dp)
			) {
				languageList.forEachIndexed { i, language ->
					Log.d(TAG, "Language: ${(AppCompatDelegate.getApplicationLocales())}")
					LanguageHolder(
						onClick = {
							selected = i
							AppCompatDelegate.setApplicationLocales(
								LocaleListCompat.forLanguageTags(language.code)
							)
							selectedLanguage =
								AppCompatDelegate.getApplicationLocales().toLanguageTags()
							Log.d(TAG, "Language: ${language.code} || $selectedLanguage")
						},
						isSelected = selectedLanguage == language.code,
						language = language,
						width = resultingWidth
					)
				}
			}
			
			CustomButton(
				modifier = Modifier
					.fillMaxWidth(),
				text = stringResource(R.string.submit),
				onClick = {
					AppCompatDelegate.setApplicationLocales(
						LocaleListCompat.forLanguageTags(selectedLanguage)
					)
					onNextClick(languageList[selected].code)
				}
			)
		}
		LoadingOverlay(isLoading = loadingIndicator)
	}
}

@Preview
@Composable
private fun LanguageScreenPreview(){
	LanguageScreen(
		onNextClick = {}
	)
}