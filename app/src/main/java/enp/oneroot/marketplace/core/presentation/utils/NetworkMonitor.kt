package enp.oneroot.marketplace.core.presentation.utils

import android.content.Context
import android.net.ConnectivityManager
import android.net.Network
import android.net.NetworkCapabilities
import android.net.NetworkRequest
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

/**
 * NetworkMonitor is a class responsible for monitoring the network connectivity status of the device.
 * It provides a [StateFlow] that emits `true` when a network connection is available and `false` otherwise.
 *
 * @param context The application context used to access system services.
 */
class NetworkMonitor(context: Context) {
	private val connectivityManager =
		context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
	
	private val _isConnected = MutableStateFlow(false)
	val isConnected: StateFlow<Boolean> = _isConnected
	
	init {
		val networkCallback = object : ConnectivityManager.NetworkCallback() {
			override fun onAvailable(network: Network) {
				_isConnected.value = true
			}
			
			override fun onLost(network: Network) {
				_isConnected.value = false
			}
		}
		
		val networkRequest = NetworkRequest.Builder()
			.addTransportType(NetworkCapabilities.TRANSPORT_WIFI)
			.addTransportType(NetworkCapabilities.TRANSPORT_CELLULAR)
			.addTransportType(NetworkCapabilities.TRANSPORT_ETHERNET)
			.build()
		
		connectivityManager.registerNetworkCallback(networkRequest, networkCallback)
		
		// Initialize with the current network state
		_isConnected.value = checkInitialConnectivity()
	}
	
	private fun checkInitialConnectivity(): Boolean {
		val activeNetwork = connectivityManager.activeNetwork ?: return false
		val capabilities = connectivityManager.getNetworkCapabilities(activeNetwork) ?: return false
		return capabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) ||
			capabilities.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) ||
			capabilities.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET)
	}
}
