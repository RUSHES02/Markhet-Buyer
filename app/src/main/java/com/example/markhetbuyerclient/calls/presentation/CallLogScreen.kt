package com.example.markhetbuyerclient.calls.presentation

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.markhetbuyerclient.BuildConfig
import com.example.markhetbuyerclient.R
import com.example.markhetbuyerclient.calls.presentation.components.CallHolder
import com.example.markhetbuyerclient.calls.presentation.components.CallHolderLoader
import com.example.markhetbuyerclient.calls.presentation.mapper.toCallHolderUi
import com.example.markhetbuyerclient.calls.presentation.state.CallRecordState
import com.example.markhetbuyerclient.calls.presentation.state.ServiceNumState
import com.example.markhetbuyerclient.core.domain.CropTypes
import com.example.markhetbuyerclient.core.presentation.components.CustomAppBar
import com.example.markhetbuyerclient.core.presentation.components.CustomButton
import com.example.markhetbuyerclient.core.presentation.components.LoadingOverlay
import com.example.markhetbuyerclient.home.presentation.components.FarmOptHolderLoading
import com.example.markhetbuyerclient.ui.theme.greyPrimary1
import com.example.markhetbuyerclient.ui.theme.greyPrimary3
import com.example.markhetbuyerclient.ui.theme.secondaryColor2
import com.example.markhetbuyerclient.ui.theme.surfaceColor
import com.mixpanel.android.mpmetrics.MixpanelAPI
import org.json.JSONObject
import org.koin.compose.koinInject
import java.time.LocalDate
import java.time.format.DateTimeFormatter

@Composable
fun CallLogScreen(
	callRecordsState: CallRecordState,
	getCallRecord: () -> Unit,
	serviceNumberState: ServiceNumState,
	createCall: (String, CropTypes, String) -> Unit,
	clearServiceNumber: () -> Unit
) {
	val TAG = "CallLogScreen"
	val context = LocalContext.current
	val mixPanel: MixpanelAPI = koinInject()
	
	LaunchedEffect(Unit) {
		mixPanel.track("Page", JSONObject().apply {
			put("name", "Calls")
		})
	}
	var callRecordList = remember(callRecordsState.calls) {
		mutableStateOf(
			callRecordsState
				.calls
				.sortedByDescending { it.createdAt }
		)
	}
	val lazyListState = rememberLazyListState()
	var serviceNumber by remember(serviceNumberState) {
		mutableStateOf(serviceNumberState.data)
	}

	var loadingIndicator by remember {
		mutableStateOf(false)
	}
	LaunchedEffect(serviceNumberState) {
		if (serviceNumberState.success) {
			serviceNumber = serviceNumberState.data
			val dialIntent = Intent(Intent.ACTION_DIAL).apply {
				data = Uri.parse("tel:$serviceNumber")
			}
			context.startActivity(dialIntent)
			clearServiceNumber()
		}
	}
	LaunchedEffect(serviceNumberState.loading) {
		loadingIndicator = serviceNumberState.loading
	}
	val today = LocalDate.now()
	val yesterday = today.minusDays(1)
	Scaffold(
		topBar = {
			CustomAppBar(
				title = stringResource(R.string.calls),
			)
		}
	) { innerPadding ->
		Box(
			modifier = Modifier
				.padding(innerPadding)
				.background(surfaceColor)
		) {
			LazyColumn(
				state = lazyListState,
				modifier = Modifier
					.fillMaxWidth()
					.fillMaxHeight()
					.padding(horizontal = 16.dp),
				verticalArrangement = Arrangement.spacedBy(24.dp),
				horizontalAlignment = Alignment.CenterHorizontally
			) {
				item{
					CustomButton(
						modifier = Modifier
							.fillMaxWidth(),
						text = stringResource(R.string.problem_call_us),
						onClick = {
							val dialIntent = Intent(Intent.ACTION_DIAL).apply {
								data = Uri.parse("tel:${BuildConfig.CUS_SER}")
							}
							context.startActivity(dialIntent)
						},
						icon = R.drawable.ic_customer_sup
					)
				}
				
				items(callRecordList.value.size) { i ->
					val call = callRecordList.value[i].toCallHolderUi(context)
					val callDate = call.date
					
					if (i == 0 || callRecordList.value[i - 1].toCallHolderUi(context).date != callDate) {
						Text(
							text = when (callDate) {
								today -> stringResource(R.string.today)
								yesterday -> stringResource(R.string.yesterday)
								else -> callDate!!.format(DateTimeFormatter.ofPattern("MMMM dd, yyyy"))
							},
							style = MaterialTheme.typography.titleSmall,
							modifier = Modifier
								.fillMaxWidth(),
							color = greyPrimary1
						)
						
						Spacer(modifier = Modifier.size(16.dp))
					}
					
					if (i >= callRecordsState.calls.size - 1 && !callRecordsState.endReached && !callRecordsState.isLoading) {
						getCallRecord()
					}
					
					CallHolder(
						modifier = Modifier
							.fillMaxWidth(),
						callHolderUi = call,
						createCall = { toId, cropType, cropId ->
							createCall(toId, cropType, cropId)
							mixPanel.track("Call", JSONObject().apply {
								put("source", "CallHolder")
							})
						},
					)
				}
				
				if (callRecordsState.isLoading) {
					item {
						CallHolderLoader(
							modifier = Modifier
								.fillMaxSize()
						)
					}
				}
			}
			if (callRecordList.value.isEmpty() && !callRecordsState.isLoading){
				CallsNotPresent(
					modifier = Modifier
						.align(Alignment.Center)
				)
			}
			LoadingOverlay(loadingIndicator)
		}
	}
}

@Composable
private fun CallsNotPresent(
	modifier: Modifier = Modifier
){
	Column(
		modifier = modifier
			.width(IntrinsicSize.Min)
			.padding(horizontal = 16.dp),
		verticalArrangement = Arrangement.spacedBy(10.dp),
		horizontalAlignment = Alignment.CenterHorizontally
	) {
		Image(
			modifier = Modifier
				.width(220.dp),
			painter = painterResource(R.drawable.img_no_farms),
			contentDescription = stringResource(R.string.no_farms_head),
			contentScale = ContentScale.Crop
		)
		Text(
			text = stringResource(R.string.no_call_log),
			style = MaterialTheme.typography.bodyMedium,
			textAlign = TextAlign.Center,
			color = greyPrimary3
		)
	}
}