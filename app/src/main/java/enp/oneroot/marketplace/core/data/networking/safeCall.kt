package enp.oneroot.marketplace.core.data.networking

import android.util.Log
import enp.oneroot.marketplace.core.domain.util.NetworkError
import enp.oneroot.marketplace.core.domain.util.Result
import io.ktor.client.statement.HttpResponse
import io.ktor.util.network.UnresolvedAddressException
import kotlinx.coroutines.ensureActive
import kotlinx.serialization.SerializationException
import kotlin.coroutines.coroutineContext

suspend inline fun <reified T > safeCall(
	execute: () -> HttpResponse
): Result<T, NetworkError> {
	
	val response = try {
		execute()
	}catch (e: UnresolvedAddressException){
		return Result.Error(NetworkError.NoInternet)
	}catch (e: SerializationException){
		return Result.Error(NetworkError.Serialization)
	}catch (e: Exception){
		coroutineContext.ensureActive()
		return Result.Error(NetworkError.UnknownError)
	}
	
	return responseToResult(response)
}