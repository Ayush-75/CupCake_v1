package com.ayush.cupcake_v1.navigation

import android.content.Context
import android.content.Intent
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.ayush.cupcake_v1.data.DataSource
import com.ayush.cupcake_v1.ui.theme.screens.SelectOptionScreen
import com.ayush.cupcake_v1.ui.theme.screens.StartOrderComposable
import com.ayush.cupcake_v1.viewmodel.OrderViewModel
import androidx.compose.ui.res.stringResource
import com.ayush.cupcake_v1.R
import com.ayush.cupcake_v1.ui.theme.screens.OrderSummaryScreen


@Composable
fun AppNavGraph(
    navController: NavHostController,
    viewModel: OrderViewModel = viewModel(),
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    NavHost(
        navController = navController,
        startDestination = Start,
        modifier = modifier.fillMaxSize()
    ) {
        composable<Start> {

            StartOrderComposable(

                quantityOptions = DataSource.quantityOptions,

                onNextButtonClicked = { quantity ->

                    viewModel.setQuantity(quantity)

                    navController.navigate(Flavor)
                },
            )
        }

        composable<Flavor> {

            SelectOptionScreen(
                subtotal = uiState.price,
                options = DataSource.flavors.map {
                    stringResource(it)
                },
                onSelectionChanged = {
                    viewModel.setFlavor(it)
                },
                onNextButtonClicked = {
                    navController.navigate(Pickup)
                },
                onCancelButtonClicked = {
                 cancelOrderNavStart(viewModel,navController)
                },
                modifier = Modifier.fillMaxHeight()
            )
        }

        composable<Pickup> {

            SelectOptionScreen(
                subtotal = uiState.price,
                options = uiState.pickupOptions,
                onSelectionChanged = {
                    viewModel.setDate(it)
                },
                onNextButtonClicked = {
                    navController.navigate(Summary)
                },
                onCancelButtonClicked = {
                    cancelOrderNavStart(viewModel,navController)
                }
            )
        }

        composable<Summary> {

            val context = LocalContext.current

            OrderSummaryScreen(
                orderUiState = uiState,
                onCancelledButtonClicked = {
                    cancelOrderNavStart(viewModel,navController)
                },
                onSendButtonClicked = { subject, summary ->
                    shareOrder(
                        context = context,
                        subject = subject,
                        summary = summary
                    )
                },
                modifier = Modifier.fillMaxHeight()
            )
        }
    }
}

private fun cancelOrderNavStart(viewModel: OrderViewModel,navController: NavHostController){
    viewModel.resetOrder()
    navController.popBackStack(
        route = Start,
        inclusive = false
    )
}

private fun shareOrder(
    context: Context,
    subject: String,
    summary: String
) {
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"

        putExtra(
            Intent.EXTRA_SUBJECT,
            subject
        )

        putExtra(
            Intent.EXTRA_TEXT,
            summary
        )
    }

    context.startActivity(
        Intent.createChooser(
            intent,
            context.getString(R.string.new_cupcake_order)
        )
    )
}