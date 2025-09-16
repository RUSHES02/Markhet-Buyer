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
import enp.oneroot.marketplace.authentication.presentation.state.LocationState
import enp.oneroot.marketplace.core.presentation.components.CustomButton
import enp.oneroot.marketplace.core.presentation.components.CustomDropDown
import enp.oneroot.marketplace.core.presentation.components.CustomTextField
import enp.oneroot.marketplace.ui.theme.greySecondary4
import enp.oneroot.marketplace.ui.theme.greyTertiary2
import enp.oneroot.marketplace.ui.theme.secondaryColor1
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun AuthQuesPage1(
    saveQ1Details: (String, String, String, String, String, File?) -> Unit,
    modifier: Modifier = Modifier,
    locationState: LocationState,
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
    }

    var state by remember { mutableStateOf("") }
    var errorState by remember { mutableStateOf("") }

    var district by remember { mutableStateOf("") }
    var errorDistrict by remember { mutableStateOf("") }

    var taluk by remember { mutableStateOf("") }
    var errorTaluk by remember { mutableStateOf("") }

    var village by remember { mutableStateOf("") }
    var errorVillage by remember { mutableStateOf("") }

    LaunchedEffect(locationState.success) {
        if (locationState.success) {
            state = locationState.data?.state ?: ""
            district = locationState.data?.district ?: ""
            taluk = locationState.data?.taluk ?: ""
            village = locationState.data?.village ?: ""
            onLoadingChanged(false)
        }
    }

    LaunchedEffect(locationState.loading) {
        onLoadingChanged(locationState.loading)
    }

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

            CustomTextField(
                modifier = Modifier
                    .fillMaxWidth()
                    .focusRequester(focusRequester),
                value = state,
                onValueChange = { state = it },
                label = stringResource(R.string.states),
                placeholder = stringResource(R.string.states),
                error = errorState
            )

            CustomTextField(
                modifier = Modifier
                    .fillMaxWidth()
                    .focusRequester(focusRequester),
                value = district,
                onValueChange = { district = it },
                label = stringResource(R.string.district),
                placeholder = stringResource(R.string.district),
                error = errorDistrict
            )

            CustomTextField(
                modifier = Modifier
                    .fillMaxWidth()
                    .focusRequester(focusRequester),
                value = village,
                onValueChange = { village = it },
                label = stringResource(R.string.village),
                placeholder = stringResource(R.string.village),
                error = errorVillage
            )

            CustomTextField(
                modifier = Modifier
                    .fillMaxWidth()
                    .focusRequester(focusRequester),
                value = taluk,
                onValueChange = { taluk = it },
                label = stringResource(R.string.taluk),
                placeholder = stringResource(R.string.taluk),
                error = errorTaluk
            )

            //Register button
            CustomButton(
                modifier = Modifier
                    .fillMaxWidth(),
                text = stringResource(R.string.next),
                onClick = {
                    //check if all the field are entered correctly and invoke the onNextClick callback
                    errorName = if (name.isBlank()) context.getString(R.string.error_name) else ""


                    Log.d("SignUpRequest", "screen: $name")
                    if (errorName.isEmpty()) {
                        saveQ1Details(name, state, district, taluk, village, imageFile)
                        changePage(2)
                    }
                }
            )
        }
    }
}