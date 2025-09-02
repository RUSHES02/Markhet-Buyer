package enp.oneroot.marketplace.home.presentation.components

import android.content.Intent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.core.net.toUri
import enp.oneroot.marketplace.BuildConfig
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.core.presentation.components.CustomButton
import enp.oneroot.marketplace.ui.theme.greyPrimary3
import enp.oneroot.marketplace.ui.theme.greySecondary1
import enp.oneroot.marketplace.ui.theme.greySecondary3
import enp.oneroot.marketplace.ui.theme.secondaryColor1
import enp.oneroot.marketplace.ui.theme.secondaryColor2
import enp.oneroot.marketplace.ui.theme.surfaceColor

@Composable
fun ProPlanDialog(
    onDismiss: () -> Unit,
) {
    val context = LocalContext.current

    Dialog(
        onDismissRequest = {
            onDismiss()
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(40f))
                .background(surfaceColor)
                .padding(
                    horizontal = 16.dp,
                    vertical = 8.dp
                ),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row {
                Spacer(modifier = Modifier.weight(1f))

                Icon(
                    modifier = Modifier
                        .clickable {
                            onDismiss()
                        },
                    imageVector = Icons.Default.Close,
                    contentDescription = "Close"
                )
            }

            Text(
                text = stringResource(R.string.pro_plan_heading),
                style = MaterialTheme.typography.labelLarge.copy(
                    brush = Brush.linearGradient(
                        colors = listOf(secondaryColor1, secondaryColor2, secondaryColor1)
                    ),
                    fontSize = 24.sp
                ),
                textAlign = TextAlign.Center
            )
            Text(
                text = stringResource(R.string.pro_plan_subheading),
                style = MaterialTheme.typography.bodyMedium,
                color = greySecondary3,
                textAlign = TextAlign.Center
            )

            ProPlanFeature(
                image = R.drawable.ic_farmer,
                heading = stringResource(R.string.pro_fea_1_head),
                subheading = stringResource(R.string.pro_fea_1_subhead)
            )

            ProPlanFeature(
                image = R.drawable.ic_tick,
                heading = stringResource(R.string.pakka_ready),
                subheading = stringResource(R.string.pro_fea_2_subhead)
            )

            ProPlanFeature(
                image = R.drawable.ic_locked,
                heading = stringResource(R.string.locked_farms),
                subheading = stringResource(R.string.pro_fea_3_subhead)
            )

            CustomButton(
                modifier = Modifier
                    .fillMaxWidth(),
                text = stringResource(R.string.let_s_talk),
                onClick = {
                    val dialIntent = Intent(Intent.ACTION_DIAL).apply {
                        data = "tel:${BuildConfig.CUS_SER}".toUri()
                    }
                    context.startActivity(dialIntent)
                }
            )
        }
    }
}

@Preview
@Composable
fun PremiumPlanDialogPreview() {
    ProPlanDialog(
        onDismiss = {},
    )
}

@Composable
fun ProPlanFeature(
    modifier: Modifier = Modifier,
    image: Int,
    heading: String,
    subheading: String,
){
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Image(
            modifier = Modifier
                .size(40.dp),
            painter = painterResource(image),
            contentDescription = "No Farms"
        )
        Text(
            text = heading,
            style = MaterialTheme.typography.bodyMedium,
            color = greyPrimary3
        )

        Text(
            text = subheading,
            style = MaterialTheme.typography.labelSmall,
            color = greySecondary1,
            textAlign = TextAlign.Center
        )
    }
}