package com.spendsense.data.repository

import com.spendsense.data.local.dao.BudgetDao
import com.spendsense.data.local.entities.Budget
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class BudgetRepository @Inject constructor(
    private val budgetDao: BudgetDao
) {
    fun getBudget(): Flow<Budget?> = budgetDao.getBudget()

    suspend fun insertBudget(budget: Budget) = budgetDao.insertBudget(budget)

    suspend fun updateBudget(budget: Budget) = budgetDao.updateBudget(budget)
}
