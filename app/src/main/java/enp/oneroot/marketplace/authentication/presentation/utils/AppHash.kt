package enp.oneroot.marketplace.authentication.presentation.utils

import android.content.Context
import android.content.pm.PackageManager
import android.util.Base64
import java.security.MessageDigest

fun getAppSignature(context: Context): String {
	return try {
		val packageName = context.packageName
		val packageManager = context.packageManager
		val signatures = if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.P) {
			packageManager.getPackageInfo(packageName, PackageManager.GET_SIGNING_CERTIFICATES)
				.signingInfo?.apkContentsSigners
		} else {
			packageManager.getPackageInfo(packageName, PackageManager.GET_SIGNATURES)
				.signatures
		}
		
		val signature = signatures?.get(0)?.toByteArray()
		val md = MessageDigest.getInstance("SHA-256")
		val hash = md.digest(signature)
		val hashBase64 = Base64.encodeToString(hash, Base64.NO_WRAP)
		return hashBase64.substring(0, 11) // SMS Retriever API format (first 11 characters)
	} catch (e: Exception) {
		e.printStackTrace()
		""
	}
}
