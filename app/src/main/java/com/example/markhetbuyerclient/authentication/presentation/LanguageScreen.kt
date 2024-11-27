package com.example.markhetbuyerclient.authentication.presentation

import android.util.Log
import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Done
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.os.LocaleListCompat
import com.example.markhetbuyerclient.R
import com.example.markhetbuyerclient.core.presentation.components.CustomButton
import com.example.markhetbuyerclient.core.presentation.components.ScreenTitle
import com.example.markhetbuyerclient.ui.theme.colorSurface
import com.example.markhetbuyerclient.ui.theme.primaryColor

@Composable
fun LanguageScreen(
	onNextClick: (String) -> Unit,
) {
	val languageList = listOf(
		Language("English", "en"),
		Language("Hindi", "hi"),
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
		horizontalAlignment = Alignment.CenterHorizontally
	){
		ScreenTitle(text = stringResource(R.string.language))
		
		languageList.forEachIndexed { i, language ->
			Log.d(TAG, "Language: ${(AppCompatDelegate.getApplicationLocales())}")
			LanguageHolder(
				label = language.name,
				onClick = {
					selected = it
					AppCompatDelegate.setApplicationLocales(
						LocaleListCompat.forLanguageTags(language.code)
					)
					selectedLanguage = AppCompatDelegate.getApplicationLocales().toLanguageTags()
					Log.d(TAG, "Language: ${language.code} || $selectedLanguage")
				},
				index = i,
				selectedIndex = selected
			)
			Spacer(modifier = Modifier.size(20.dp))
			
		}
		
		CustomButton(
			text = stringResource(R.string.next),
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

@Composable
fun LanguageHolder(
	label: String,
	onClick: (Int) -> Unit,
	index: Int,
	selectedIndex: Int,
) {
	Row(
		modifier = Modifier
			.fillMaxWidth()
			.height(58.dp)
			.clip(RoundedCornerShape(65.dp))
			.background(
				if (index == selectedIndex) {
					primaryColor.copy(alpha = 0.04f)
				} else {
					Color.White
				},
				shape = RoundedCornerShape(65.dp)
			)
			.border(
				1.dp,
				if (index == selectedIndex) {
					primaryColor
				} else {
					Color.White
				},
				shape = RoundedCornerShape(65.dp)
			)
			.clickable { onClick(index) }
			.padding(horizontal = 10.dp),
		verticalAlignment = Alignment.CenterVertically
	) {
		Text(
			modifier = Modifier
				.padding(start = 16.dp)
				.weight(1f),
			text = label,
			fontSize = 18.sp,
			color = Color.Black,
		)
		
		Box(
			modifier = Modifier
				.size(42.dp)
				.background(Color.White, shape = CircleShape)
		) {
			if (index == selectedIndex) {
				Icon(
					modifier = Modifier
						.align(Alignment.Center),
					imageVector = Icons.Outlined.Done,
					contentDescription = "",
					tint = primaryColor
				)
			}
		}
	}
}


data class Language(
	val name: String,
	val code: String
)