package enp.oneroot.marketplace.priceControl.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.core.domain.CropTypes
import enp.oneroot.marketplace.priceControl.domain.modal.Price
import enp.oneroot.marketplace.ui.theme.greySecondary1
import enp.oneroot.marketplace.ui.theme.greySecondary4
import enp.oneroot.marketplace.ui.theme.primaryColor1
import enp.oneroot.marketplace.ui.theme.primaryColor3
import enp.oneroot.marketplace.ui.theme.secondaryColor1
import enp.oneroot.marketplace.ui.theme.secondaryColor2Trans2

@Composable
fun PriceController(
	modifier: Modifier = Modifier,
	priceObject: Price,
	onPriceChange: (Double) -> Unit,
) {
	val unitMap = mapOf(
		CropTypes.TENDER_COCONUT to "nut",
		CropTypes.DRY_COCONUT to "kg",
		CropTypes.TURMERIC to "kg",
		CropTypes.BANANA to "kg",
		CropTypes.SUNFLOWER to "quintal",
		CropTypes.MAIZE to "quintal",
	)
	
	var price by remember { mutableStateOf(if (priceObject.price == 0.0) "" else priceObject.price.toString()) }
	val floatRegex = remember { Regex("^\\d*(\\.\\d{0,2})?\$") }
	LaunchedEffect(price) {
		if (price.isNotEmpty())
			onPriceChange(price.toDouble())
	}
	Column(
		verticalArrangement = Arrangement.spacedBy(4.dp),
		horizontalAlignment = Alignment.CenterHorizontally
	) {
		Text(
			modifier = Modifier
				.fillMaxWidth(),
			text = priceObject.cropVariety,
			style = MaterialTheme.typography.bodySmall,
			color = greySecondary1
		)
		
		Row(
			modifier = modifier
				.clip(RoundedCornerShape(20f))
				.background(primaryColor1)
				.padding(vertical = 8.dp),
			horizontalArrangement = Arrangement.SpaceEvenly,
			verticalAlignment = Alignment.CenterVertically
		) {
			Icon(
				imageVector = Icons.Default.Remove,
				contentDescription = "Decrease",
				tint = greySecondary1,
				modifier = Modifier
					.clickable {
						price = (price.toDoubleOrNull()?.minus(0.25) ?: 0.0).toString()
					}
			)
			
			Row (
				verticalAlignment = Alignment.CenterVertically,
				horizontalArrangement = Arrangement.spacedBy(4.dp)
			){
				Icon(
					modifier = Modifier
						.size(25.dp),
					painter = painterResource(id = R.drawable.ic_rs),
					contentDescription = "",
					tint = secondaryColor1
				)
				Column(
					horizontalAlignment = Alignment.CenterHorizontally,
					verticalArrangement = Arrangement.spacedBy(4.dp)
				) {
					BasicTextField(
						value = price,
						onValueChange = {
							if (it.isNotEmpty() && it.matches(floatRegex) && it.toDouble() >= 0.0) {
								price = it
							} else if (it.isEmpty()) {
								price = ""
							}
						},
						keyboardOptions = KeyboardOptions.Default.copy(
							keyboardType = KeyboardType.Number
						),
						cursorBrush = SolidColor(secondaryColor1),
						textStyle = MaterialTheme.typography.titleMedium.copy(
							color = secondaryColor1,
							textAlign = TextAlign.Center
						),
						modifier = Modifier
							.clip(RoundedCornerShape(20f))
							.background(primaryColor3)
							.padding(
								vertical = 8.dp,
								horizontal = 16.dp
							),
					)
				}
				Text(
					text = "per ${unitMap[priceObject.cropType].toString()}",
					style = MaterialTheme.typography.bodyLarge,
					color = greySecondary4
				)
			}
			
			Icon(
				imageVector = Icons.Default.Add,
				contentDescription = "Increase",
				tint = greySecondary1,
				modifier = Modifier
					.clickable {
						price = (price.toDoubleOrNull()?.plus(0.25) ?: 0.0).toString()
					}
			)
		}
	}
}

@Preview(showBackground = true)
@Composable
private fun PriceControlPreview(){
	PriceController(
		modifier = Modifier
			.fillMaxWidth(),
		priceObject = Price(
			cropType = CropTypes.TENDER_COCONUT,
			cropVariety = "TODO()",
			id = "TODO()",
			price = 45.6
		),
		onPriceChange = {},
//		focusRequester = FocusRequester(),
	)
}