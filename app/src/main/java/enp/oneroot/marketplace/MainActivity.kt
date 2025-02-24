package enp.oneroot.marketplace

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentSender
import android.os.Build
import android.os.Bundle
import android.util.Log
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import androidx.lifecycle.lifecycleScope
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.google.android.gms.common.ConnectionResult
import com.google.android.gms.common.GoogleApiAvailability
import com.google.android.play.core.appupdate.AppUpdateInfo
import com.google.android.play.core.appupdate.AppUpdateManager
import com.google.android.play.core.appupdate.AppUpdateManagerFactory
import com.google.android.play.core.appupdate.AppUpdateOptions
import com.google.android.play.core.install.model.AppUpdateType
import com.google.android.play.core.install.model.UpdateAvailability
import com.google.android.play.core.ktx.isFlexibleUpdateAllowed
import com.google.android.play.core.ktx.isImmediateUpdateAllowed
import enp.oneroot.marketplace.authentication.presentation.utils.AppSignatureHashHelper
import enp.oneroot.marketplace.authentication.presentation.utils.getAppSignature
import enp.oneroot.marketplace.core.data.fcm.createNotificationChannel
import enp.oneroot.marketplace.core.data.local.TokenManager
import enp.oneroot.marketplace.core.domain.CoreRepository
import enp.oneroot.marketplace.core.presentation.navigation.RootNavigationGraph
import enp.oneroot.marketplace.core.presentation.utils.ChatHelper
import enp.oneroot.marketplace.ui.theme.MarkhetBuyerClientTheme
import enp.oneroot.marketplace.ui.theme.dangerColor
import enp.oneroot.marketplace.ui.theme.surfaceColor
import kotlinx.coroutines.launch
import org.koin.compose.koinInject

class MainActivity : AppCompatActivity() {
	private lateinit var tokenReceiver: BroadcastReceiver
	private lateinit var appUpdateManager: AppUpdateManager
	private val updateType = AppUpdateType.IMMEDIATE
	private lateinit var navController: NavHostController
	
