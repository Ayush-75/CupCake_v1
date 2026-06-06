package com.ayush.cupcake_v1.ui.theme.component

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.ayush.cupcake_v1.R
import com.ayush.cupcake_v1.ui.theme.CupcakeTheme


@Composable
fun FormatedPriceLabel(subtotal: String , modifier: Modifier = Modifier){
    Text(
        text = stringResource(R.string.subtotal_price,subtotal),
        modifier = modifier,
        style = MaterialTheme.typography.headlineSmall
    )
}

@Preview(showBackground = true)
@Composable
fun Preview(){
    CupcakeTheme {
        FormatedPriceLabel("0.00")
    }
}