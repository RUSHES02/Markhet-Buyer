package com.example.markhetbuyerclient.profile.presentation.components

import android.util.Log
import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.core.os.LocaleListCompat
import com.example.markhetbuyerclient.authentication.presentation.components.LanguageHolder
import com.example.markhetbuyerclient.authentication.presentation.modal.Language
import com.example.markhetbuyerclient.core.presentation.components.CustomButton
import com.example.markhetbuyerclient.profile.presentation.state.UpdateDetailState
import com.example.markhetbuyerclient.ui.theme.greyPrimary1
import com.example.markhetbuyerclient.ui.theme.surfaceColor
import com.example.markhetbuyerclient.R
import com.mixpanel.android.mpmetrics.MixpanelAPI
import org.json.JSONObject
import org.koin.compose.koinInject

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun LanguageChangeDialog(
	onDismiss: () -> Unit,
	updateLanguage: (String) -> Unit,
	languageState: UpdateDetailState
) {
	val languageList = listOf(
		Language("English", "en"),
		Language("Hindi", "hi"),
		Language("Tamil", "ta"),
		Language("Kanada", "kn")
	)
	val mixPanel: MixpanelAPI = koinInject()
	
	val TAG = "LanguageDialog"
	var selectedLanguage by remember { mutableStateOf(AppCompatDelegate.getApplicationLocales().toLanguageTags()) }
	var selected by remember {
		mutableIntStateOf(0)
	}
	
	LaunchedEffect(languageState) {
		if (languageState.success) {
			Log.d(TAG, "dismiss on success")
			onDismiss()
		}
	}
	
	Dialog(
		onDismissRequest = {
			onDismiss()
		},
	){
		Column(
			modifier = Modifier
				.fillMaxWidth()
				.clip(RoundedCornerShape(40f))
				.background(surfaceColor)
				.padding(
					horizontal = 16.dp,
					vertical = 8.dp
				),
			horizontalAlignment = Alignment.CenterHorizontally,
			verticalArrangement = Arrangement.spacedBy(8.dp)
		){
			Row {
				Spacer(modifier = Modifier.weight(1f))
				
				Icon(
					modifier = Modifier
						.clickable{
							onDismiss()
						},
					imageVector = Icons.Default.Close,
					contentDescription = "Close"
				)
			}
			
			Text(
				modifier = Modifier
					.fillMaxWidth(),
				text = stringResource(R.string.select_lang),
				style = MaterialTheme.typography.headlineMedium,
				color = greyPrimary1,
				textAlign = TextAlign.Left
			)
			
			FlowRow (
				modifier = Modifier
					.fillMaxWidth(),
				maxItemsInEachRow = 2,
				horizontalArrangement = Arrangement.SpaceAround,
				verticalArrangement = Arrangement.spacedBy(8.dp)
			){
				languageList.forEachIndexed { i, language ->
					Log.d(TAG, "Language: ${(AppCompatDelegate.getApplicationLocales())}")
					LanguageHolder(
						onClick = {
							selected = i
							AppCompatDelegate.setApplicationLocales(
								LocaleListCompat.forLanguageTags(language.code)
							)
							selectedLanguage = AppCompatDelegate.getApplicationLocales().toLanguageTags()
							Log.d(TAG, "Language: ${language.code} || $selectedLanguage")
						},
						width = 100,
						isSelected = selectedLanguage == language.code,
						language = language
					)
				}
			}
			
			Row(
				horizontalArrangement = Arrangement.spacedBy(16.dp)
			) {
				
				CustomButton(
					text = stringResource(R.string.confirm),
					onClick = {
						updateLanguage(selectedLanguage)
						mixPanel.people.set("language", selectedLanguage)
					},
					modifier = Modifier
						.weight(1f)
				)
			}
		}
	}
}

@Preview
@Composable
private fun LanguageChangeDialogPreview(){
	LanguageChangeDialog(
		onDismiss = { },
		updateLanguage = { },
		languageState = UpdateDetailState()
	)
}