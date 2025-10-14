package enp.oneroot.marketplace.orders.presentation

import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.analytics.Analytics
import enp.oneroot.marketplace.core.domain.CropTypes
import enp.oneroot.marketplace.core.presentation.components.CircularCropTile
import enp.oneroot.marketplace.core.presentation.components.CustomAppBar
import enp.oneroot.marketplace.core.presentation.components.CustomButton
import enp.oneroot.marketplace.core.presentation.components.LoadingOverlay
import enp.oneroot.marketplace.core.presentation.utils.DateCalculator
import enp.oneroot.marketplace.core.presentation.utils.getCropName
import enp.oneroot.marketplace.orders.presentation.components.InterestedDialogBox
import enp.oneroot.marketplace.orders.presentation.mappers.toOrdersOverview
import enp.oneroot.marketplace.orders.presentation.modal.CompanyDetails
import enp.oneroot.marketplace.orders.presentation.modal.OrdersOverview
import enp.oneroot.marketplace.orders.presentation.state.InterestedState
import enp.oneroot.marketplace.orders.presentation.state.OrderDetailState
import enp.oneroot.marketplace.ui.theme.accentColor1
import enp.oneroot.marketplace.ui.theme.buttonText
import enp.oneroot.marketplace.ui.theme.greyPrimary2
import enp.oneroot.marketplace.ui.theme.greyPrimary3
import enp.oneroot.marketplace.ui.theme.greySecondary1
import enp.oneroot.marketplace.ui.theme.greySecondary2
import enp.oneroot.marketplace.ui.theme.greyTertiary2
import enp.oneroot.marketplace.ui.theme.hintBold
import enp.oneroot.marketplace.ui.theme.inputFieldLabel
import enp.oneroot.marketplace.ui.theme.inputPlaceholder
import enp.oneroot.marketplace.ui.theme.labelMedSmall
import enp.oneroot.marketplace.ui.theme.orangeTrans1
import enp.oneroot.marketplace.ui.theme.progressTacker
import enp.oneroot.marketplace.ui.theme.secondaryColor1
import enp.oneroot.marketplace.ui.theme.secondaryColor2
import enp.oneroot.marketplace.ui.theme.secondaryColor2Trans1
import enp.oneroot.marketplace.ui.theme.secondaryColor2Trans2
import enp.oneroot.marketplace.ui.theme.small
import enp.oneroot.marketplace.ui.theme.surfaceColor
import org.koin.compose.koinInject

