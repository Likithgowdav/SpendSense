package com.spendsense.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.spendsense.data.local.dao.BudgetDao
import com.spendsense.data.local.dao.CategoryDao
import com.spendsense.data.local.dao.ExpenseDao
import com.spendsense.data.local.entities.Budget
import com.spendsense.data.local.entities.Category
import com.spendsense.data.local.entities.Expense

@Database(
    entities = [Expense::class, Budget::class, Category::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun expenseDao(): ExpenseDao
    abstract fun budgetDao(): BudgetDao
    abstract fun categoryDao(): CategoryDao

    companion object {
        const val DATABASE_NAME = "spend_sense_db"
    }
}
