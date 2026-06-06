package com.ayush.cupcake_v1.ui.theme.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalResources
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import com.ayush.cupcake_v1.R
import com.ayush.cupcake_v1.data.OrderUiState
import com.ayush.cupcake_v1.ui.theme.CupcakeTheme
import com.ayush.cupcake_v1.ui.theme.component.FormatedPriceLabel


@Composable
fun OrderSummaryScreen(
    orderUiState: OrderUiState,
    onCancelledButtonClicked:() -> Unit,
    onSendButtonClicked:(String, String) -> Unit,
    modifier: Modifier = Modifier
){
    val resources = LocalResources.current

    val numberOfCupcakes = resources.getQuantityString(
        R.plurals.cupcakes,
        orderUiState.quantity,
        orderUiState.quantity
    )

    val orderSummary = stringResource(
        R.string.order_details,
        numberOfCupcakes,
        orderUiState.flavor,
        orderUiState.date,
        orderUiState.price
    )

    val newOrder = stringResource(R.string.new_cupcake_order)

    val items = listOf(
        Pair(stringResource(R.string.quantity),numberOfCupcakes),
        Pair(stringResource(R.string.flavor),orderUiState.flavor),
        Pair(stringResource(R.string.pickup_date),orderUiState.date)
    )

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(
            modifier = Modifier.padding(dimensionResource(R.dimen.padding_medium)),
            verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_small))
        ) {
            items.forEach { item ->
                Text(item.first.uppercase())
                Text(text = item.second, fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.padding_small)))
            FormatedPriceLabel(
                subtotal = orderUiState.price,
                modifier = Modifier.align(Alignment.End)
            )
        }
        Row(
            modifier = Modifier.padding(dimensionResource(R.dimen.padding_medium))
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_small))
            ) {
                Button(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = {onSendButtonClicked(newOrder,orderSummary)}
                ) {
                    Text(stringResource(R.string.send))
                }

                OutlinedButton(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = onCancelledButtonClicked
                ) {
                    Text(stringResource(R.string.cancel))
                }
            }
        }

    }
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun OrderSummaryPreview(){
    CupcakeTheme {
        OrderSummaryScreen(
            orderUiState = OrderUiState(0,"Test","Test","300$"),
            onSendButtonClicked = {subject: String,summary: String ->},
            onCancelledButtonClicked = {},
            modifier = Modifier.fillMaxHeight()
        )
    }
}