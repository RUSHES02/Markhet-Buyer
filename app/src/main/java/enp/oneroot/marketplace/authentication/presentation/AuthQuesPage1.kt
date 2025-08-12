package enp.oneroot.marketplace.authentication.presentation

import android.Manifest
import android.net.Uri
import android.util.Log
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContent
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil3.compose.rememberAsyncImagePainter
import coil3.toCoilUri
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.authentication.presentation.components.CropTile
import enp.oneroot.marketplace.authentication.presentation.state.LocationListState
import enp.oneroot.marketplace.core.presentation.components.CustomButton
import enp.oneroot.marketplace.core.presentation.components.CustomDropDown
import enp.oneroot.marketplace.core.presentation.components.CustomTextField
import enp.oneroot.marketplace.core.presentation.components.LoadingOverlay
import enp.oneroot.marketplace.ui.theme.greyPrimary1
import enp.oneroot.marketplace.ui.theme.greySecondary1
import enp.oneroot.marketplace.ui.theme.greySecondary4
import enp.oneroot.marketplace.ui.theme.greyTertiary1
import enp.oneroot.marketplace.ui.theme.greyTertiary2
import enp.oneroot.marketplace.ui.theme.secondaryColor1
import enp.oneroot.marketplace.ui.theme.surfaceColor

