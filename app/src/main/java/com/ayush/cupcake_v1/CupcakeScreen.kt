package com.ayush.cupcake_v1

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.ayush.cupcake_v1.navigation.AppNavGraph
import com.ayush.cupcake_v1.navigation.Flavor
import com.ayush.cupcake_v1.navigation.Pickup
import com.ayush.cupcake_v1.navigation.Start
import com.ayush.cupcake_v1.navigation.Summary
import com.ayush.cupcake_v1.viewmodel.OrderViewModel



@Composable
fun CupcakeApp(
    viewModel: OrderViewModel = viewModel()
){
    val navController = rememberNavController()

    val backStackEntry by navController.currentBackStackEntryAsState()

    val currentRoute = backStackEntry?.destination?.route
    val currentDestination = backStackEntry?.destination

    Scaffold(topBar = {
        CupcakeAppBar(
            currentDestination = currentDestination,
            canNavigateBack = navController.previousBackStackEntry != null,
            navigateUp = {
                navController.navigateUp()
            }
        )
    }) { innerPadding ->
        AppNavGraph(
            navController = navController,
            viewModel = viewModel,
            modifier = Modifier.padding(innerPadding)
        )
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CupcakeAppBar(
    currentDestination: NavDestination?,
    canNavigateBack: Boolean,
    navigateUp:() -> Unit
){
    TopAppBar(
        title = {
            Text(text = stringResource(getTitle(currentDestination)))
        },
        navigationIcon = {
            if (canNavigateBack){
                IconButton(onClick = navigateUp) {
                    Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = stringResource(R.string.back_button))

                }
            }
        }
    )
}


//@StringRes
//fun getTitle(route: String?): Int{
//    return when(route){
//        Start::class.qualifiedName -> R.string.app_name
//        Flavor::class.qualifiedName -> R.string.choose_flavor
//        Pickup::class.qualifiedName -> R.string.choose_pickup_date
//        Summary::class.qualifiedName -> R.string.order_summary
//        else -> R.string.app_name
//    }
//}

@StringRes
fun getTitle(destination: NavDestination?): Int{
    if (destination == null) return R.string.app_name
    return when{
        destination.hasRoute<Start>() -> R.string.app_name
        destination.hasRoute<Flavor>() -> R.string.choose_flavor
        destination.hasRoute<Pickup>() -> R.string.choose_pickup_date
        destination.hasRoute<Summary>() -> R.string.order_summary
        else -> R.string.app_name
    }
}

