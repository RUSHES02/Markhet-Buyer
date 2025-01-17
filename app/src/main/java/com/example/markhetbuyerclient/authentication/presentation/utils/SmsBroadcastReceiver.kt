package com.example.markhetbuyerclient.authentication.presentation.utils

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.telephony.SmsMessage
import android.util.Log
import com.google.android.gms.auth.api.phone.SmsRetriever
import com.google.android.gms.common.api.CommonStatusCodes
import com.google.android.gms.common.api.Status

class SmsBroadcastReceiver(
//	private val setLoading: (Boolean) -> Unit
) : BroadcastReceiver() {
	
	val TAG = "SmsBroadcastReceiver"
	private var listener: SmsListener? = null
	
	fun setListener(listener: SmsListener) {
		this.listener = listener
	}
	
//	override fun onReceive(context: Context?, intent: Intent?) {
//		if (intent?.action == SMS_RETRIEVED_ACTION) {
//			val extras = intent.extras
//			val status = extras?.getString(SMS_RETRIEVE_STATUS) as Status
//			Log.d(TAG, "status: $status")
//			when (status.statusCode) {
//				CommonStatusCodes.SUCCESS -> {
//					val message = extras.getString(SmsRetriever.EXTRA_SMS_MESSAGE) as String
//					message.let { listener?.onSmsReceived(it) }
//					Log.d(TAG, "onReceive: $message")
//				}
//				CommonStatusCodes.TIMEOUT -> {
//					listener?.onSmsTimeOut()
//				}
//			}
//		}
//	}
	
	override fun onReceive(context: Context?, intent: Intent?) {
		if (intent?.action == SmsRetriever.SMS_RETRIEVED_ACTION) {
//			setLoading(true)
			val extras = intent.extras
			val status = extras?.get(SmsRetriever.EXTRA_STATUS) as? Status
			when (status?.statusCode) {
				CommonStatusCodes.SUCCESS -> {
					val message = extras.getString(SmsRetriever.EXTRA_SMS_MESSAGE)
					message?.let {
						val otpRegex = Regex("\\b\\d{4,6}\\b")
						val otp = otpRegex.find(message)?.value
						otp?.let { it1 -> listener?.onSmsReceived(it1) }
						Log.d("SmsBroadcastReceiver", "Received message: $it ")
					} ?: run {
						Log.e("SmsBroadcastReceiver", "Message content is null")
					}
				}
				
				CommonStatusCodes.TIMEOUT -> {
					Log.e("SmsBroadcastReceiver", "SMS retrieval timed out")
				}
				else -> {
					Log.e("SmsBroadcastReceiver", "Unhandled status code: ${status?.statusCode}")
				}
			}
		}
	}
	
	
	
	interface SmsListener {
		fun onSmsReceived(message: String)
		fun onSmsTimeOut()
	}
	
	companion object {
		private const val SMS_RETRIEVED_ACTION = "com.google.android.gms.auth.api.phone.SMS_RETRIEVED"
		private const val SMS_RETRIEVE_STATUS = "com.google.android.gms.auth.api.phone.EXTRA_STATUS"
		private const val SMS_RETRIEVED_MESSAGE = "com.google.android.gms.auth.api.phone.EXTRA_SMS_MESSAGE"
	}
	
}