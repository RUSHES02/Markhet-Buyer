package enp.oneroot.marketplace.orders.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.core.domain.CropTypes
import enp.oneroot.marketplace.core.presentation.components.CropsTabLayout
import enp.oneroot.marketplace.core.presentation.components.CustomAppBar
import enp.oneroot.marketplace.core.presentation.components.LoadingOverlay
import enp.oneroot.marketplace.orders.presentation.components.OrdersOverview
import enp.oneroot.marketplace.orders.presentation.mappers.toOrdersOverview
import enp.oneroot.marketplace.orders.presentation.state.OrdersListState
import enp.oneroot.marketplace.ui.theme.surfaceColor

@Composable
fun OrdersListScreen(
    cropList: List<CropTypes>,
    cropType: CropTypes,
    getOrderList: (CropTypes) -> Unit,
    orderListState: OrdersListState,
    getOrderDetails: (String) -> Unit,
) {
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
    Scaffold(
        topBar = {
            CustomAppBar(
                title = stringResource(R.string.orders),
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

                if (!orderListState.loading){
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        if (!orderList.isEmpty()){
                            items(orderList.size){
                                OrdersOverview(
                                    modifier = Modifier,
                                    ordersOverview = orderList[it].toOrdersOverview(),
                                    onClick = { id ->
                                        getOrderDetails(id)
                                    }
                                )
                            }
                        }
                    }
                }
            }

            LoadingOverlay(isLoading)
        }
    }
}