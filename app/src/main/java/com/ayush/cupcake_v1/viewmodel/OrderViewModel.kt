package com.ayush.cupcake_v1.viewmodel

import android.icu.util.Calendar
import androidx.lifecycle.ViewModel
import com.ayush.cupcake_v1.data.OrderUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.text.NumberFormat
import java.text.SimpleDateFormat

private const val PRICE_PER_CUPCAKE = 2.00

private const val PRICE_FOR_SAME_DAY_PICKUP = 3.00

class OrderViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(OrderUiState(pickupOptions = pickupOptions()))
    val uiState: StateFlow<OrderUiState> = _uiState.asStateFlow()


    fun setQuantity(numberCupCakes: Int) {
        _uiState.update { currentState ->
            currentState.copy(
                quantity = numberCupCakes,
                price = calculatePrice(quantity = numberCupCakes)
            )
        }
    }

    fun setFlavor(desiredFlavor: String) {
        _uiState.update { currentState ->
            currentState.copy(flavor = desiredFlavor)
        }
    }

    fun setDate(pickupDate: String) {
        _uiState.update { currentState ->
            currentState.copy(
                date = pickupDate,
                price = calculatePrice(pickupDate = pickupDate)
            )
        }
    }


    private fun calculatePrice(
        quantity: Int = _uiState.value.quantity,
        pickupDate: String = _uiState.value.date
    ): String {
        var calculatePrice = quantity * PRICE_PER_CUPCAKE

        if (pickupOptions()[0] == pickupDate) {
            calculatePrice += PRICE_FOR_SAME_DAY_PICKUP
        }

        val formattedPrice = NumberFormat.getCurrencyInstance().format(calculatePrice)
        return formattedPrice
    }

    fun resetOrder() {
        _uiState.value = OrderUiState(pickupOptions = pickupOptions())
    }

    private fun pickupOptions(): List<String> {
        val dateOptions = mutableListOf<String>()
        val formatter = SimpleDateFormat("E MMM d", java.util.Locale.getDefault())
        val calender = Calendar.getInstance()
        repeat(4) {
            dateOptions.add(formatter.format(calender.time))
            calender.add(Calendar.DATE, 1)
        }
        return dateOptions
    }
}