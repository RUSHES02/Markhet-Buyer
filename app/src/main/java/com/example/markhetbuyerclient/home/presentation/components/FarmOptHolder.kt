package com.example.markhetbuyerclient.home.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.markhetbuyerclient.ui.theme.greyDark
import com.example.markhetbuyerclient.ui.theme.neutral1
import com.example.markhetbuyerclient.ui.theme.neutral3
import com.example.markhetbuyerclient.ui.theme.neutral5
import com.example.markhetbuyerclient.R
import com.example.markhetbuyerclient.ui.theme.backgroundDefault

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun FarmOptHolder(
	modifier: Modifier = Modifier
) {
	Column (
		modifier = modifier
			.clip(RoundedCornerShape(20f))
			.border(1.dp, neutral3, RoundedCornerShape(20f))
			.padding(
				horizontal = 16.dp,
				vertical = 8.dp
			),
		verticalArrangement = Arrangement.spacedBy(8.dp)
	){
		FlowRow (
			modifier = Modifier
				.fillMaxWidth(),
			verticalArrangement = Arrangement.spacedBy(4.dp),
			horizontalArrangement = Arrangement.spacedBy(4.dp)
		) {
			Text(
				text = "Ready to Harvest on",
				lineHeight = 20.sp,
				fontSize = 12.sp,
				color = greyDark
			)
			
			Row (
				horizontalArrangement = Arrangement.spacedBy(8.dp)
			) {
				Tag(
					textSize = 16,
					text = "This Week"
				)
				
				Tag(
					bgColor = neutral1,
					textColor = neutral3,
					textSize = 12,
					text = "Ready Now"
				)
			}
		}
		
		Row(
			modifier = Modifier
				.fillMaxWidth()
				.height(IntrinsicSize.Min),
		) {
			Column {
				Row(
					modifier = Modifier
						.weight(1f)
						,
					horizontalArrangement = Arrangement.spacedBy(4.dp),
					verticalAlignment = Alignment.CenterVertically
				) {
					Text(
						text = "Manish",
						lineHeight = 24.sp,
						fontSize = 16.sp,
						color = neutral5
					)
					
					Icon(
						imageVector = ImageVector.vectorResource(id = R.drawable.ic_verify),
						contentDescription = "Verified Farmer"
					)
				}
				
				Row(
					modifier = Modifier
						.height(IntrinsicSize.Min),
					horizontalArrangement = Arrangement.spacedBy(4.dp),
					verticalAlignment = Alignment.CenterVertically
				) {
					Text(
						text = "50000 Trees",
						lineHeight = 24.sp,
						fontSize = 24.sp,
						color = neutral5
					)
					
					VerticalDivider(
						thickness = 2.dp,
						color = Color.Black,
					)
					
					Text(
						text = "Ht. 20 ft",
						lineHeight = 24.sp,
						fontSize = 16.sp,
						color = neutral5
					)
				}
				
				Row(
					modifier = Modifier
						.height(IntrinsicSize.Min),
					horizontalArrangement = Arrangement.spacedBy(4.dp),
					verticalAlignment = Alignment.CenterVertically
				) {
					Text(
						text = "Village",
						lineHeight = 24.sp,
						fontSize = 16.sp,
						color = greyDark
					)
					
					Box(
						modifier = Modifier
							.padding(horizontal = 2.dp)
							.size(3.dp)
							.background(color = greyDark, shape = CircleShape)
					)
					
					Text(
						text = "0.3 km Away",
						lineHeight = 24.sp,
						fontSize = 16.sp,
						color = greyDark
					)
				}
				
				FlowRow(
					modifier = Modifier
						.padding(vertical = 2.dp)
						.height(IntrinsicSize.Min),
					verticalArrangement = Arrangement.spacedBy(2.dp),
					horizontalArrangement = Arrangement.spacedBy(4.dp)
				) {
					Text(
						text = "Info1",
						lineHeight = 20 .sp,
						fontSize = 12.sp,
						color = neutral5
					)
					
					VerticalDivider(color = neutral5)
				}
			}
			
			Column (
				modifier = Modifier
					.weight(1f)
					.fillMaxHeight(),
				verticalArrangement = Arrangement.Center,
				horizontalAlignment = Alignment.End
			){
				IconButton(
					modifier = Modifier
						.clip(CircleShape)
						.background(backgroundDefault),
					onClick = { }
				) {
					Icon(
						imageVector = ImageVector.vectorResource(id = R.drawable.ic_call),
						contentDescription = "Call"
					)
				}
			}
		}
	}
}

@Preview
@Composable
private fun FarmOptHolderPreview() {
	FarmOptHolder(
		modifier = Modifier
			.fillMaxWidth()
	)
}