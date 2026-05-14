package com.spendsense.ui.screens.budget

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.spendsense.data.local.entities.Budget
import com.spendsense.data.repository.BudgetRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BudgetViewModel @Inject constructor(
    private val budgetRepository: BudgetRepository
) : ViewModel() {

    val currentBudget = budgetRepository.getBudget()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    var budgetAmount by mutableStateOf("")

    fun updateBudget() {
        val amount = budgetAmount.toDoubleOrNull() ?: return
        viewModelScope.launch {
            val budget = currentBudget.value?.copy(limitAmount = amount) 
                ?: Budget(month = "May 2024", limitAmount = amount, currentSpent = 0.0)
            budgetRepository.insertBudget(budget)
        }
    }
}
