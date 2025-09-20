package enp.oneroot.marketplace.orders.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.orders.presentation.modal.CompanyDetails
import enp.oneroot.marketplace.ui.theme.greyPrimary2
import enp.oneroot.marketplace.ui.theme.greyPrimary3
import enp.oneroot.marketplace.ui.theme.greySecondary2
import enp.oneroot.marketplace.ui.theme.greyTertiary2
import enp.oneroot.marketplace.ui.theme.secondaryColor1

@Composable
fun CompanyOverview(
    modifier: Modifier = Modifier,
    companyOverview: CompanyDetails,
) {
    Row(
        modifier = modifier
            .height(IntrinsicSize.Min),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Column {
            AsyncImage(
                model = companyOverview.companyLogo,
                contentDescription = null,
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(greyTertiary2),
                placeholder = painterResource(R.drawable.img_user), // local drawable
                error = painterResource(R.drawable.img_user), // optional error image
            )
        }

        Column(
            modifier = Modifier

                .width(IntrinsicSize.Max)
                .padding(4.dp),
            verticalArrangement = Arrangement.spacedBy(2.dp),
            horizontalAlignment = Alignment.Start
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(R.string.delivered_at_location),
                    style = MaterialTheme.typography.labelSmall,
                    fontSize = 8.sp,
                    lineHeight = 8.sp,
                    color = greyPrimary3
                )
            }

            Row(
                modifier = Modifier,
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (companyOverview.isVerified) { // if the farmer is verified
                    Icon(
                        modifier = Modifier
                            .size(10.dp),
                        imageVector = ImageVector.vectorResource(id = R.drawable.ic_verify),
                        contentDescription = "Verified Company",
                        tint = secondaryColor1
                    )
                }

                Text(
                    text = companyOverview.companyName,
                    style = MaterialTheme.typography.titleMedium,
                    color = greySecondary2,
                    fontSize = 10.sp,
                    lineHeight = 10.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Row(
                modifier = Modifier
                    .height(IntrinsicSize.Min),
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    modifier = Modifier
                        .size(12.dp),
                    imageVector = ImageVector.vectorResource(id = R.drawable.ic_location),
                    contentDescription = "Location",
                    tint = secondaryColor1
                )
                // village text
                Text(
                    text = companyOverview.location,
                    style = MaterialTheme.typography.titleMedium,
                    color = greySecondary2,
                    fontSize = 10.sp,
                    lineHeight = 10.sp,
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 1
                )
            }

            Row {
                Text(
                    text = "${companyOverview.distance} ${stringResource(R.string.km_away)}",
                    style = MaterialTheme.typography.labelSmall,
                    color = greyPrimary2,
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 1,
                    fontWeight = FontWeight.Medium,
                    fontSize = 12.sp,
                    lineHeight = 12.sp,
                    modifier = Modifier
                )
            }
        }
    }
}

@Preview
@Composable
private fun CompanyOverviewPreview() {
    CompanyOverview(
        companyOverview = CompanyDetails(
            companyName = "Company Name",
            companyLogo = "",
            isActive = true,
            isVerified = true,
            distance = 0.0,
            location = "Location"
        )
    )
}