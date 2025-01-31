package enp.oneroot.marketplace.authentication.presentation.utils

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.google.android.gms.auth.api.phone.SmsRetriever
import com.google.android.gms.common.api.CommonStatusCodes
import com.google.android.gms.common.api.Status

class SmsBroadcastReceiver: BroadcastReceiver() {
	
	private var listener: SmsListener? = null
	
	fun setListener(listener: SmsListener) {
		this.listener = listener
	}
	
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
					} ?: run {
					}
				}
				
				CommonStatusCodes.TIMEOUT -> {
				}
				else -> {
				}
			}
		}
	}
	
	interface SmsListener {
		fun onSmsReceived(message: String)
		fun onSmsTimeOut()
	}
}