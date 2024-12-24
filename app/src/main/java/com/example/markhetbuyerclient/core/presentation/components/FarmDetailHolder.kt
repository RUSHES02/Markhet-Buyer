package com.example.markhetbuyerclient.core.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.markhetbuyerclient.home.presentation.modals.FarmDetail
import com.example.markhetbuyerclient.ui.theme.greyPrimary2
import com.example.markhetbuyerclient.ui.theme.greyPrimary3

@Composable
fun FarmDetailHolder(
	farmDetail: FarmDetail
){
	Row(
		modifier = Modifier
			.fillMaxWidth()
			.padding(
				horizontal = 20.dp,
				vertical = 8.dp
			),
		verticalAlignment = Alignment.CenterVertically,
		horizontalArrangement = Arrangement.spacedBy(2.dp)
	) {
		
		Column {
			Text(
				text = farmDetail.label,
				style = MaterialTheme.typography.labelMedium,
				color = greyPrimary2
			)
			
			Text(
				text = farmDetail.subHeading,
				style = MaterialTheme.typography.titleSmall,
				color = greyPrimary3
			)
		}
	}
}

@Preview
@Composable
private fun FarmDetailHolderPreview(){
	FarmDetailHolder(
		farmDetail = FarmDetail(
			label = "label",
			subHeading = "subHeading"
		)
	)
}