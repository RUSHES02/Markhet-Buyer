package enp.oneroot.marketplace.authentication.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.authentication.domain.modal.PincodeInfo
import enp.oneroot.marketplace.authentication.presentation.components.CropTile
import enp.oneroot.marketplace.authentication.presentation.state.AuthenticationState
import enp.oneroot.marketplace.core.presentation.components.CustomButton
import enp.oneroot.marketplace.core.presentation.components.CustomDropDown
import enp.oneroot.marketplace.core.presentation.components.CustomTextField
import enp.oneroot.marketplace.core.presentation.components.LoadingOverlay
import enp.oneroot.marketplace.ui.theme.greyPrimary1
import enp.oneroot.marketplace.ui.theme.greySecondary4
import enp.oneroot.marketplace.ui.theme.surfaceColor

/**
 * @author Abhijaan Ganguly
 * This screen collects buyer details during registration.
 * @param onNextClick Function invoked when the user proceeds to the next step.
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
 * @param onNextClick A callback function invoked when the user clicks the "Register"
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
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AuthDetailsScreen(
	onNextClick: (String, String, String, String) -> Unit,
	onSuccess: () -> Unit,
	authState: AuthenticationState,
	getPincodeInfo: (String) -> Unit,
	villageList: List<PincodeInfo> = emptyList(),
) {
	val context = LocalContext.current
	// State variable to track loading state and display loading indicator
	var loadingIndicator by remember { mutableStateOf(false) }
	// State variables to track user input and errors
	var name by remember { mutableStateOf("") }
	var errorName by remember { mutableStateOf("") }
	var pincode by remember { mutableStateOf("") }
	var errorPincode by remember { mutableStateOf("") }
	var village by remember { mutableStateOf("") }
	var errorVillage by remember { mutableStateOf("") }
	//List of supported crops
	var cropList = listOf(
		"Tender Coconut",
		"Turmeric",
		"Banana",
		"Dry Coconut"
	)
	//State variable to track selected crop
	var selectedCrop by remember {
		mutableStateOf(
			cropList.first()
		)
	}
	var errorCrops by remember {
		mutableStateOf("")
	}
	//State variable to track selected crop index
	var selectCropIndex by remember {
		mutableIntStateOf(-1)
	}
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
	//Fetch village list based on the provided pincode
	LaunchedEffect(pincode) {
		if (pincode.length == 6) {
			getPincodeInfo(pincode)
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
			modifier = Modifier
				.verticalScroll(rememberScrollState()),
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
			
			//Name input field
			CustomTextField(
				modifier = Modifier
					.fillMaxWidth(),
				value = name,
				onValueChange = { name = it },
				label = stringResource(R.string.name),
				placeholder = stringResource(R.string.ph_name),
				error = errorName
			)
			
			//Pincode input field
			CustomTextField(
				modifier = Modifier
					.fillMaxWidth(),
				value = pincode,
				onValueChange = {
					if (it.length <= 6)
						pincode = it
				},
				label = stringResource(R.string.pin_code),
				placeholder = stringResource(R.string.ph_pincode),
				error = errorPincode,
				keyboardOptions = KeyboardOptions.Default.copy(
					keyboardType = KeyboardType.Number
				),
			)
			
			//Village input field
			//Enable this field if the pincode is entered correctly
			if (villageList.isNotEmpty()) {
				CustomDropDown(
					menuList = villageList.map { it.village.toString() },
					onValueChange = {
						village = it
					},
					label = stringResource(R.string.village),
					error = errorVillage
				)
			}
			
			// Crop selection tiles
			FlowRow(
				modifier = Modifier
					.fillMaxWidth(),
				horizontalArrangement = Arrangement.SpaceAround,
				verticalArrangement = Arrangement.spacedBy(20.dp)
			) {
				cropList.forEachIndexed { i, crop ->
					CropTile(
						onClick = {
							selectedCrop = crop
							selectCropIndex = i
						},
						isSelected = i == selectCropIndex,
						name = crop,
					)
				}
			}
			
			Spacer(modifier = Modifier.weight(1f))
		}
		
		//Register button
		CustomButton(
			modifier = Modifier
				.fillMaxWidth()
				.align(Alignment.BottomCenter),
			text = stringResource(R.string.register),
			onClick = {
				//check if all the field are entered correctly and invoke the onNextClick callback
				errorName = if (name.isBlank()) context.getString(R.string.error_name) else ""
				errorPincode = if (pincode.length < 6) context.getString(R.string.error_pincode) else  ""
				errorVillage = if (village.isEmpty()) context.getString(R.string.error_village) else ""
				errorVillage = if (selectCropIndex < 0) context.getString(R.string.error_crop) else ""
				if (errorName.isEmpty() && errorPincode.isEmpty() && errorVillage.isEmpty() && errorCrops.isEmpty()) {
					onNextClick(name, pincode, selectedCrop, village)
				}
			}
		)
		//Loading indicator overlay
		LoadingOverlay(isLoading = loadingIndicator)
	}
}

@Preview
@Composable
private fun AuthDetailsScreenPreview() {
	AuthDetailsScreen(
		onNextClick = { a, b, c, d -> },
		onSuccess = { },
		authState = AuthenticationState(),
		getPincodeInfo = {  },
		villageList = emptyList(),
	)
}