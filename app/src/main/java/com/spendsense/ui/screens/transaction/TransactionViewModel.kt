package com.spendsense.ui.screens.transaction

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.spendsense.data.local.entities.Expense
import com.spendsense.data.repository.CategoryRepository
import com.spendsense.data.repository.ExpenseRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.*
import javax.inject.Inject

@HiltViewModel
class TransactionViewModel @Inject constructor(
    private val expenseRepository: ExpenseRepository,
    categoryRepository: CategoryRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val transactionId: Int = savedStateHandle.get<Int>("id") ?: -1

    val categories = categoryRepository.getAllCategories()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    var amount by mutableStateOf("")
    var category by mutableStateOf("Others")
    var date by mutableStateOf(System.currentTimeMillis())
    var note by mutableStateOf("")
    var paymentMethod by mutableStateOf("Cash")
    var type by mutableStateOf("EXPENSE")
    var isEditMode by mutableStateOf(false)

    init {
        if (transactionId != -1) {
            viewModelScope.launch {
                expenseRepository.getExpenseById(transactionId)?.let {
                    amount = it.amount.toString()
                    category = it.category
                    date = it.date
                    note = it.note
                    paymentMethod = it.paymentMethod
                    type = it.type
                    isEditMode = true
                }
            }
        }
    }

    fun saveTransaction(onSuccess: () -> Unit) {
        val amountDouble = amount.toDoubleOrNull() ?: 0.0
        if (amountDouble <= 0) return

        val expense = Expense(
            id = if (transactionId != -1) transactionId else 0,
            amount = amountDouble,
            category = category,
            date = date,
            note = note,
            paymentMethod = paymentMethod,
            type = type
        )

        viewModelScope.launch {
            if (isEditMode) {
                expenseRepository.updateExpense(expense)
            } else {
                expenseRepository.insertExpense(expense)
            }
            onSuccess()
        }
    }

    fun deleteTransaction(onSuccess: () -> Unit) {
        if (transactionId == -1) return
        viewModelScope.launch {
            expenseRepository.getExpenseById(transactionId)?.let {
                expenseRepository.deleteExpense(it)
                onSuccess()
            }
        }
    }
}
