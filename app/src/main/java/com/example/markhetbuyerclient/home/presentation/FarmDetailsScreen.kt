package com.example.markhetbuyerclient.home.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.markhetbuyerclient.R
import com.example.markhetbuyerclient.core.presentation.components.ButtonType
import com.example.markhetbuyerclient.core.presentation.components.CustomButton
import com.example.markhetbuyerclient.core.presentation.components.FarmDetailHolder
import com.example.markhetbuyerclient.home.presentation.components.Tag
import com.example.markhetbuyerclient.home.presentation.modals.FarmDetail
import com.example.markhetbuyerclient.ui.theme.greyDark
import com.example.markhetbuyerclient.ui.theme.neutral1
import com.example.markhetbuyerclient.ui.theme.neutral3
import com.example.markhetbuyerclient.ui.theme.neutral5

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun FarmDetailsScreen(

) {
	
	Scaffold(
		modifier = Modifier,
		topBar = {
			TopAppBar(
				modifier = Modifier
					.padding(16.dp),
				title = {
					Text(
						text = "Farm Details",
						fontSize = 18.sp
					)
				},
				navigationIcon = {
					Icon(
						imageVector = Icons.Default.ArrowBackIosNew,
						contentDescription = "Back"
					)
				}
			)
		}
	) { innerPadding ->
		FarmPage(
			modifier = Modifier
				.padding(innerPadding)
		)
	}
}

@Preview
@Composable
private fun FarmDetailsScreenPreview() {
	FarmDetailsScreen()
}