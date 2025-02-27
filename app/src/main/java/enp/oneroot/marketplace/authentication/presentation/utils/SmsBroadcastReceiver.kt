package enp.oneroot.marketplace.authentication.presentation.utils

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.google.android.gms.auth.api.phone.SmsRetriever
import com.google.android.gms.common.api.CommonStatusCodes
import com.google.android.gms.common.api.Status

/**
 * `SmsBroadcastReceiver` is a BroadcastReceiver that listens for SMS messages
 * broadcast by the SmsRetriever API. It extracts the OTP (One-Time Password)
 * from the received SMS message and notifies a registered listener.
 *
 * This receiver is designed to work with the Google Play Services SMS Retriever API,
 * which allows apps to automatically retrieve SMS messages without requiring SMS
 * read permissions in certain scenarios (e.g., user verification).
 */
class SmsBroadcastReceiver: BroadcastReceiver() {
	
	private var listener: SmsListener? = null
	
	fun setListener(listener: SmsListener) {
		this.listener = listener
	}
	
	override fun onReceive(context: Context?, intent: Intent?) {
		if (intent?.action == SmsRetriever.SMS_RETRIEVED_ACTION) {
			val extras = intent.extras
			val status = extras?.get(SmsRetriever.EXTRA_STATUS) as? Status
			when (status?.statusCode) {
				CommonStatusCodes.SUCCESS -> {
					val message = extras.getString(SmsRetriever.EXTRA_SMS_MESSAGE)
					// Extract the OTP from the SMS message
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
	
	/**
	 * Interface definition for a callback to be invoked when an SMS message is received or when a timeout occurs.
	 *
	 * This interface provides methods to handle two distinct events related to SMS reception:
	 *   - `onSmsReceived`: Called when a new SMS message is received.
	 *   - `onSmsTimeOut`: Called when a predefined timeout period for receiving an SMS has elapsed.
	 */
	interface SmsListener {
		fun onSmsReceived(message: String)
		fun onSmsTimeOut()
	}
}