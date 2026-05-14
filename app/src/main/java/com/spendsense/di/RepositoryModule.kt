package com.spendsense.di

import com.spendsense.data.local.dao.BudgetDao
import com.spendsense.data.local.dao.CategoryDao
import com.spendsense.data.local.dao.ExpenseDao
import com.spendsense.data.repository.BudgetRepository
import com.spendsense.data.repository.CategoryRepository
import com.spendsense.data.repository.ExpenseRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideExpenseRepository(expenseDao: ExpenseDao): ExpenseRepository =
        ExpenseRepository(expenseDao)

    @Provides
    @Singleton
    fun provideBudgetRepository(budgetDao: BudgetDao): BudgetRepository =
        BudgetRepository(budgetDao)

    @Provides
    @Singleton
    fun provideCategoryRepository(categoryDao: CategoryDao): CategoryRepository =
        CategoryRepository(categoryDao)
}
