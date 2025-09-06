package enp.oneroot.marketplace.authentication.presentation

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.authentication.presentation.components.CropTile
import enp.oneroot.marketplace.core.domain.CropTypes
import enp.oneroot.marketplace.core.presentation.components.CustomButton
import enp.oneroot.marketplace.core.presentation.components.CustomTextField
import enp.oneroot.marketplace.ui.theme.dangerColor

@Composable
fun AuthQuesPage2(
    modifier: Modifier = Modifier,
    onSubmit: (List<CropTypes>) -> Unit,
){

    val context = LocalContext.current

    //List of supported crops
    val cropList = listOf(
        CropTypes.TENDER_COCONUT,
        CropTypes.DRY_COCONUT,
        CropTypes.BANANA,
        CropTypes.TURMERIC,
        CropTypes.MAIZE,
        CropTypes.SUNFLOWER
    )
    //State variable to track selected crop
    var selectedCrops = remember {
        mutableStateListOf<CropTypes>()
    }
    var buttonDisabled by remember(selectedCrops) {
        mutableStateOf(selectedCrops.isEmpty())
    }
    LaunchedEffect(selectedCrops) {
        buttonDisabled = selectedCrops.isEmpty()
        Log.d("selectedCrops", "effect $buttonDisabled || ${selectedCrops.isEmpty()}")
    }
    var errorCrops by remember {
        mutableStateOf("")
    }

    var searchText by remember {
        mutableStateOf("")
    }

    Box(
        modifier = modifier
            .fillMaxSize(),
    ) {
        Column(
            modifier = Modifier
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
//            CustomTextField(
//                modifier = Modifier
//                    .fillMaxWidth(),
//                label = "",
//                placeholder = "Search Crop",
//                value = searchText,
//                onValueChange = {
//                    searchText = it
//                },
//                leadingIcon = R.drawable.ic_search,
//            )
            // Crop selection tiles
            FlowRow(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                cropList.forEachIndexed { i, crop ->
                    CropTile(
                        onClick = { selected ->
                            if (selected) selectedCrops.add(crop)
                            else selectedCrops.remove(crop)
                            buttonDisabled = selectedCrops.isEmpty()
                            Log.d("selectedCrops", "$buttonDisabled || ${selectedCrops.isEmpty()}")
                        },
                        selected = selectedCrops.contains(crop),
                        cropType = crop,
                    )
                }
            }
            // error text
            if (errorCrops.isNotEmpty()) {
                Text(
                    modifier = Modifier
                        .wrapContentHeight()
                        .padding(),
                    text = errorCrops,
                    style = MaterialTheme.typography.bodySmall,
                    color = dangerColor
                )
            }

            Spacer(modifier = Modifier.weight(1f))
            //Register button
            CustomButton(
                modifier = Modifier
                    .fillMaxWidth(),
                text = stringResource(R.string.submit),
                onClick = {
                    errorCrops = if (selectedCrops.isEmpty()) context.getString(R.string.error_crops) else ""
                    if (errorCrops.isEmpty()) {
                        onSubmit(selectedCrops)
                        Log.d("selectedCrops", buttonDisabled.toString())
                    }
                },
            )
        }
    }
}