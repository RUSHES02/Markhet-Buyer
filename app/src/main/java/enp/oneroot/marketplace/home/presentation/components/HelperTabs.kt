package enp.oneroot.marketplace.home.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.ui.theme.colorTransparent
import enp.oneroot.marketplace.ui.theme.greySecondary1
import enp.oneroot.marketplace.ui.theme.greySecondary2
import enp.oneroot.marketplace.ui.theme.greyTertiary2

@Composable
fun HelperTabs(
    modifier: Modifier = Modifier,
    icon: Int,
    label: String,
    onClick: () -> Unit
){
    Column(
        modifier = Modifier
            .clickable {
                onClick()
            },
        verticalArrangement = Arrangement.spacedBy(4.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = modifier
                .clip(CircleShape)
                .width(75.dp)
                .aspectRatio(1f)
                .background(colorTransparent)
                .border(
                    1.dp, greyTertiary2,
                    shape = CircleShape
                )
                .clickable {
                    onClick()
                }
                .padding(10.dp),
            contentAlignment = Alignment.Companion.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    modifier = Modifier
                        .size(25.dp),
                    imageVector = ImageVector.vectorResource(icon),
                    contentDescription = "Add Images",
                    tint = greySecondary2,
                )
            }
        }
        Text(
            text = label,
            color = greySecondary1,
            style = MaterialTheme.typography.labelSmall
        )
    }
}

@Preview
@Composable
private fun HelperTabsPreview(){
    HelperTabs(
        icon = R.drawable.ic_add,
        label = stringResource(R.string.add_new),
        onClick = {
        },
    )
}