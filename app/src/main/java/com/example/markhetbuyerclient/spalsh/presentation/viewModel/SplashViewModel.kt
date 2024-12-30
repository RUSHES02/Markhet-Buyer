package com.example.markhetbuyerclient.spalsh.presentation.viewModel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.markhetbuyerclient.core.domain.util.onError
import com.example.markhetbuyerclient.core.domain.util.onSuccess
import com.example.markhetbuyerclient.spalsh.domain.SplashRepository
import com.example.markhetbuyerclient.spalsh.presentation.state.VerifyTokenState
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