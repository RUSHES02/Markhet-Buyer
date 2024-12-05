package com.example.markhetbuyerclient.core.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.markhetbuyerclient.home.presentation.modals.FarmDetail
import com.example.markhetbuyerclient.R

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
		Icon(
			modifier = Modifier
				.size(30.dp),
			imageVector = ImageVector.vectorResource(R.drawable.ic_scale),
			contentDescription = ""
		)
		
		Column {
			Text(
				text = farmDetail.label,
				fontSize = 16.sp,
				lineHeight = 24.sp,
				fontWeight = FontWeight.Bold
			)
			
			Text(
				text = farmDetail.subHeading,
				fontSize = 14.sp,
				lineHeight = 24.sp,
				fontWeight = FontWeight.Bold
			)
		}
	}
}

@Preview
@Composable
private fun FarmDetailHolderPreview(){
	FarmDetailHolder(
		farmDetail = FarmDetail(
			icon = R.drawable.ic_scale,
			label = "label",
			subHeading = "subHeading"
		)
	)
}