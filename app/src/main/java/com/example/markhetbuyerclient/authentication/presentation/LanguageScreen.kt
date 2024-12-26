package com.example.markhetbuyerclient.authentication.presentation

import android.util.Log
import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.os.LocaleListCompat
import com.example.markhetbuyerclient.authentication.presentation.components.LanguageHolder
import com.example.markhetbuyerclient.authentication.presentation.modal.Language
import com.example.markhetbuyerclient.core.presentation.components.CustomButton
import com.example.markhetbuyerclient.ui.theme.colorSurface
import com.example.markhetbuyerclient.ui.theme.greyPrimary1

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun LanguageScreen(
	onNextClick: (String) -> Unit,
) {
	val languageList = listOf(
		Language("English", "en"),
		Language("Hindi", "hi"),
		Language("Tamil", "ta"),
		Language("Kanada", "ka")
	)
	val TAG = "LanguageScreen"
	var selected by remember {
		mutableIntStateOf(0)
	}
	var selectedLanguage by remember { mutableStateOf(AppCompatDelegate.getApplicationLocales().toLanguageTags()) }
	
	Column(
		modifier = Modifier
			.fillMaxSize()
			.background(colorSurface)
			.padding(16.dp),
		horizontalAlignment = Alignment.CenterHorizontally,
		verticalArrangement = Arrangement.SpaceBetween
	){
		Text(
			modifier = Modifier
				.fillMaxWidth(),
			text = "Please select your preferred language",
			style = MaterialTheme.typography.headlineLarge,
			color = greyPrimary1,
			textAlign = TextAlign.Left
		)
		
		FlowRow (
			modifier = Modifier
				.fillMaxWidth(),
			maxItemsInEachRow = 2,
			horizontalArrangement = Arrangement.SpaceAround,
			verticalArrangement = Arrangement.spacedBy(16.dp)
		){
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
					isSelected = i == selected,
					language = language
				)
			}
		}
		
		CustomButton(
			modifier = Modifier
				.fillMaxWidth(),
			text = "Submit",
			onClick = {
				onNextClick(languageList[selected].code)
			}
		)
	}
}

@Preview
@Composable
private fun LanguageScreenPreview(){
	LanguageScreen(
		onNextClick = {}
	)
}