@Composable
fun OrderDetailsScreen(
    orderId: String,
    buyerId: String,
    orderDetailState: OrderDetailState,
    getOrders: (String) -> Unit,
    onBack: () -> Unit,
    onInterested: (qty: Int, days: Int, id: String) -> Unit,
    interestedState: InterestedState
) {
    val context = LocalContext.current
    val analytics: Analytics = koinInject()
    var isLoading by remember {
        mutableStateOf(true)
    }

    LaunchedEffect(Unit) {
        getOrders(orderId)
    }

    LaunchedEffect(orderDetailState.loading) {
        isLoading = orderDetailState.loading
    }
    LaunchedEffect(orderDetailState.success) {
        if (orderDetailState.success){
            analytics.order.trackOrderDetailPage(
                orderId = orderId,
                cropName = getCropName(orderDetailState.orderDetail?.cropType!!),
                companyName = orderDetailState.orderDetail.companyName,
            )
        }
    }
    val lngTag = AppCompatDelegate.getApplicationLocales().toLanguageTags()

    var interestedDialog by remember {
        mutableStateOf(false)
    }
    if (interestedDialog){
        InterestedDialogBox(
            onDismiss = {
                interestedDialog = false
            },
            onSubmit = { qty, days ->
                onInterested(qty, days, orderId)
            },
            measure = orderDetailState.orderDetail?.measure ?: ""
        )
    }
    LaunchedEffect(interestedState.loading) {
        isLoading = interestedState.loading
    }
    LaunchedEffect(interestedState.success) {
        if (interestedState.success){
            Toast.makeText(context,
                context.getString(R.string.interested_sccess_msg), Toast.LENGTH_SHORT).show()
            analytics.order.trackInterestedSubmitted(
                orderId = orderId,
                cropName = getCropName(orderDetailState.orderDetail?.cropType!!),
                companyName = orderDetailState.orderDetail.companyName,
            )
            interestedDialog = false
            onBack()
        }
    }

    Scaffold(
        topBar = {
            CustomAppBar(
                title = stringResource(R.string.orders),
                onBackClick = { onBack() }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .background(surfaceColor)
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
        ){
            if (orderDetailState.orderDetail != null) {
                val orderOverview = orderDetailState.orderDetail.toOrdersOverview(buyerId)
                Log.d("OrdersOverview", "OrdersOverview: ${orderOverview.companyDetails.companyName} || ${orderOverview.markedInterested}")

                Column(
                    modifier = Modifier
                        .fillMaxSize(),
//                    verticalArrangement = Arrangement.SpaceBetween,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .weight(1f),
                        //					.background(surfaceColor),
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        OrderCard(
                            modifier = Modifier
                                .fillMaxWidth(),
                            lngTag = lngTag,
                            orderOverview = orderOverview
                        )

                        when (lngTag) {
                            "en" -> {
                                orderDetailState.orderDetail.specificationEn?.let { spec ->
                                    DetailBox(
                                        modifier = Modifier
                                            .fillMaxWidth(),
                                        text = spec,
                                        heading = stringResource(R.string.specification)
                                    )
                                }
                            }

                            "kn" -> {
                                orderDetailState.orderDetail.specificationKn?.let { spec ->
                                    DetailBox(
                                        modifier = Modifier
                                            .fillMaxWidth(),
                                        text = spec,
                                        heading = stringResource(R.string.specification)
                                    )
                                } ?: orderDetailState.orderDetail.specificationEn?.let { spec ->
                                    DetailBox(
                                        modifier = Modifier
                                            .fillMaxWidth(),
                                        text = spec,
                                        heading = stringResource(R.string.specification)
                                    )
                                }
                            }

                            "te" -> {
                                orderDetailState.orderDetail.specificationTe?.let { spec ->
                                    DetailBox(
                                        modifier = Modifier
                                            .fillMaxWidth(),
                                        text = spec,
                                        heading = stringResource(R.string.specification)
                                    )
                                } ?: orderDetailState.orderDetail.specificationEn?.let { spec ->
                                    DetailBox(
                                        modifier = Modifier
                                            .fillMaxWidth(),
                                        text = spec,
                                        heading = stringResource(R.string.specification)
                                    )
                                }
                            }

                            else -> {
                                orderDetailState.orderDetail.specificationEn?.let { spec ->
                                    DetailBox(
                                        modifier = Modifier
                                            .fillMaxWidth(),
                                        text = spec,
                                        heading = stringResource(R.string.specification)
                                    )
                                }
                            }
                        }

                        when (lngTag) {
                            "en" -> {
                                orderDetailState.orderDetail.termsAndConditionsEn?.let { terms ->
                                    DetailBox(
                                        modifier = Modifier
                                            .fillMaxWidth(),
                                        text = terms,
                                        heading = stringResource(R.string.t_and_c)
                                    )
                                }
                            }

                            "kn" -> {
                                orderDetailState.orderDetail.termsAndConditionsKn?.let { terms ->
                                    DetailBox(
                                        modifier = Modifier
                                            .fillMaxWidth(),
                                        text = terms,
                                        heading = stringResource(R.string.t_and_c)
                                    )
                                } ?: orderDetailState.orderDetail.termsAndConditionsEn?.let { terms ->
                                    DetailBox(
                                        modifier = Modifier
                                            .fillMaxWidth(),
                                        text = terms,
                                        heading = stringResource(R.string.t_and_c)
                                    )
                                }
                            }

                            "te" -> {
                                orderDetailState.orderDetail.termsAndConditionsTe?.let { terms ->
                                    DetailBox(
                                        modifier = Modifier
                                            .fillMaxWidth(),
                                        text = terms,
                                        heading = stringResource(R.string.t_and_c)
                                    )
                                } ?: orderDetailState.orderDetail.termsAndConditionsEn?.let { terms ->
                                    DetailBox(
                                        modifier = Modifier
                                            .fillMaxWidth(),
                                        text = terms,
                                        heading = stringResource(R.string.t_and_c)
                                    )
                                }
                            }

                            else -> {
                                orderDetailState.orderDetail.termsAndConditionsEn?.let { terms ->
                                    DetailBox(
                                        modifier = Modifier
                                            .fillMaxWidth(),
                                        text = terms,
                                        heading = stringResource(R.string.t_and_c)
                                    )
                                }
                            }
                        }
                    }

                    CustomButton(
                        modifier = Modifier
                            .fillMaxWidth(),
                        text = stringResource(R.string.interested),
                        disabled = orderOverview.markedInterested,
                        onClick = {
                            interestedDialog = true
                            analytics.order.trackInterestedClicked(
                                orderId = orderId,
                                cropName = getCropName(orderDetailState.orderDetail.cropType),
                                companyName = orderDetailState.orderDetail.companyName,
                            )
                        }
                    )
                }
            }

            LoadingOverlay(isLoading)
        }
    }

}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun OrderCard(
    modifier: Modifier = Modifier,
    lngTag: String,
    orderOverview: OrdersOverview
) {
    Column(
        modifier = modifier
            .background(secondaryColor2Trans1)
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Row(
            modifier = Modifier
                .wrapContentHeight()
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                modifier = Modifier
                    .wrapContentHeight(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                CircularCropTile(
                    modifier = Modifier
                        .size(40.dp),
                    cropType = orderOverview.cropType,
                    selected = false,
                    color = surfaceColor,
                )
                Text(
                    text = getCropName(orderOverview.cropType, lngTag),
                    modifier = Modifier,
                    style = MaterialTheme.typography.inputFieldLabel,
                    color = greyPrimary3,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Text(
                modifier = Modifier
                    .clip(RoundedCornerShape(50f))
                    .background(accentColor1)
                    .padding(horizontal = 8.dp, vertical = 2.dp),
                text = stringResource(
                    R.string.expires_in_days,
                    DateCalculator.daysLeft(orderOverview.expiresAt),
                ),
                style = MaterialTheme.typography.inputFieldLabel,
                color = greyPrimary2
            )
        }

        Column(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = "${orderOverview.unit} ${orderOverview.measure}",
                style = MaterialTheme.typography.buttonText,
                color = greyPrimary2,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )


            Row(
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Minimum Quantity",
                    style = MaterialTheme.typography.progressTacker,
                    color = greyPrimary2,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Text(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20f))
                        .background(orangeTrans1)
                        .padding(4.dp),
                    text = orderOverview.minQuantity.toString(),
                    style = MaterialTheme.typography.hintBold,
                    color = greyPrimary2,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Text(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20f))
                        .background(orangeTrans1)
                        .padding(4.dp),
                    text = orderOverview.measure,
                    style = MaterialTheme.typography.hintBold,
                    color = greyPrimary2,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                if ((orderOverview.cropType == CropTypes.MAIZE || orderOverview.cropType == CropTypes.SUNFLOWER) && orderOverview.moisturePercent != null) {
                    Text(
                        text = "${stringResource(R.string.moisture)}: ${orderOverview.moisturePercent}%",
                        style = MaterialTheme.typography.labelMedium,
                        color = greyPrimary3,
                        textAlign = TextAlign.Center
                    )
                }else if ((orderOverview.cropType != CropTypes.MAIZE && orderOverview.cropType != CropTypes.SUNFLOWER) && orderOverview.infoList.isNotEmpty()) {
                    Row (
                        modifier = Modifier
                            .height(IntrinsicSize.Min),
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        orderOverview.infoList.forEachIndexed { i, info ->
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
                                if (i != orderOverview.infoList.lastIndex) {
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
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "₹ ${orderOverview.priceRate}",
                        style = MaterialTheme.typography.hintBold,
                        color = greyPrimary2,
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
                        text = orderOverview.priceMeasure,
                        style = MaterialTheme.typography.progressTacker,
                        color = greyPrimary2,
                        modifier = Modifier
                            .clip(RoundedCornerShape(20f))
                            .background(secondaryColor2Trans2)
                            .padding(4.dp)
                    )
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                HorizontalDivider(
                    color = secondaryColor2,
                    thickness = 1.dp
                )

                Text(
                    text = stringResource(R.string.delivered_at_location),
                    style = MaterialTheme.typography.small,
                    color = greySecondary2,
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 1,
                    modifier = Modifier
                        .clip(RoundedCornerShape(20f))
                        .background(secondaryColor2Trans2)
                        .padding(6.dp)
                )
            }
        }

        //company details
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                modifier = modifier
                    .height(IntrinsicSize.Min)
                    .weight(1f),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Column {
                    AsyncImage(
                        model = orderOverview.companyDetails.companyLogo,
                        contentDescription = null,
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(greyTertiary2),
                        placeholder = painterResource(R.drawable.img_user), // local drawable
                        error = painterResource(R.drawable.img_user), // optional error image
                    )
                }

                Column(
                    modifier = Modifier
                        .width(IntrinsicSize.Max)
                        .padding(4.dp),
                    verticalArrangement = Arrangement.spacedBy(2.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Row(
                        modifier = Modifier,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        if (orderOverview.companyDetails.isVerified) { // if the farmer is verified
                            Icon(
                                modifier = Modifier
                                    .size(10.dp),
                                imageVector = ImageVector.vectorResource(id = R.drawable.ic_verify),
                                contentDescription = "Verified Company",
                                tint = secondaryColor1
                            )
                        }

                        Text(
                            text = orderOverview.companyDetails.companyName,
                            style = MaterialTheme.typography.hintBold,
                            color = greySecondary2,
                            fontSize = 10.sp,
                            lineHeight = 10.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    Row(
                        modifier = Modifier
                            .height(IntrinsicSize.Min),
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // village text
                        Text(
                            text = orderOverview.companyDetails.location,
                            style = MaterialTheme.typography.labelMedSmall,
                            color = greySecondary2,
                            overflow = TextOverflow.Ellipsis,
                            maxLines = 1
                        )
                    }
                }
            }

            Column(
                modifier = Modifier
                    .width(IntrinsicSize.Max)
                    .padding(4.dp)
                    .weight(1f),
                verticalArrangement = Arrangement.spacedBy(2.dp),
                horizontalAlignment = Alignment.End
            ) {
                Row(
                    modifier = Modifier
                        .height(IntrinsicSize.Min),
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically
                )  {
                    Icon(
                        modifier = Modifier
                            .size(12.dp),
                        imageVector = ImageVector.vectorResource(id = R.drawable.ic_location),
                        contentDescription = "Location",
                        tint = secondaryColor1
                    )
                    Text(
                        text = "${orderOverview.companyDetails.distance} ${stringResource(R.string.km_away)}",
                        style = MaterialTheme.typography.hintBold,
                        color = greyPrimary2,
                        overflow = TextOverflow.Ellipsis,
                        maxLines = 1,
                        modifier = Modifier
                    )
                }

                Row(
                    modifier = Modifier,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = stringResource(R.string.from_your_location),
                        style = MaterialTheme.typography.labelMedSmall,
                        fontSize = 8.sp,
                        lineHeight = 8.sp,
                        color = greyPrimary3
                    )
                }
            }
        }
    }
}

@Composable
fun DetailBox(
    modifier: Modifier = Modifier,
    text: String,
    heading: String
){

    var expanded by remember { mutableStateOf(false) }
    var textLayoutResult by remember { mutableStateOf<TextLayoutResult?>(null) }
    var isOverflowing by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalAlignment = Alignment.Start
    ) {
        Text(
            text = "${heading}:",
            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
            color = greyPrimary2
        )

        Column(
            modifier = modifier
                .animateContentSize()
                .clip(RoundedCornerShape(20f))
                .border(
                    width = 1.dp,
                    color = secondaryColor2,
                    shape = RoundedCornerShape(20f)
                )
                .padding(8.dp)// smooth expand/collapse
        ) {
            Text(
                text = text,
                maxLines = if (expanded) Int.MAX_VALUE else 8,
                overflow = TextOverflow.Ellipsis,
                onTextLayout = { result ->
                    textLayoutResult = result
                    if (!expanded) {
                        isOverflowing = result.hasVisualOverflow
                    }
                },
                color = greySecondary1,
                style = MaterialTheme.typography.labelMedium,
                fontSize = 14.sp,
                fontWeight = FontWeight.Light
            )

            if (isOverflowing || expanded) {
                Text(
                    text = if (expanded) stringResource(R.string.read_less) else stringResource(R.string.read_more),
                    color = secondaryColor1,
                    style = MaterialTheme.typography.inputPlaceholder,
                    modifier = Modifier
                        .padding(top = 4.dp)
                        .clickable { expanded = !expanded }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun DetailBoxPreview() {
    DetailBox(
        modifier = Modifier
            .fillMaxWidth(),
        text = "Lorem ipsum dolor sit amet, consectetur adipiscing elit. Sed do eiusmod tempor incididunt ut labore et dolore magna aliqua. Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris nisi ut aliquip ex ea commodo consequat. Duis aute irure dolor in reprehenderit in voluptate velit esse cillum dolore eu fugiat nulla pariatur. Excepteur sint occaecat cupidatat non proident, sunt in culpa qui officia deserunt mollit anim id est laborum.",
        heading = "heading"
    )
}

@Preview(showBackground = true)
@Composable
private fun OrderCardPreview() {
    OrderCard(
        modifier = Modifier
            .fillMaxWidth(),
        lngTag = "en",
        orderOverview = OrdersOverview(
            id = "",
            cropType = CropTypes.MAIZE,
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
                "Info 3",
                "Info 4",
                "Info 5",
            )
        ),
    )
}

//@Preview
//@Composable
//private fun OrderDetailsScreenPreview() {
//    OrderDetailsScreen(
//        orderId = "1",
//        orderDetailState = OrderDetailState(
//            loading = false,
//            orderDetail = PurchaseOrder(
//                id = "",
//                cropType = CropTypes.TENDER_COCONUT,
//                companyName = "Company Name",
//                companyLogo = "",
//                isActive = true,
//                isVerified = true,
//                distance = 0.0,
//                measure = "Tons",
//                minQuantity = 30f,
//                unit = "7000",
//                moisturePercent = 8.0f,
//                priceMeasure = "kg",
//                priceRate = 30f,
//                expiresAt = "2023-10-10",
//                coordinates = Coordinates(),
//                village = "village",
//                district = "district",
//                taluk = "taluk",
//                createdAt = "TODO()",
//                updatedAt = "TODO()"
//            )
//        ),
//        getOrders = {},
//        onBack = {},
//        onInterested = {a, b, c ->
//
//        },
//        interestedState = InterestedState()
//    )
//}