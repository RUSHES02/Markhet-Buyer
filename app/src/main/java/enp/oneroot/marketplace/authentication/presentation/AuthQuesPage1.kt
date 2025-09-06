package enp.oneroot.marketplace.authentication.presentation

import android.Manifest
import android.content.Context
import android.net.Uri
import android.os.Environment
import android.util.Log
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.core.content.FileProvider
import coil3.compose.rememberAsyncImagePainter
import coil3.request.CachePolicy
import coil3.request.ImageRequest
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.authentication.presentation.state.LocationListState
import enp.oneroot.marketplace.core.presentation.components.CustomButton
import enp.oneroot.marketplace.core.presentation.components.CustomDropDown
import enp.oneroot.marketplace.core.presentation.components.CustomTextField
import enp.oneroot.marketplace.ui.theme.greyPrimary1
import enp.oneroot.marketplace.ui.theme.greySecondary4
import enp.oneroot.marketplace.ui.theme.greyTertiary2
import enp.oneroot.marketplace.ui.theme.secondaryColor1
import kotlinx.coroutines.coroutineScope
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.text.contains

@Composable
fun AuthQuesPage1(
    saveQ1Details: (String, String, String, String, String, File?) -> Unit,
    modifier: Modifier = Modifier,
    getStates: () -> Unit,
    stateListState: LocationListState,
    getDistricts: (String) -> Unit,
    districtListState: LocationListState,
    getTaluks: (String, String) -> Unit,
    talukListState: LocationListState,
    getVillages: (String, String, String) -> Unit,
    villageListState: LocationListState,
    getPincode: (String, String, String, String) -> Unit,
    onLoadingChanged: (Boolean) -> Unit,
    changePage: (Int) -> Unit
){

    val context = LocalContext.current
    // State variable to track loading state and display loading indicator
//    var loadingIndicator by remember { mutableStateOf(false) }

    val focusRequester = remember { FocusRequester() }
    val scrollState = rememberScrollState()

    // State variables to track user input and errors
    var name by remember { mutableStateOf("") }
    var errorName by remember { mutableStateOf("") }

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
    var errorState by remember { mutableStateOf("") }

    var district by remember { mutableStateOf("") }
    val districtList = remember {mutableListOf<String>() }
    LaunchedEffect(districtListState.success)  {
        if (districtListState.success) {
            districtList.clear()
            districtList.addAll(districtListState.data)
            focusRequester.requestFocus()
            scrollState.animateScrollTo(scrollState.maxValue)
        }
    }
    LaunchedEffect(districtListState.loading)  {
        onLoadingChanged(districtListState.loading)
    }
    var errorDistrict by remember { mutableStateOf("") }

    var taluk by remember { mutableStateOf("") }
    val talukList = remember { mutableListOf<String>() }
    LaunchedEffect(talukListState.success)  {
        if (talukListState.success) {
            talukList.clear()
            talukList.addAll(talukListState.data)
            scrollState.animateScrollTo(scrollState.maxValue)
        }
    }
    LaunchedEffect(talukListState.loading)  {
        onLoadingChanged( talukListState.loading)
    }
    var errorTaluk by remember { mutableStateOf("") }

    var village by remember { mutableStateOf("") }
    val villageList = remember { mutableListOf<String>() }
    LaunchedEffect(villageListState.success)  {
        if (talukListState.success) {
            villageList.clear()
            villageList.addAll(villageListState.data)
            scrollState.animateScrollTo(scrollState.maxValue)
        }
    }
    LaunchedEffect(villageListState.loading)  {
        onLoadingChanged(villageListState.loading)
    }
    var errorVillage by remember { mutableStateOf("") }

    //image picker
    var imageUri by remember { mutableStateOf<Uri?>(null) }
    var imageFile by remember { mutableStateOf<File?>(null) }
    var showDialog by remember { mutableStateOf(false) }
    var tempCameraUri by remember { mutableStateOf<Uri?>(null) }

    // Function to create a temp file for camera
    fun createImageFile(context: Context): File {
        val timeStamp = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(Date())
        val storageDir = context.getExternalFilesDir(Environment.DIRECTORY_PICTURES)
        return File.createTempFile("JPEG_${timeStamp}_", ".jpg", storageDir)
    }

    // Camera launcher
    val cameraLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicture()
    ) { success ->
        if (success && tempCameraUri != null) {
            val uri = tempCameraUri!! // safe now
            context.contentResolver.notifyChange(uri, null)
            imageUri = uri
            imageFile = File(uri.path ?: "")
        }
    }

    val requestCameraPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            val photoFile = createImageFile(context)
            imageFile = photoFile
            val uri = FileProvider.getUriForFile(
                context,
                "${context.packageName}.provider",
                photoFile
            )
            tempCameraUri = uri
            cameraLauncher.launch(uri)
        }
    }

    // Gallery launcher
    val pickMedia = rememberLauncherForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        if (uri != null) {
            imageUri = uri
            // Convert gallery Uri to File
            val inputStream = context.contentResolver.openInputStream(uri)
            val tempFile = createImageFile(context)
            inputStream?.use { input ->
                tempFile.outputStream().use { output -> input.copyTo(output) }
            }
            imageFile = tempFile
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize(),
    ) {
        Column(
            modifier = Modifier
                .verticalScroll(scrollState),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Image(
                painter = rememberAsyncImagePainter(
                    model = ImageRequest.Builder(context)
                        .data(imageUri ?: R.drawable.ic_outline_me)
                        .diskCachePolicy(CachePolicy.DISABLED) // disable disk cache
                        .memoryCachePolicy(CachePolicy.DISABLED) // disable memory cache
                        .build()
                ),
                contentDescription = null,
                modifier = Modifier
                    .size(80.dp)
                    .clip(CircleShape)
                    .border(2.dp, greyTertiary2, CircleShape)
                    .background(greyTertiary2)
                    .clickable { showDialog = true },
                contentScale = ContentScale.Fit
            )

            if (showDialog) {
                AlertDialog(
                    onDismissRequest = { showDialog = false },
                    title = {
                        Text(
                            modifier = Modifier
                                .fillMaxWidth(),
                            text = stringResource(R.string.select_your_image_source),
                            color = greySecondary4,
                            style = MaterialTheme.typography.headlineSmall,
                            textAlign = TextAlign.Left
                        )
                    },
                    confirmButton = {},
                    text = {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            IconButton(
                                onClick = {
                                    showDialog = false
                                    requestCameraPermissionLauncher.launch(Manifest.permission.CAMERA)
                                },
                                modifier = Modifier
                                    .border(1.dp, secondaryColor1, CircleShape)
                            ) {
                                Icon(
                                    painter = rememberAsyncImagePainter(R.drawable.ic_camera),
                                    contentDescription = null,
                                    tint = secondaryColor1
                                )
                            }

                            IconButton(
                                onClick = {
                                    showDialog = false
                                    pickMedia.launch("image/*")
                                },
                                modifier = Modifier
                                    .border(1.dp, secondaryColor1, CircleShape)
                            ) {
                                Icon(
                                    painter = rememberAsyncImagePainter(R.drawable.ic_gallery),
                                    contentDescription = null,
                                    tint = secondaryColor1
                                )
                            }
                        }
                    }
                )
            }
            //Name input field
            CustomTextField(
                modifier = Modifier
                    .fillMaxWidth()
                    .focusRequester(focusRequester),
                value = name,
                onValueChange = { name = it },
                label = stringResource(R.string.name),
                placeholder = stringResource(R.string.ph_name),
                error = errorName
            )

            //Enable this field if the states list is filled
            if (stateListState.success) {
                CustomDropDown(
                    modifier = Modifier
                        .fillMaxWidth()
                        .focusRequester(focusRequester),
                    menuList = stateList,
                    onValueChange = {
                        state = it
                    },
                    label = stringResource(R.string.states),
                    error = errorState,
                    onSelectOpt = {
                        getDistricts(state)
                    }
                )
            }

            //Enable this field if the states list is filled
            if (districtListState.success) {
                LaunchedEffect(Unit) {
                    focusRequester.requestFocus()
                }
                CustomDropDown(
                    modifier = Modifier
                        .fillMaxWidth()
                        .focusRequester(focusRequester),
                    menuList = districtList,
                    onValueChange = {
                        district = it
                    },
                    label = stringResource(R.string.district),
                    error = errorDistrict,
                    onSelectOpt = {
                        getTaluks(state, district)
                    }
                )
            }

            //Enable this field if the states list is filled
            if (talukListState.success) {
                LaunchedEffect(Unit) {
                    focusRequester.requestFocus()
                }
                CustomDropDown(
                    modifier = Modifier
                        .fillMaxWidth()
                        .focusRequester(focusRequester),
                    menuList = talukList,
                    onValueChange = {
                        taluk = it
                    },
                    label = stringResource(R.string.taluk),
                    error = errorTaluk,
                    onSelectOpt = {
                        getVillages(state, district, taluk)
                    }
                )
            }

            if (villageListState.success) {
                CustomDropDown(
                    modifier = Modifier
                        .fillMaxWidth()
                        .focusRequester(focusRequester),
                    menuList = villageList,
                    onValueChange = {
                        village = it
                    },
                    label = stringResource(R.string.village),
                    error = errorVillage,
                    onSelectOpt = {
                        getPincode(state, district, taluk, village)
                    }
                )
            }

            //Register button
            CustomButton(
                modifier = Modifier
                    .fillMaxWidth(),
                text = stringResource(R.string.next),
                onClick = {
                    //check if all the field are entered correctly and invoke the onNextClick callback
                    errorName = if (name.isBlank()) context.getString(R.string.error_name) else ""
                    errorState = if (state.isBlank()) context.getString(R.string.error_state) else ""
                    errorDistrict = if (district.isBlank()) context.getString(R.string.error_district) else ""
                    errorTaluk = if (taluk.isBlank()) context.getString(R.string.error_taluk) else ""
                    errorVillage = if (village.isBlank()) context.getString(R.string.error_village) else ""

                    errorVillage = if (!villageListState.data.contains(village)) context.getString(R.string.error_invalid_input) else ""

                    Log.d("SignUpRequest", "screen: $name $state $district $taluk $village ")
                    if (errorName.isEmpty() && errorState.isEmpty() && errorDistrict.isEmpty() && errorTaluk.isEmpty() && errorVillage.isEmpty()) {
                        saveQ1Details(name, state, district, taluk, village, imageFile)
                        changePage(2)
                    }
                }
            )
        }
    }
}