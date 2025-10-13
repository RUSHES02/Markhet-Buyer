package enp.oneroot.marketplace.marketPrices.presentation.viewModel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import enp.oneroot.marketplace.core.data.local.CropTypeManager
import enp.oneroot.marketplace.core.domain.CropTypes
import enp.oneroot.marketplace.core.domain.modal.Buyer
import enp.oneroot.marketplace.core.domain.util.ErrorEvent
import enp.oneroot.marketplace.core.domain.util.onError
import enp.oneroot.marketplace.core.domain.util.onSuccess
import enp.oneroot.marketplace.core.presentation.utils.getCropName
import enp.oneroot.marketplace.home.domain.HomeRepository
import enp.oneroot.marketplace.home.presentation.state.GetDailyPriceState
import enp.oneroot.marketplace.marketPrices.domain.MarketPriceRepository
import enp.oneroot.marketplace.marketPrices.presentation.state.MarketPriceState
import enp.oneroot.marketplace.priceControl.domain.PriceRepository
import enp.oneroot.marketplace.profile.presentation.state.UpdateDetailState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class RatesViewModel (
    private val homeRepository: HomeRepository,
    val cropTypeManager: CropTypeManager,
    private val priceRepository: PriceRepository,
    private val marketPriceRepository: MarketPriceRepository,
): ViewModel() {
    private val _events = Channel<ErrorEvent>()
    val events = _events.receiveAsFlow()
    var cropType = cropTypeManager.getCropType()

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
            initialize.update { false }
        }
    }

    private val _getDailyPrice = MutableStateFlow(GetDailyPriceState())
    val getDailyPrice = _getDailyPrice
        .onStart {
            getBuyerDetails()
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000L),
            initialValue = GetDailyPriceState()
        )
    fun getDailyPrice(selectedCropType: CropTypes? = null){
        viewModelScope.launch(Dispatchers.IO){
            _getDailyPrice.update { it.copy(loading = true) }
            priceRepository
                .getDailyPrice()
                .onSuccess { priceList ->
                    _getDailyPrice.update {
                        it.copy(
                            priceList = priceList,
                            loading = false,
                            success = true
                        )
                    }
                }
                .onError {
                    _getDailyPrice.update {
                        it.copy(
                            loading = false,
                            success = false
                        )
                    }
                    _events.send(ErrorEvent.Error(it))
                }
        }
    }

    private val _updatePrice = MutableStateFlow(UpdateDetailState())
    val updatePrice = _updatePrice.asStateFlow()
    fun updatePrice(price: Double, variety: String, selctedCropType: CropTypes){
        viewModelScope.launch(Dispatchers.IO)  {
            _updatePrice.update { it.copy(loading = true, success = false) }
            val storedPrice = priceRepository.getPriceByVariety(variety)
            if (storedPrice == null){
                priceRepository
                    .createDailyPrice(getCropName(selctedCropType), variety, price)
                    .onSuccess {
                        getDailyPrice()
                        _updatePrice.update {
                            it.copy(
                                success = true,
                                loading = false
                            )
                        }
                    }
                    .onError {
                        _updatePrice.update {
                            it.copy(
                                loading = false,
                                success = false
                            )
                        }
                        _events.send(ErrorEvent.Error(it))
                    }
            } else {
                priceRepository
                    .updatePrice(storedPrice.id, price)
                    .onSuccess {
                        _updatePrice.update {
                            it.copy(
                                success = true,
                                loading = false
                            )
                        }
                    }
                    .onError {
                        _updatePrice.update {
                            it.copy(
                                loading = false,
                                success = false
                            )
                        }
                        _events.send(ErrorEvent.Error(it))
                    }
            }
        }
    }


    fun clearPriceUpdateState(){
        _updatePrice.update {
            it.copy(
                success = false,
                loading = false
            )
        }
    }
    private val _marketPriceState = MutableStateFlow(MarketPriceState())
    val marketPriceState = _marketPriceState.asStateFlow()
    fun loadMarketPrice(selectedCrop: CropTypes? = null) {
        cropType = cropTypeManager.getCropType()
        viewModelScope.launch(Dispatchers.IO) {
            _marketPriceState.update { it.copy(loading = true) }
            marketPriceRepository
                .fetchMarkets(selectedCrop ?: cropType)
                .onSuccess { marketList ->
                    _marketPriceState.update { state ->
                        state.copy(
                            loading = false,
                            success = true,
                            marketList = marketList
                        )
                    }
                    Log.d("MarketPriceVm", "prices: $marketList")
                }
                .onError {
                    _marketPriceState.update { state ->
                        state.copy(
                            loading = false,
                            success = false
                        )
                    }
                }
        }
    }

}