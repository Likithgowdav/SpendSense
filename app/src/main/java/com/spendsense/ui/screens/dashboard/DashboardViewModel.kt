package com.spendsense.ui.screens.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.spendsense.data.local.entities.Budget
import com.spendsense.data.local.entities.Expense
import com.spendsense.data.repository.BudgetRepository
import com.spendsense.data.repository.ExpenseRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val expenseRepository: ExpenseRepository,
    private val budgetRepository: BudgetRepository
) : ViewModel() {

    val recentTransactions = expenseRepository.getAllExpenses()
        .map { it.take(10) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val totalIncome = expenseRepository.getTotalIncome()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

    val totalExpense = expenseRepository.getTotalExpense()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

    val currentBudget = budgetRepository.getBudget()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    val balance = combine(totalIncome, totalExpense) { income, expense ->
        (income ?: 0.0) - (expense ?: 0.0)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

    val savingsRate = combine(totalIncome, totalExpense) { income, expense ->
        val inc = income ?: 0.0
        val exp = expense ?: 0.0
        if (inc > 0) ((inc - exp) / inc * 100).toInt() else 0
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)
}
