package enp.oneroot.marketplace.spalsh.presentation.viewModel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import enp.oneroot.marketplace.core.domain.util.onError
import enp.oneroot.marketplace.core.domain.util.onSuccess
import enp.oneroot.marketplace.spalsh.domain.SplashRepository
import enp.oneroot.marketplace.spalsh.presentation.state.VerifyTokenState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class SplashViewModel(
	private val splashRepository: SplashRepository,
): ViewModel() {
	
	private val _verifyTokenState = MutableStateFlow(VerifyTokenState())
	val verifyTokenState = _verifyTokenState.asStateFlow()
	fun verifyToken(){
		viewModelScope.launch(Dispatchers.IO){
			_verifyTokenState.update { it.copy(loading = true) }
			splashRepository
				.verifyToken()
				.onSuccess { response ->
					_verifyTokenState.update {
						it.copy(
							loading = false,
							success = true
						)
					}
					Log.d("splash vm", "verifyToken: success ${response}")
				}
				.onError {error ->
					_verifyTokenState.update {
						it.copy(
							loading = false,
							success = false
						)
					}
					Log.d("splash vm", "verifyToken: error ${error}")
				}
		}
	}
}