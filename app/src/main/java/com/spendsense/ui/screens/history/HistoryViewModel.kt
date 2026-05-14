package com.spendsense.ui.screens.history

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.spendsense.data.local.entities.Expense
import com.spendsense.data.repository.ExpenseRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import androidx.compose.runtime.snapshotFlow
import javax.inject.Inject

@HiltViewModel
class HistoryViewModel @Inject constructor(
    private val expenseRepository: ExpenseRepository
) : ViewModel() {

    var searchQuery by mutableStateOf("")
    var selectedType by mutableStateOf("ALL")

    val transactions = expenseRepository.getAllExpenses()
        .combine(snapshotFlow { searchQuery }) { list, query ->
            list.filter { 
                it.category.contains(query, ignoreCase = true) || 
                (it.note?.contains(query, ignoreCase = true) == true)
            }
        }
        .combine(snapshotFlow { selectedType }) { list, type ->
            if (type == "ALL") list else list.filter { it.type == type }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
}