@Composable
fun AuthQuesPage1(
    modifier: Modifier = Modifier,
    getStates: () -> Unit,
    stateListState: LocationListState,
    getDistricts: (String) -> Unit,
    districtListState: LocationListState,
    getTaluks: (String, String) -> Unit,
    talukListState: LocationListState,
    getVillages: (String, String, String) -> Unit,
    villageListState: LocationListState,
    onLoadingChanged: (Boolean) -> Unit,
    changePage: (Int) -> Unit
){

    val context = LocalContext.current
    // State variable to track loading state and display loading indicator
//    var loadingIndicator by remember { mutableStateOf(false) }

    // State variables to track user input and errors
    var name by remember { mutableStateOf("") }
    var errorName by remember { mutableStateOf("") }

    var errorVillage by remember { mutableStateOf("") }
//    //List of supported crops
//    var cropList = listOf(
//        "Tender Coconut",
//        "Turmeric",
//        "Banana",
//        "Dry Coconut"
//    )
//    //State variable to track selected crop
//    var selectedCrop by remember {
//        mutableStateOf(
//            cropList.first()
//        )
//    }
//    var errorCrops by remember {
//        mutableStateOf("")
//    }
//    //State variable to track selected crop index
//    var selectCropIndex by remember {
//        mutableIntStateOf(-1)
//    }

    //location list states
    LaunchedEffect(Unit) {
        getStates()
    }

    var state by remember { mutableStateOf("") }
    val stateList = remember { mutableListOf<String>() }
    LaunchedEffect(stateListState.success)  {
        if (stateListState.success) {
            stateList.clear()
            stateList.addAll(stateListState.data)
        }
    }
    LaunchedEffect(stateListState.loading)  {
        onLoadingChanged(stateListState.loading)
    }

    var district by remember { mutableStateOf("") }
    val districtList = remember {mutableListOf<String>() }
    LaunchedEffect(districtListState.success)  {
        if (districtListState.success) {
            districtList.clear()
            districtList.addAll(districtListState.data)
        }
    }
    LaunchedEffect(districtListState.loading)  {
        onLoadingChanged(districtListState.loading)
    }

    var taluk by remember { mutableStateOf("") }
    val talukList = remember { mutableListOf<String>() }
    LaunchedEffect(talukListState.success)  {
        if (talukListState.success) {
            talukList.clear()
            talukList.addAll(talukListState.data)
        }
    }
    LaunchedEffect(talukListState.loading)  {
        onLoadingChanged( talukListState.loading)
    }

    var village by remember { mutableStateOf("") }
    val villageList = remember { mutableListOf<String>() }
    LaunchedEffect(villageListState.success)  {
        if (talukListState.success) {
            villageList.clear()
            villageList.addAll(villageListState.data)
        }
    }
    LaunchedEffect(villageListState.loading)  {
        onLoadingChanged(villageListState.loading)
    }

    //image picker
    var imageUri by remember { mutableStateOf<Uri?>(null) }
    var showDialog by remember { mutableStateOf(false) }
    var tempCameraUri by remember { mutableStateOf<Uri?>(null) }

    // Registers a photo picker activity launcher in single-select mode.
    val pickMedia = rememberLauncherForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri ->
        // Callback is invoked after the user selects a media item or closes the
        // photo picker.
        if (uri != null) {
            Log.d("PhotoPicker", "Selected URI: $uri")
        } else {
            Log.d("PhotoPicker", "No media selected")
        }
    }
    // Launch the photo picker and let the user choose only images.
    // Camera launcher
    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture()
    ) { success ->
        if (success) imageUri = tempCameraUri
    }

    // Camera permission (needed for API < 33)
    val requestCameraPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            tempCameraUri = createImageUri(context)
            cameraLauncher.launch(tempCameraUri!!)
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize(),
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

            Image(
                painter = rememberAsyncImagePainter(
                    model = imageUri?.toCoilUri() ?: R.drawable.ic_outline_me),
                contentDescription = null,
                modifier = Modifier
                    .size(150.dp)
                    .clip(CircleShape)
                    .border(2.dp, greyTertiary1, CircleShape)
                    .clickable { showDialog = true },
                contentScale = ContentScale.Fit
            )

            // Dialog for camera/gallery choice
            if (showDialog) {
                AlertDialog(
                    onDismissRequest = { showDialog = false },
                    title = { Text("Select Image Source") },
                    confirmButton = {},
                    text = {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceEvenly,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Image(
                                painter = rememberAsyncImagePainter(R.drawable.ic_camera),
                                contentDescription = null,
                                modifier = Modifier
                                    .size(40.dp)
                                    .clickable {
                                        showDialog = false
                                        requestCameraPermissionLauncher.launch(Manifest.permission.CAMERA)
                                    }
                            )

                            Image(
                                painter = rememberAsyncImagePainter(R.drawable.ic_gallery),
                                contentDescription = null,
                                modifier = Modifier
                                    .size(40.dp)
                                    .clickable {
                                        showDialog = false
                                        pickMedia.launch(
                                            PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                                        )

                                    }
                            )
                        }
                    }
                )
            }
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

            //Enable this field if the states list is filled
            if (stateListState.success) {
                CustomDropDown(
                    menuList = stateList,
                    onValueChange = {
                        state = it
                    },
                    label = stringResource(R.string.states),
                    error = errorVillage,
                    onSelectOpt = {
                        getDistricts(state)
                    }
                )
            }

            //Enable this field if the states list is filled
            if (districtList.isNotEmpty()) {
                CustomDropDown(
                    menuList = districtList,
                    onValueChange = {
                        district = it
                    },
                    label = stringResource(R.string.district),
                    error = errorVillage,
                    onSelectOpt = {
                        getTaluks(state, district)
                    }
                )
            }

            //Enable this field if the states list is filled
            if (talukList.isNotEmpty()) {
                CustomDropDown(
                    menuList = talukList,
                    onValueChange = {
                        taluk = it
                    },
                    label = stringResource(R.string.taluk),
                    error = errorVillage,
                    onSelectOpt = {
                        getVillages(state, district, taluk)
                    }
                )
            }

            if (villageList.isNotEmpty()) {
                CustomDropDown(
                    menuList = villageList,
                    onValueChange = {
                        village = it
                    },
                    label = stringResource(R.string.village),
                    error = errorVillage,
                    onSelectOpt = {

                    }
                )
            }

//            // Crop selection tiles
//            FlowRow(
//                modifier = Modifier
//                    .fillMaxWidth(),
//                horizontalArrangement = Arrangement.SpaceAround,
//                verticalArrangement = Arrangement.spacedBy(20.dp)
//            ) {
//                cropList.forEachIndexed { i, crop ->
//                    CropTile(
//                        onClick = {
//                            selectedCrop = crop
//                            selectCropIndex = i
//                        },
//                        isSelected = i == selectCropIndex,
//                        name = crop,
//                    )
//                }
//            }
//
//            Spacer(modifier = Modifier.weight(1f))

            //Register button
            CustomButton(
                modifier = Modifier
                    .fillMaxWidth(),
                text = stringResource(R.string.next),
                onClick = {
                    //check if all the field are entered correctly and invoke the onNextClick callback
                    errorName = if (name.isBlank()) context.getString(R.string.error_name) else ""
                    changePage(2)
                }
            )
        }


    }
}