package com.example.markhetbuyerclient.authentication.presentation.viewModel

sealed interface OtpAction {
	data class OnEnterNumber(val number: Int?, val index: Int): OtpAction
	data class OnChangeFieldFocused(val index: Int): OtpAction
	data object OnKeyboardBack: OtpAction
}