package com.example.markhetbuyerclient.calls.presentation

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.markhetbuyerclient.R
import com.example.markhetbuyerclient.calls.presentation.components.CallHolder
import com.example.markhetbuyerclient.calls.presentation.components.CallHolderLoader
import com.example.markhetbuyerclient.calls.presentation.mapper.toCallHolderUi
import com.example.markhetbuyerclient.calls.presentation.state.CallRecordState
import com.example.markhetbuyerclient.calls.presentation.state.ServiceNumState
import com.example.markhetbuyerclient.core.domain.CropTypes
import com.example.markhetbuyerclient.core.presentation.components.CustomAppBar
import com.example.markhetbuyerclient.home.presentation.components.FarmOptHolderLoading

@Composable
fun CallLogScreen(
	callRecordsState: CallRecordState,
	getCallRecord: () -> Unit,
	serviceNumberState: ServiceNumState,
	createCall: (String, CropTypes, String) -> Unit,
) {
	val TAG = "CallLogScreen"
	val context = LocalContext.current
	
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

	LaunchedEffect(serviceNumberState) {
		if (serviceNumberState.success) {
			serviceNumber = serviceNumberState.data
			val dialIntent = Intent(Intent.ACTION_DIAL).apply {
				data = Uri.parse("tel:$serviceNumber")
			}
			context.startActivity(dialIntent)
		}
	}
	
	Scaffold(
		topBar = {
			CustomAppBar(
				title = stringResource(R.string.calls),
				onBackClick = {
				
				},
			)
		}
	) { innerPadding ->
		Box(
			modifier = Modifier
				.padding(innerPadding)
		) {
			if (callRecordsState.isLoading) {
				FarmOptHolderLoading(
					modifier = Modifier
						.fillMaxWidth()
						.padding(horizontal = 16.dp),
				)
			} else {
				if (callRecordList.value.isNotEmpty()) {
					LazyColumn(
						state = lazyListState,
						modifier = Modifier
							.fillMaxWidth()
							.padding(horizontal = 16.dp),
						verticalArrangement = Arrangement.spacedBy(10.dp),
					) {
						items(callRecordList.value.size) { i ->
							val call = callRecordList.value[i].toCallHolderUi(context)
							if (i >= callRecordsState.calls.size - 1 && !callRecordsState.endReached && !callRecordsState.isLoading) {
								getCallRecord()
							}
							if (!callRecordsState.isLoading) {
								CallHolder(
									modifier = Modifier
										.fillMaxWidth(),
									callHolderUi = call,
									createCall = { toId, cropType, cropId ->
										createCall(toId, cropType, cropId)
									},
								)
							} else {
								CallHolderLoader(
									modifier = Modifier
										.fillMaxWidth()
								)
							}
						}
						
						item {
							if (callRecordsState.isLoading) {
								CallHolderLoader(
									modifier = Modifier
										.fillMaxWidth()
								)
							}
						}
					}
				} else {
				
				}
			}
		}
	}
}