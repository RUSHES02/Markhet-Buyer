package enp.oneroot.marketplace.authentication.presentation

import android.content.Intent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.mixpanel.android.mpmetrics.MixpanelAPI
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.core.presentation.components.CustomButton
import enp.oneroot.marketplace.ui.theme.greyPrimary1
import enp.oneroot.marketplace.ui.theme.greySecondary4
import enp.oneroot.marketplace.ui.theme.surfaceColor
import org.json.JSONObject
import org.koin.compose.koinInject

@Composable
fun WrongUser() {
	val context = LocalContext.current
	val mixPanel: MixpanelAPI = koinInject()
	LaunchedEffect(Unit) {
		mixPanel.track("Page", JSONObject().apply {
			put("name", "WrongUser")
		})
	}
	Scaffold { innerPadding ->
		Column(
			modifier = Modifier
				.fillMaxSize()
				.background(surfaceColor)
				.padding(innerPadding)
				.padding(16.dp),
			verticalArrangement = Arrangement.spacedBy(8.dp, Alignment.Companion.CenterVertically),
			horizontalAlignment = Alignment.Companion.CenterHorizontally
		) {
			Text(
				modifier = Modifier
					.fillMaxWidth(),
				text = stringResource(R.string.wrong_user_heading),
				style = MaterialTheme.typography.headlineMedium,
				color = greyPrimary1,
				textAlign = TextAlign.Center
			)
			
			Text(
				modifier = Modifier
					.fillMaxWidth(),
				text = stringResource(R.string.wrong_user_sub),
				color = greySecondary4,
				style = MaterialTheme.typography.headlineSmall,
				textAlign = TextAlign.Center
			)
			
			Image(
				modifier = Modifier
					.fillMaxWidth(),
				painter = painterResource(R.drawable.img_wrong_user),
				contentDescription = "wrong user",
				contentScale = ContentScale.Crop
			)
			
			CustomButton(
				modifier = Modifier
					.fillMaxWidth(),
				text = stringResource(R.string.go_to_farmer_app),
				onClick = {
					val urlIntent = Intent(
						Intent.ACTION_VIEW,
						android.net.Uri.parse("https://play.google.com/store/apps/details?id=enp.oneroot.farmerMarketplace")
					)
					context.startActivity(urlIntent)
				}
			)
		}
	}
}