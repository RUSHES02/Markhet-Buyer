package enp.oneroot.marketplace.authentication.presentation

import android.Manifest
import android.app.Activity
import android.content.Context
import android.content.IntentSender
import android.content.pm.PackageManager
import android.location.LocationManager
import android.net.Uri
import android.os.Environment
import android.util.Log
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.IntentSenderRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContent
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.rememberMultiplePermissionsState
import com.google.android.gms.common.api.ResolvableApiException
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.LocationSettingsRequest
import com.google.android.gms.location.Priority
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.model.LatLng
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.authentication.presentation.state.AuthenticationState
import enp.oneroot.marketplace.authentication.presentation.state.LocationState
import enp.oneroot.marketplace.core.domain.CropTypes
import enp.oneroot.marketplace.core.presentation.components.LoadingOverlay
import enp.oneroot.marketplace.home.domain.modal.Coordinates
import enp.oneroot.marketplace.ui.theme.greyPrimary1
import enp.oneroot.marketplace.ui.theme.greySecondary1
import enp.oneroot.marketplace.ui.theme.greySecondary4
import enp.oneroot.marketplace.ui.theme.greyTertiary1
import enp.oneroot.marketplace.ui.theme.secondaryColor1
import enp.oneroot.marketplace.ui.theme.surfaceColor
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date

/**
 * @author Abhijaan Ganguly
 * This screen collects buyer details during registration.
 * @param saveQ1Details Function invoked when the user proceeds to the next step.
 * @param onSuccess Function invoked upon successful authentication.
 * @param authState Current authentication state.
 * @param getPincodeInfo Function to fetch village list based on pincode.
 * @param villageList List of villages retrieved from the provided pincode.
 * `AuthDetailsScreen` is a composable function that presents a screen for collecting
 * user details during the registration process. It allows users to input their
 * name, pincode, select a village from a list, and choose a crop of interest.
 * The screen handles validation of user input and provides feedback to the user.
 * It also manages the loading state and navigation upon successful authentication.
 *
 * @param saveQ1Details A callback function invoked when the user clicks the "Register"
 *   button and all input fields are validated. It provides the entered name, pincode,
 *   selected crop, and village as parameters.
 * @param onSuccess A callback function invoked when the authentication state changes to
 *   success, indicating that the user has been successfully authenticated.
 * @param authState The current state of the authentication process, including loading
 *   and success states.
 * @param getPincodeInfo A function to fetch a list of villages based on the entered
 *   pincode. It takes the pincode as a parameter.
 * @param villageList A list of `PincodeInfo` objects representing the villages
 *   retrieved for the entered pincode. Defaults to an empty list.
 */