	@RequiresApi(Build.VERSION_CODES.TIRAMISU)
	override fun onCreate(savedInstanceState: Bundle?) {
		super.onCreate(savedInstanceState)
		appUpdateManager = AppUpdateManagerFactory.create(applicationContext)
		checkForUpdates()
		createNotificationChannel()
		enableEdgeToEdge()
		WindowCompat.setDecorFitsSystemWindows(window, false)
		AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO) // Forces light mode
		setContent {
			var tokenManager: TokenManager = koinInject()
			var coreRepository: CoreRepository = koinInject()
			var fetchedFcmToken by remember {
				mutableStateOf("")
			}
			val list = AppSignatureHashHelper(this).appSignatures
			val sig = getAppSignature(this)
			Log.d("MainActivity", "onCreate: $sig")
			Log.d("MainActivity", "DeviceId: ${ChatHelper.getAndroidId(this)}")
			Log.d("MainActivity", "FCM Token: ${tokenManager.getFcmToken()}")
			
			Log.d("MainActivity", "onCreate called")
			Log.d("MainActivity", "onCreate intent: $intent")
			Log.d("MainActivity", "onCreate intent action: ${intent.action}")
			Log.d("MainActivity", "onCreate intent data: ${intent.data}")
			Log.d("MainActivity", "onCreate intent flags: ${intent.flags}")
			
			val apiAvailability = GoogleApiAvailability.getInstance()
			val status = apiAvailability.isGooglePlayServicesAvailable(applicationContext)
			if (status != ConnectionResult.SUCCESS) {
				if (apiAvailability.isUserResolvableError(status)) {
					Log.e("MyApp", "Google Play Services has an issue, showing dialog...") // ✅ Add log before dialog
					
					apiAvailability.getErrorDialog(this, status, 2404)?.show()
				} else {
					Log.e("MyApp", "Google Play Services is unavailable and cannot be fixed!")
				}
			} else {
				Log.d("MyApp", "Google Play Services is working fine!")
			}
			
			LaunchedEffect(fetchedFcmToken) {
				if (fetchedFcmToken.isNotEmpty()) {
					if (tokenManager.getFcmToken() != fetchedFcmToken) {
						lifecycleScope.launch {
							coreRepository.updateFcmToken(
								fcmToken = fetchedFcmToken.toString(),
								userId = ""
							)
							tokenManager.saveFcmToken(fetchedFcmToken.toString())
						}
					}
				}
			}
			tokenReceiver = object : BroadcastReceiver() {
				override fun onReceive(context: Context, intent: Intent) {
					if (intent.action == "NEW_TOKEN_ACTION") {
						val token = intent.getStringExtra("token")
						fetchedFcmToken = token.toString()
					}
				}
			}
			
			MarkhetBuyerClientTheme {
				Scaffold(
					modifier = Modifier.fillMaxSize()
				) { innerPadding ->
					navController = rememberNavController()
//					handleIntent(intent)
					LaunchedEffect(navController) {
						navController.currentBackStackEntryFlow.collect { backStackEntry ->
							Log.d("BackStack", "Current: ${backStackEntry.destination.route}")
						}
					}
					LaunchedEffect(Unit) {
						val intentData = intent?.data?.toString()
						Log.d("DeepLink", "Intent Data: $intentData")

						intentData?.let { deepLink ->
							val extractedId = deepLink.substringAfterLast("/")  // Extracts crop_id
							Log.d("DeepLink", "Extracted ID: $extractedId")

							if (extractedId.isNotEmpty()) {
								Log.d("Home", "DeepLinking: $extractedId")
							}
						}
					}
					Box {
						RootNavigationGraph(
							navController = navController,
							modifier = Modifier
						)
						
						if (BuildConfig.IS_DEBUG_BUILD) {
							Box(
								modifier = Modifier
									.size(40.dp)
									.clip(CircleShape)
									.background(dangerColor)
									.align(Alignment.Center),
							) {
								Text(
									modifier = Modifier
										.align(Alignment.Center),
									text = "TEST",
									style = MaterialTheme.typography.labelMedium,
									color = surfaceColor
								)
							}
							Log.d("Debug", "onCreate: true")
						}
					}
				}
			}
		}
	}
	
	override fun onResume() {
		super.onResume()
		// Check if there's an update in progress and resume it
		appUpdateManager.appUpdateInfo.addOnSuccessListener { info ->
			if (info.updateAvailability() == UpdateAvailability.DEVELOPER_TRIGGERED_UPDATE_IN_PROGRESS) {
				startUpdateFlow(info)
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
				startUpdateFlow(info)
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
	
	private fun startUpdateFlow(info: AppUpdateInfo) {
		val appUpdateOptions = when (updateType) {
			AppUpdateType.IMMEDIATE -> AppUpdateOptions.newBuilder(AppUpdateType.IMMEDIATE).build()
			AppUpdateType.FLEXIBLE -> AppUpdateOptions.newBuilder(AppUpdateType.FLEXIBLE).build()
			else -> throw IllegalArgumentException("Invalid update type")
		}
		
		try {
			appUpdateManager.startUpdateFlowForResult(
				info,
				this,
				appUpdateOptions,
				123
			)
		} catch (e: IntentSender.SendIntentException) {
			Log.e("MainActivity", "Failed to start update flow", e)
		}
	}
	
//	override fun onNewIntent(intent: Intent) {
//		super.onNewIntent(intent)
//		Log.d("MainActivity", "DeepLink || onNewIntent: ${intent.data}")
//		setIntent(intent)
//		handleIntent(intent)
//	}
//
//	private fun handleIntent(intent: Intent?) {
//		val intentData = intent?.data?.toString()
//		Log.d("MainActivity", "DeepLink || Intent Data: ${intent?.data}")
//
//		intentData?.let { deepLink ->
//			val extractedId = deepLink.substringAfterLast("/")  // Extracts crop_id
//			Log.d("MainActivity", "DeepLink || Extracted ID: $extractedId")
//
//			if (extractedId.isNotEmpty()) {
//				Log.d("MainActivity", "DeepLink || : $extractedId")
//			}
//		}
//		if (intentData != null) {
//			navController.handleDeepLink(intent)
//		}
//	}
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