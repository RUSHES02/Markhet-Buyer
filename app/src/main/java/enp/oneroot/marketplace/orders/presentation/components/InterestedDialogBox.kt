package enp.oneroot.marketplace.orders.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.core.presentation.components.ButtonType
import enp.oneroot.marketplace.core.presentation.components.CustomButton
import enp.oneroot.marketplace.core.presentation.components.CustomTextField
import enp.oneroot.marketplace.ui.theme.greyPrimary1
import enp.oneroot.marketplace.ui.theme.surfaceColor

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun InterestedDialogBox(
    onDismiss: () -> Unit,
    onSubmit:(qty: Int, days: Int) -> Unit,
    measure: String
) {
    val context = LocalContext.current

    var qty by remember { mutableStateOf("") }
    var errorQty by remember { mutableStateOf("") }

    var days by remember { mutableStateOf("") }
    var errorDays by remember { mutableStateOf("") }

    val focusRequester = remember { FocusRequester() }
    Dialog(
        onDismissRequest = {
            onDismiss()
        },
    ){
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
        ){
            Row {
                Spacer(modifier = Modifier.weight(1f))

                Icon(
                    modifier = Modifier
                        .clickable{
                            onDismiss()
                        },
                    imageVector = Icons.Default.Close,
                    contentDescription = "Close"
                )
            }

            Text(
                modifier = Modifier
                    .fillMaxWidth(),
                text = stringResource(R.string.fill_details),
                style = MaterialTheme.typography.headlineMedium,
                color = greyPrimary1,
                textAlign = TextAlign.Left
            )

            CustomTextField(
                modifier = Modifier
                    .fillMaxWidth()
                    .focusRequester(focusRequester),
                value = qty,
                onValueChange = { qty = it },
                label = stringResource(R.string.orders_qty_label),
                placeholder = stringResource(R.string.ordqty_pc),
                error = errorQty,
                keyboardOptions = KeyboardOptions.Default.copy(
                    keyboardType = KeyboardType.Number
                ),
                trailingText = measure,
            )

            CustomTextField(
                modifier = Modifier
                    .fillMaxWidth()
                    .focusRequester(focusRequester),
                value = days,
                onValueChange = { days = it },
                label = stringResource(R.string.orders_days_label),
                placeholder = stringResource(R.string.days_pc),
                error = errorDays,
                keyboardOptions = KeyboardOptions.Default.copy(
                    keyboardType = KeyboardType.Number
                ),
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                CustomButton(
                    text = stringResource(R.string.cancel),
                    onClick = {
                        onDismiss()
                    },
                    buttonType = ButtonType.SECONDARY,
                    modifier = Modifier
                        .weight(1f)
                )

                CustomButton(
                    text = stringResource(R.string.submit),
                    onClick = {
                        errorQty = if (qty == "") context.getString(R.string.err_qty) else ""
                        errorDays = if (days == "") context.getString(R.string.err_days) else ""
                        if (errorQty.isEmpty() && errorDays.isEmpty()) {
                            onSubmit(qty.toInt(), days.toInt())
                        }
                    },
                    modifier = Modifier
                        .weight(1f)
                )
            }
        }
    }
}