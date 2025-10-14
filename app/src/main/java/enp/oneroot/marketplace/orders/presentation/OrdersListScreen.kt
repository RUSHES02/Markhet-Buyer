package enp.oneroot.marketplace.orders.presentation

import android.content.Intent
import android.net.Uri
import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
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
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import enp.oneroot.marketplace.BuildConfig
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.analytics.Analytics
import enp.oneroot.marketplace.analytics.CallAnalytics
import enp.oneroot.marketplace.core.domain.CropTypes
import enp.oneroot.marketplace.core.presentation.components.CropsTabLayout
import enp.oneroot.marketplace.core.presentation.components.CustomAppBar
import enp.oneroot.marketplace.core.presentation.components.CustomSlider
import enp.oneroot.marketplace.core.presentation.components.LoadingOverlay
import enp.oneroot.marketplace.orders.presentation.components.OrdersOverview
import enp.oneroot.marketplace.orders.presentation.mappers.toOrdersOverview
import enp.oneroot.marketplace.orders.presentation.state.OrdersListState
import enp.oneroot.marketplace.ui.theme.greyPrimary2
import enp.oneroot.marketplace.ui.theme.greyPrimary3
import enp.oneroot.marketplace.ui.theme.greySecondary1
import enp.oneroot.marketplace.ui.theme.primaryColor1
import enp.oneroot.marketplace.ui.theme.secondaryColor1
import enp.oneroot.marketplace.ui.theme.secondaryColor2
import enp.oneroot.marketplace.ui.theme.surfaceColor
import org.koin.compose.koinInject

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OrdersListScreen(
    cropList: List<CropTypes>,
    buyerId: String,
    cropType: CropTypes,
    getOrderList: (CropTypes) -> Unit,
    orderListState: OrdersListState,
    getOrderDetails: (String) -> Unit,
) {
    val analytics: Analytics = koinInject()

    LaunchedEffect(Unit) {
        analytics.order.trackOrderListPage()
    }

    var selectedCropType by remember {
        mutableStateOf(cropType)
    }
    val context = LocalContext.current
    var isLoading by remember {
        mutableStateOf(true)
    }

    var orderList by remember(orderListState) {
        mutableStateOf(orderListState.ordersList)
    }

    LaunchedEffect(orderListState.loading) {
        isLoading = orderListState.loading
    }

    LaunchedEffect(orderListState) {
        orderList = orderListState.ordersList
    }

    var sliderValue by remember { mutableStateOf(0) }
    val tickValues = listOf(0, 50, 100, 150, 200, 250, 300)

    LaunchedEffect(sliderValue) {
        Log.d("slider", "sliderValue: ${sliderValue}")
    }

    Scaffold(
        topBar = {
            CustomAppBar(
                title = stringResource(R.string.orders),
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                modifier = Modifier
                    .wrapContentHeight(),
                onClick = {
                    analytics.call.trackCustomerService(
                        source = CallAnalytics.CustomerServiceSource.CALL_LOG
                    )
                    val dialIntent = Intent(Intent.ACTION_DIAL).apply {
                        data = Uri.parse("tel:${BuildConfig.ORDER_CUS_SER}")
                    }
                    context.startActivity(dialIntent)
                },
                shape = RoundedCornerShape(20f),
                contentColor = primaryColor1,
                containerColor = secondaryColor1,
                content = {
                    Row(
                        modifier = Modifier
                            .padding(horizontal = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            modifier = Modifier
                                .size(20.dp),
                            imageVector = ImageVector.vectorResource(R.drawable.ic_customer_sup),
                            contentDescription = "",
                            tint = primaryColor1
                        )

                        Text(
                            text = stringResource(R.string.help),
                            color = primaryColor1,
                            style = MaterialTheme.typography.labelMedium
                        )
                    }
                },
            )
        }
    ){ innerPadding ->
        Box(
            modifier = Modifier
                .background(surfaceColor)
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
        ){
            Column(
                modifier = Modifier
                    .fillMaxSize(),
//					.background(surfaceColor),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                CropsTabLayout(
                    modifier = Modifier
                        .fillMaxWidth(),
                    cropList = cropList,
                    selectedCrop = cropType,
                    onClick = { cropType ->
                        selectedCropType = cropType
                        getOrderList(cropType)
                    }
                )

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(5.dp),
                    shape = RoundedCornerShape(20f),
                    colors = CardDefaults.cardColors(
                        containerColor = surfaceColor,

                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(20f))
                            .padding(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "${stringResource(R.string.dis_fil_label)}: (0km -350km)",
                            style = MaterialTheme.typography.labelMedium,
                            color = greySecondary1,
                            fontSize = 12.sp,
                            textAlign = TextAlign.Center
                        )

                        CustomSlider(
                            modifier = Modifier
                                .fillMaxWidth(),
                            tickValues = tickValues,
                            value = sliderValue,
                            onValueChange = { sliderValue = it },
                            showIndicator = true,
                            showLabel = false
                        )
                    }
                }


                if (!orderListState.loading){
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        if (!orderList.isEmpty()){
                            itemsIndexed(orderList){ i, order ->
                                if (sliderValue == 0 || order.distance <= sliderValue) {
                                    Log.d("OrdersOverview", "OrdersOverview: ${order.companyName} || ${order.interestedList}")

                                    OrdersOverview(
                                        modifier = Modifier,
                                        ordersOverview = order.toOrdersOverview(buyerId),
                                        onClick = { id ->
                                            getOrderDetails(id)
                                        }
                                    )
                                }
                            }
                        }

                        item{
                            Spacer(modifier = Modifier.size(20.dp))
                        }
                    }
                }
                if (orderListState.ordersList.isEmpty() && !orderListState.loading){
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                    ) {
                        OrdersNotPresent(
                            modifier = Modifier
                                .align(Alignment.Center)
                        )
                    }
                }
            }

            LoadingOverlay(isLoading)
        }
    }
}

@Preview
@Composable
private fun OrdersNotPresent(
    modifier: Modifier = Modifier
){
    Column(
        modifier = modifier
            .width(IntrinsicSize.Min)
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            modifier = Modifier
                .width(220.dp),
            painter = painterResource(R.drawable.img_no_farms),
            contentDescription = stringResource(R.string.no_farms_head),
            contentScale = ContentScale.Crop
        )
        Text(
            text = stringResource(R.string.no_order_des),
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center,
            color = greyPrimary3
        )
    }
}