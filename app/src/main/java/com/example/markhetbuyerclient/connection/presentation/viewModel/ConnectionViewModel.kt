package com.example.markhetbuyerclient.connection.presentation.viewModel

//class ConnectionViewModel (
//	private val connectionRepository: ConnectionRepository,
//	private val app: Application
//): ViewModel() {
//
//	private val _callConnectState = MutableStateFlow(CallConnectState())
//	val callConnectState = _callConnectState.asStateFlow()
//
//
//	private val _createChannelUserState = MutableStateFlow(CreateChannelUserState())
//	val createChannelUserState = _createChannelUserState.asStateFlow()
//	fun createChannel(
//		channelType: ChannelType,
//		id: String,
//	){
//		viewModelScope.launch {
//			_createChannelUserState.update { it.copy(loading = true) }
//
//
//		}
//	}
//}