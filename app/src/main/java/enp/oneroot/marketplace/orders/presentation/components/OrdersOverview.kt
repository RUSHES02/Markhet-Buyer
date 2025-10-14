package enp.oneroot.marketplace.orders.presentation.components

import android.util.Log
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.FlowRowOverflow
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.BlurredEdgeTreatment
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.core.domain.CropTypes
import enp.oneroot.marketplace.core.presentation.utils.DateCalculator
import enp.oneroot.marketplace.orders.presentation.modal.CompanyDetails
import enp.oneroot.marketplace.orders.presentation.modal.OrdersOverview
import enp.oneroot.marketplace.ui.theme.accentColor1
import enp.oneroot.marketplace.ui.theme.colorTransparent
import enp.oneroot.marketplace.ui.theme.greyPrimary1
import enp.oneroot.marketplace.ui.theme.greyPrimary2
import enp.oneroot.marketplace.ui.theme.greyPrimary3
import enp.oneroot.marketplace.ui.theme.inputFieldLabel
import enp.oneroot.marketplace.ui.theme.labelMedSmall
import enp.oneroot.marketplace.ui.theme.progressTacker
import enp.oneroot.marketplace.ui.theme.secondaryColor1
import enp.oneroot.marketplace.ui.theme.secondaryColor2
import enp.oneroot.marketplace.ui.theme.secondaryColor2Trans1
import enp.oneroot.marketplace.ui.theme.secondaryColor2Trans2
import enp.oneroot.marketplace.ui.theme.small

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun OrdersOverview(
    modifier: Modifier = Modifier,
    ordersOverview: OrdersOverview,
    onClick: (String) -> Unit,
) {
    Log.d("OrdersOverview", "OrdersOverview: ${ordersOverview.companyDetails.companyName} || ${ordersOverview.markedInterested}")
    Column{
        if (ordersOverview.markedInterested) {
            Row(
                modifier = Modifier
                    .clip(
                        shape = RoundedCornerShape(
                            topStart = 20.0f,
                            topEnd = 20.0f,
                            bottomStart = 0.0f,
                            bottomEnd = 0.0f
                        )
                    )
                    .fillMaxWidth()
                    .background(secondaryColor2)
                    .padding(8.dp)
                    .border(
                        border = BorderStroke(
                            width = 1.dp,
                            color = secondaryColor2
                        ),
                        shape = RoundedCornerShape(
                            topStart = 20.0f,
                            topEnd = 20.0f,
                            bottomStart = 0.0f,
                            bottomEnd = 0.0f
                        )
                    ),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    modifier = Modifier,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = ImageVector.vectorResource(id = R.drawable.ic_marked_ints),
                        contentDescription = null,
                        tint = greyPrimary1
                    )
                    Text(
                        text = stringResource(R.string.marked_as_interested),
                        style = MaterialTheme.typography.labelMedSmall,
                        color = greyPrimary1
                    )
                }

            }
        }
        Column(
            modifier = modifier
                .clip(
                    RoundedCornerShape(
                        topStart = if (ordersOverview.markedInterested) 0.0f else 20.0f,
                        topEnd = if (ordersOverview.markedInterested) 0.0f else 20.0f,
                        bottomStart = 20.0f,
                        bottomEnd = 20.0f
                    )
                )
                .background(
                    color = colorTransparent
                )
                .alpha(if (ordersOverview.markedInterested) 0.6f else 1f)
                .border(
                    border = BorderStroke(
                        width = 1.dp,
                        color = secondaryColor2
                    ),
                    shape = RoundedCornerShape(
                        topStart = if (ordersOverview.markedInterested) 0.0f else 20.0f,
                        topEnd = if (ordersOverview.markedInterested) 0.0f else 20.0f,
                        bottomStart = 20.0f,
                        bottomEnd = 20.0f
                    )
                )
                //            .blur(
                //                radius = 4.dp,
                //                edgeTreatment = BlurredEdgeTreatment.Unbounded
                //            )
                .clickable {
                    onClick(ordersOverview.id)
                }
                .padding(4.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Row(
                modifier = Modifier
                    .height(IntrinsicSize.Min),
                horizontalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                Column(
                    modifier = Modifier
                        .padding(4.dp)
                        .fillMaxHeight()
                        .width(IntrinsicSize.Max)
                        .padding(8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.SpaceEvenly
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        Text(
                            modifier = Modifier
                                .wrapContentSize(),
                            text = stringResource(R.string.minimum_qty),
                            maxLines = 1,
                            softWrap = true,
                            style = MaterialTheme.typography.labelMedSmall,
                            color = greyPrimary3
                        )

                        Text(
                            text = ordersOverview.minQuantity.toString(),
                            style = MaterialTheme.typography.labelLarge.copy(fontStyle = FontStyle.Italic),
                            fontSize = 24.sp,
                            color = greyPrimary2
                        )

                        Text(
                            text = ordersOverview.measure,
                            style = MaterialTheme.typography.progressTacker,
                            fontSize = 12.sp,
                            color = greyPrimary3
                        )
                    }

                    HorizontalDivider(
                        color = secondaryColor2,
                        thickness = 1.dp
                    )

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        Text(
                            modifier = Modifier
                                .wrapContentSize(),
                            text = stringResource(R.string.total_qty),
                            maxLines = 1,
                            softWrap = true,
                            style = MaterialTheme.typography.small,
                            color = greyPrimary3
                        )

                        Text(
                            text = ordersOverview.unit,
                            style = MaterialTheme.typography.labelMedium,
                            fontSize = 16.sp,
                            color = greyPrimary2
                        )

                        Text(
                            text = ordersOverview.measure,
                            style = MaterialTheme.typography.small,
                            color = greyPrimary3
                        )
                    }
                }

                VerticalDivider(
                    color = secondaryColor2,
                    thickness = 1.dp
                )

                Column(
                    modifier = Modifier
                        .padding(4.dp)
                        .fillMaxHeight()
                        .width(IntrinsicSize.Max)
                        .weight(1f),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Spacer(modifier = Modifier.weight(1f))

                        Text(
                            modifier = Modifier
                                .clip(RoundedCornerShape(50f))
                                .background(accentColor1)
                                .padding(horizontal = 8.dp, vertical = 2.dp),
                            text = stringResource(
                                R.string.expires_in_days,
                                DateCalculator.daysLeft(ordersOverview.expiresAt),
                            ),
                            style = MaterialTheme.typography.labelMedSmall,
                            color = greyPrimary2
                        )
                    }

                    if ((ordersOverview.cropType == CropTypes.MAIZE || ordersOverview.cropType == CropTypes.SUNFLOWER) && ordersOverview.moisturePercent != null) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "${stringResource(R.string.moisture)}: ${ordersOverview.moisturePercent}%",
                                style = MaterialTheme.typography.inputFieldLabel,
                                color = greyPrimary2,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    } else if ((ordersOverview.cropType != CropTypes.MAIZE && ordersOverview.cropType != CropTypes.SUNFLOWER) && ordersOverview.infoList.isNotEmpty()) {
                        FlowRow(
                            modifier = Modifier
                                .height(IntrinsicSize.Min)
                                .fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp),
                            overflow = FlowRowOverflow.Clip
                        ) {
                            ordersOverview.infoList.forEachIndexed { i, info ->
                                Row(
                                    modifier = Modifier
                                        .height(IntrinsicSize.Min),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Text(
                                        text = info,
                                        style = MaterialTheme.typography.titleMedium,
                                        color = greyPrimary3
                                    )
                                    // display the divider after each sub-heading except the last one
                                    if (i != ordersOverview.infoList.lastIndex) {
                                        VerticalDivider(
                                            thickness = 2.dp,
                                            color = greyPrimary3,
                                        )
                                    }
                                }
                            }
                        }
                    }

                    Row(
                        modifier = Modifier
                            .fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "₹ ${ordersOverview.priceRate}",
                            style = MaterialTheme.typography.titleMedium,
                            color = greyPrimary2,
                            fontWeight = FontWeight.Medium,
                            modifier = Modifier
                                .clip(RoundedCornerShape(20f))
                                .background(secondaryColor2Trans2)
                                .padding(4.dp)
                        )

                        Text(
                            text = "/",
                            style = MaterialTheme.typography.labelMedium,
                            color = greyPrimary3
                        )

                        Text(
                            text = ordersOverview.priceMeasure,
                            style = MaterialTheme.typography.progressTacker,
                            color = greyPrimary2,
                            modifier = Modifier
                                .clip(RoundedCornerShape(20f))
                                .background(secondaryColor2Trans2)
                                .padding(4.dp)
                        )
                    }
                    HorizontalDivider(
                        color = secondaryColor2,
                        thickness = 1.dp
                    )

                    Row(
                        modifier = Modifier
                            .fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        CompanyOverview(
                            modifier = Modifier
                                .weight(1f),
                            companyOverview = ordersOverview.companyDetails,
                        )
                        //                    IconButton(
                        //                        modifier = Modifier
                        //                            .size(24.dp)
                        //                            .clip(CircleShape)
                        //                            .background(secondaryColor2Trans1),
                        //                        onClick = {  }
                        //                    ) {
                        Box(
                            modifier = Modifier
                                .clip(CircleShape)
                                .size(36.dp)
                                .background(secondaryColor2Trans1)
                                .padding(8.dp)
                                .clickable {
                                    onClick(ordersOverview.id)
                                },
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = ImageVector.vectorResource(id = R.drawable.ic_arrow_right),
                                contentDescription = null,
                                tint = secondaryColor1
                            )
                        }
                        //                    }
                    }
                }
            }

            //        Row(
            //            modifier = Modifier
            //                .fillMaxWidth(),
            //            horizontalArrangement = Arrangement.Center,
            //        ) {
            //            CustomButton(
            //                modifier = Modifier
            //                    .fillMaxWidth(),
            //                text = stringResource(R.string.check_details),
            //                onClick = {
            //
            //                }
            //            )
            //        }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun OrdersOverviewPreview(){
    OrdersOverview(
        ordersOverview = OrdersOverview(
            id = "",
            cropType = CropTypes.SUNFLOWER,
            companyDetails = CompanyDetails(
                companyName = "Company Name",
                companyLogo = "",
                isActive = true,
                isVerified = true,
                distance = 0.0,
                location = "Location"
            ),
            measure = "Tons",
            minQuantity = 30f,
            unit = "7000",
            moisturePercent = 8.0f,
            priceMeasure = "kg",
            priceRate = 30f,
            expiresAt = "2023-10-10",
            infoList = listOf(
                "Info 1",
                "Info 2",
                "Info 3"
            )
        ),
        onClick = {a ->}
    )
}