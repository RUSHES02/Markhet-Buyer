package enp.oneroot.marketplace

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.pm.verify.domain.DomainVerificationManager
import android.content.pm.verify.domain.DomainVerificationUserState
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import androidx.lifecycle.lifecycleScope
import androidx.navigation.compose.rememberNavController
import com.google.android.play.core.appupdate.AppUpdateManager
import com.google.android.play.core.appupdate.AppUpdateManagerFactory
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
import enp.oneroot.marketplace.ui.theme.MarkhetBuyerClientTheme
import enp.oneroot.marketplace.ui.theme.dangerColor
import enp.oneroot.marketplace.ui.theme.surfaceColor
import kotlinx.coroutines.launch
import org.koin.androidx.scope.activityScope
import org.koin.compose.koinInject

class MainActivity : AppCompatActivity() {
	private lateinit var tokenReceiver: BroadcastReceiver
	private lateinit var appUpdateManager: AppUpdateManager
	private val updateType = AppUpdateType.IMMEDIATE
	
	@RequiresApi(Build.VERSION_CODES.TIRAMISU)
	override fun onCreate(savedInstanceState: Bundle?) {
		super.onCreate(savedInstanceState)
		appUpdateManager = AppUpdateManagerFactory.create(applicationContext)
		checkForUpdates()
		createNotificationChannel()
		enableEdgeToEdge()
		WindowCompat.setDecorFitsSystemWindows(window, false)
		AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO) // Forces light mode
		
		val context: Context = this
		val manager = context.getSystemService(DomainVerificationManager::class.java)
		val userState = manager.getDomainVerificationUserState(context.packageName)

		// Domains that have passed Android App Links verification.
		val verifiedDomains = userState?.hostToStateMap
			?.filterValues { it == DomainVerificationUserState.DOMAIN_STATE_VERIFIED }

		// Domains that haven't passed Android App Links verification but that the user
		// has associated with an app.
		val selectedDomains = userState?.hostToStateMap
			?.filterValues { it == DomainVerificationUserState.DOMAIN_STATE_SELECTED }

		// All other domains.
		val unapprovedDomains = userState?.hostToStateMap
			?.filterValues { it == DomainVerificationUserState.DOMAIN_STATE_NONE }
		Log.d("DeepLinks", "${verifiedDomains} || ${selectedDomains} || ${unapprovedDomains}")
		setContent {
			var tokenManager: TokenManager = koinInject()
			var coreRepository: CoreRepository = koinInject()
			var fetchedFcmToken by remember {
				mutableStateOf("")
			}
			val list = AppSignatureHashHelper(this).appSignatures
			val sig = getAppSignature(this)
			Log.d("MainActivity", "onCreate: $sig")
			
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
					Box {
						RootNavigationGraph(
							navController = rememberNavController(),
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