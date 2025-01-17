package com.example.markhetbuyerclient

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.util.Log
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.view.WindowCompat
import androidx.lifecycle.lifecycleScope
import androidx.navigation.compose.rememberNavController
import com.example.markhetbuyerclient.authentication.presentation.utils.AppSignatureHashHelper
import com.example.markhetbuyerclient.core.data.fcm.createNotificationChannel
import com.example.markhetbuyerclient.core.data.local.TokenManager
import com.example.markhetbuyerclient.core.domain.CoreRepository
import com.example.markhetbuyerclient.core.presentation.navigation.RootNavigationGraph
import com.example.markhetbuyerclient.ui.theme.MarkhetBuyerClientTheme
import com.google.android.play.core.appupdate.AppUpdateManager
import com.google.android.play.core.appupdate.AppUpdateManagerFactory
import com.google.android.play.core.install.model.AppUpdateType
import com.google.android.play.core.install.model.UpdateAvailability
import com.google.android.play.core.ktx.isFlexibleUpdateAllowed
import com.google.android.play.core.ktx.isImmediateUpdateAllowed
import kotlinx.coroutines.launch
import org.koin.compose.koinInject

class MainActivity : AppCompatActivity() {
	private lateinit var tokenReceiver: BroadcastReceiver
	private lateinit var appUpdateManager: AppUpdateManager
	private val updateType = AppUpdateType.IMMEDIATE
	
	@RequiresApi(Build.VERSION_CODES.TIRAMISU)
	override fun onCreate(savedInstanceState: Bundle?) {
		super.onCreate(savedInstanceState)
		
		val TAG = "MainActivity"
		appUpdateManager = AppUpdateManagerFactory.create(applicationContext)
		checkForUpdates()
		createNotificationChannel()
		enableEdgeToEdge()
		WindowCompat.setDecorFitsSystemWindows(window, false)
		AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO) // Forces light mode
		setContent {
			val context = LocalContext.current
			var tokenManager: TokenManager = koinInject()
			var coreRepository: CoreRepository = koinInject()
			var fetchedFcmToken by remember {
				mutableStateOf("")
			}
			val list = AppSignatureHashHelper(this).appSignatures
			Log.d(TAG, "App signature: $list")

			LaunchedEffect(fetchedFcmToken) {
				if (tokenManager.getFcmToken() != fetchedFcmToken){
					lifecycleScope.launch{
						coreRepository.updateFcmToken(
							fcmToken = fetchedFcmToken.toString(),
							userId = ""
						)
						
						tokenManager.saveFcmToken(fetchedFcmToken.toString())
					}
				}
			}
			Log.d(TAG, "onCreate: ${tokenManager.getAccessToken()}")
			tokenReceiver = object : BroadcastReceiver() {
				override fun onReceive(context: Context, intent: Intent) {
					if (intent.action == "NEW_TOKEN_ACTION") {
						val token = intent.getStringExtra("token")
						fetchedFcmToken = token.toString()
					}
				}
			}
			
			MarkhetBuyerClientTheme {
				Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
					RootNavigationGraph(
						navController = rememberNavController(),
						modifier = Modifier
					)
				}
			}
		}
	}
	
	override fun onResume() {
		super.onResume()
		// Check if there's an update in progress and resume it
		appUpdateManager.appUpdateInfo.addOnSuccessListener { info ->
			if (info.updateAvailability() == UpdateAvailability.DEVELOPER_TRIGGERED_UPDATE_IN_PROGRESS) {
				appUpdateManager.startUpdateFlowForResult(
					info,
					AppUpdateType.IMMEDIATE,
					this,
					123
				)
			}
		}
	}
	
	private fun checkForUpdates() {
		appUpdateManager.appUpdateInfo.addOnSuccessListener {info ->
			val isUpdateAvailable = info.updateAvailability() == UpdateAvailability.UPDATE_AVAILABLE
			val isUpdateAllowed = when(updateType){
				AppUpdateType.IMMEDIATE -> info.isImmediateUpdateAllowed
				AppUpdateType.FLEXIBLE -> info.isFlexibleUpdateAllowed
				else -> false
			}
			if (isUpdateAllowed && isUpdateAvailable) {
				appUpdateManager.startUpdateFlowForResult(
					info,
					updateType,
					this,
					123
				)
			}
		}
	}
	
	override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
		super.onActivityResult(requestCode, resultCode, data)
		if (resultCode == 123){
			if (resultCode != RESULT_OK){
				println("Something went wrong updating...")
			}
		}
	}
}

@RequiresApi(Build.VERSION_CODES.TIRAMISU)
@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
	MarkhetBuyerClientTheme {
		RootNavigationGraph(
			navController = rememberNavController(),
		)
	}
}