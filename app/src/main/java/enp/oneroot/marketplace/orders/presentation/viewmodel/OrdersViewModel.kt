package enp.oneroot.marketplace.orders.presentation.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import enp.oneroot.marketplace.core.data.local.BuyerCoordinateManager
import enp.oneroot.marketplace.core.data.local.CropTypeManager
import enp.oneroot.marketplace.core.domain.CropTypes
import enp.oneroot.marketplace.core.domain.modal.Buyer
import enp.oneroot.marketplace.core.domain.util.onError
import enp.oneroot.marketplace.core.domain.util.onSuccess
import enp.oneroot.marketplace.core.presentation.utils.DateCalculator
import enp.oneroot.marketplace.core.presentation.utils.DistanceCalculator
import enp.oneroot.marketplace.core.presentation.utils.DistanceCalculator.roundToTwoDecimalPlaces
import enp.oneroot.marketplace.home.domain.HomeRepository
import enp.oneroot.marketplace.orders.domain.OrdersRepository
import enp.oneroot.marketplace.orders.presentation.state.InterestedState
import enp.oneroot.marketplace.orders.presentation.state.OrderDetailState
import enp.oneroot.marketplace.orders.presentation.state.OrdersListState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class OrdersViewModel(
    private val ordersRepository: OrdersRepository,
    private val homeRepository: HomeRepository,
    private val coordinateManager: BuyerCoordinateManager,
    val cropTypeManager: CropTypeManager,
): ViewModel() {

    var cropType = cropTypeManager.getCropType()
    var buyerCoordinates = coordinateManager.getCoordinates()
    private val _buyerFlow = MutableStateFlow(Buyer())
    val buyerFlow = _buyerFlow.asStateFlow()
    var initialize = MutableStateFlow(true)
    fun getBuyerDetails(){
        viewModelScope.launch(Dispatchers.IO) {
            _buyerFlow.update { it.copy(loading = true) }
            homeRepository
                .getBuyerDetails()
                .onSuccess { buyer ->
                    _buyerFlow.update {
                        it.copy(
                            loading = false,
                            success = true,
                            crops = buyer.crops,
                            id = buyer.id,
                            isVerified = buyer.isVerified,
                            identity = buyer.identity,
                            language = buyer.language,
                            mobileNumber = buyer.mobileNumber,
                            name = buyer.name,
                            pincode = buyer.pincode,
                            taluk = buyer.pincode,
                            village = buyer.village,
                            district = buyer.district,
                            state = buyer.state,
                            profileImage = buyer.profileImage,
                            score = buyer.score,
                            userPlan = buyer.userPlan,
                        )
                    }
                }
                .onError {
                    _buyerFlow.update {
                        it.copy(
                            loading = false,
                            success = false
                        )
                    }
                }
        }
    }

    private val _ordersList = MutableStateFlow(OrdersListState())
    val ordersList = _ordersList.asStateFlow()
//        .onStart {
//            getBuyerDetails()
//        }
//        .stateIn(
//            scope = viewModelScope,
//            started = SharingStarted.WhileSubscribed(5000L),
//            initialValue = OrdersListState()
//        )

    fun getPurchaseOrderList(selectedCrop: CropTypes? = null){
//        cropType = cropTypeManager.getCropType()
        buyerCoordinates = coordinateManager.getCoordinates()
        viewModelScope.launch(Dispatchers.IO){
            _ordersList.value = OrdersListState(loading = true)
            ordersRepository
                .getPoList(selectedCrop ?: cropType)
                .onSuccess { response ->
                    val orderList = response.map { order ->
                        order.copy(
                            distance = DistanceCalculator.haversine(
                                farmerCoordinates = order.coordinates,
                                buyerCoordinates = buyerCoordinates
                            ).roundToTwoDecimalPlaces()
                        )
                    }
                    _ordersList.value = OrdersListState(
                        loading = false,
                        success = true,
                        ordersList = orderList.sortedBy { it.distance }
                    )
                    cropType = selectedCrop ?: cropType
                }
                .onError {
                    _ordersList.value = OrdersListState(
                        loading = false,
                        success = false,
                        ordersList = emptyList()
                    )
                }
        }
    }

    private val _orderDetailsState = MutableStateFlow(OrderDetailState())
    val orderDetailsState = _orderDetailsState.asStateFlow()

    fun getOrderDetails(orderId: String) {
        viewModelScope.launch(Dispatchers.IO) {
            _orderDetailsState.value = OrderDetailState(loading = true)
            buyerCoordinates = coordinateManager.getCoordinates()
            ordersRepository.getPo(orderId)
                .onSuccess { order ->
                    _orderDetailsState.value = OrderDetailState(
                        loading = false,
                        success = true,
                        orderDetail = order.copy(
                            distance  = DistanceCalculator.haversine(
                                farmerCoordinates = order.coordinates,
                                buyerCoordinates = buyerCoordinates
                            ).roundToTwoDecimalPlaces()
                        )
                    )
                    cropType = order.cropType
                }
                .onError {
                    _orderDetailsState.value = OrderDetailState(
                        loading = false,
                        success = false,
                        orderDetail = null
                    )
                }
        }
    }

    private val _interestedState = MutableStateFlow(InterestedState())
    val interestedState = _interestedState.asStateFlow()

    fun addInterested(qty: Int, days: Int, orderId: String){
        viewModelScope.launch(Dispatchers.IO) {
            _interestedState.value = InterestedState(loading = true)
            val commitDate = DateCalculator.addDaysToToday(days.toLong())
            ordersRepository.addInterest(
                    quantity = qty,
                    commitDate = commitDate,
                    poId = orderId
                )
                .onSuccess {
                    _interestedState.value = InterestedState(
                        loading = false,
                        success = true,
                    )
                }
                .onError {
                    _interestedState.value = InterestedState(
                        loading = false,
                        success = false,
                    )
                }
        }
    }

    fun clearOrderDetailsState(){
        _orderDetailsState.update {
            it.copy(
                loading = false,
                success = false,
                orderDetail = null
            )
        }

        _interestedState.update {
            it.copy(
                loading = false,
                success = false,
            )
        }
    }
}