@OptIn(ExperimentalLayoutApi::class, ExperimentalPermissionsApi::class)
@Composable
fun AuthDetailsScreen(
    saveQ1Details: (String, String, String, String, String, File?) -> Unit,
    onRegister: (List<CropTypes>) -> Unit,
    onSuccess: () -> Unit,
    authState: AuthenticationState,
    locationState: LocationState,
    getLocations: (cords: Coordinates) -> Unit,
) {
	val context = LocalContext.current
	// State variable to track loading state and display loading indicator
	var loadingIndicator by remember { mutableStateOf(false) }

	//Effect to handle navigation based on authentication state
	LaunchedEffect(authState) {
		//if the user is successfully authenticated, navigate to the next screen
		if (authState.success) {
			loadingIndicator = false
			onSuccess()
		}else{
			loadingIndicator = false
		}
	}
	//Set the loader if the network call has not returned anything
	LaunchedEffect(authState.loading) {
		loadingIndicator = authState.loading
	}

	//page number counter
	var pageCount by remember { mutableIntStateOf(1) }

    val fusedLocationClient = remember { LocationServices.getFusedLocationProviderClient(context) }

    // Permissions state
    val permissions = rememberMultiplePermissionsState(
        listOf(
            Manifest.permission.ACCESS_FINE_LOCATION,
            Manifest.permission.ACCESS_COARSE_LOCATION
        )
    )

    LaunchedEffect(permissions.allPermissionsGranted) {
        if (permissions.allPermissionsGranted) {
            try {
                // ✅ Double-check before calling
                if (ActivityCompat.checkSelfPermission(
                        context,
                        Manifest.permission.ACCESS_FINE_LOCATION
                    ) == PackageManager.PERMISSION_GRANTED ||
                    ActivityCompat.checkSelfPermission(
                        context,
                        Manifest.permission.ACCESS_COARSE_LOCATION
                    ) == PackageManager.PERMISSION_GRANTED
                ) {
                    fusedLocationClient.lastLocation
                        .addOnSuccessListener { location ->
                            location?.let {
                                val latLng = LatLng(it.latitude, it.longitude)
                                getLocations(
                                    Coordinates(
                                        it.latitude,
                                        it.longitude
                                    )
                                ) // ✅ safe call
                            }
                        }
                        .addOnFailureListener { e ->
                            Log.e("LocationError", "Failed: ${e.message}")
                        }
                }
            } catch (e: SecurityException) {
                Log.e("LocationError", "SecurityException: ${e.message}")
            }
        } else {
            permissions.launchMultiplePermissionRequest()
        }
    }

	//UI Layout
	Box(
		modifier = Modifier
			.fillMaxSize()
			.background(surfaceColor)
			.padding(horizontal = 16.dp)
			.statusBarsPadding()
			.windowInsetsPadding(WindowInsets.safeContent),
	) {
		Column(
			modifier = Modifier,
			horizontalAlignment = Alignment.CenterHorizontally,
			verticalArrangement = Arrangement.spacedBy(16.dp)
		) {
			//Header text
			Text(
				modifier = Modifier
					.fillMaxWidth(),
				text = stringResource(R.string.auth_details_heading),
				style = MaterialTheme.typography.headlineMedium,
				color = greyPrimary1,
				textAlign = TextAlign.Left
			)

			//Subheading text
			Text(
				modifier = Modifier
					.fillMaxWidth(),
				text = stringResource(R.string.auth_details_subheading),
				color = greySecondary4,
				style = MaterialTheme.typography.headlineSmall,
				textAlign = TextAlign.Left
			)

			Column(
				verticalArrangement = Arrangement.spacedBy(4.dp),
				horizontalAlignment = Alignment.Start
			) {
				Text(
					text = stringResource(R.string.page_of_2, pageCount),
					style = MaterialTheme.typography.bodySmall,
					color = greySecondary1
				)
				Row(
					modifier = Modifier
						.fillMaxWidth(),
					horizontalArrangement = Arrangement.spacedBy(8.dp),
				) {
					Box(
						modifier = Modifier
							.clip(RoundedCornerShape(50f))
							.background(if (pageCount >= 1) secondaryColor1 else greyTertiary1)
							.height(8.dp)
							.weight(1f)
					)
					Box(
						modifier = Modifier
							.clip(RoundedCornerShape(50f))
							.background(if (pageCount >= 2) secondaryColor1 else greyTertiary1)
							.height(8.dp)
							.weight(1f)
					)
				}
			}

			if (pageCount == 1){
				AuthQuesPage1(
					modifier = Modifier
						.fillMaxSize(),

					onLoadingChanged = { loadingIndicator = it },
					changePage = { pageCount = it },
                    locationState = locationState,
					saveQ1Details = { name, state, district, taluk, village, image ->
						saveQ1Details(name, state, district, taluk, village, image)
					}
				)
			}else if (pageCount == 2) {
				AuthQuesPage2(
                    modifier = Modifier,
                    onSubmit = { crops ->
						onRegister(crops)
					}
                )
			}
		}

		//Loading indicator overlay
		LoadingOverlay(isLoading = loadingIndicator)
	}

}

// Create a file URI for storing the camera image
fun createImageUri(context: Context): Uri {
	val timeStamp: String = SimpleDateFormat("yyyyMMdd_HHmmss").format(Date())
	val storageDir: File? = context.getExternalFilesDir(Environment.DIRECTORY_PICTURES)
	val file = File.createTempFile("JPEG_${timeStamp}_", ".jpg", storageDir)
	return FileProvider.getUriForFile(
		context,
		"${context.packageName}.provider",
		file
	)
}

@Preview
@Composable
private fun AuthDetailsScreenPreview() {
}