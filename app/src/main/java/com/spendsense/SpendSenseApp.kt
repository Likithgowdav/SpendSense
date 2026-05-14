package com.spendsense

import android.app.Application
import com.spendsense.data.local.dao.BudgetDao
import com.spendsense.data.local.dao.CategoryDao
import com.spendsense.data.local.dao.ExpenseDao
import com.spendsense.data.local.entities.Budget
import com.spendsense.data.local.entities.Category
import com.spendsense.data.local.entities.Expense
import dagger.hilt.android.HiltAndroidApp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.*
import javax.inject.Inject

@HiltAndroidApp
class SpendSenseApp : Application() {

    @Inject
    lateinit var categoryDao: CategoryDao
    @Inject
    lateinit var expenseDao: ExpenseDao
    @Inject
    lateinit var budgetDao: BudgetDao

    override fun onCreate() {
        super.onCreate()
        seedDatabase()
    }

    private fun seedDatabase() {
        CoroutineScope(Dispatchers.IO).launch {
            if (categoryDao.getCategoryCount() == 0) {
                // Add default categories
                val defaultCategories = listOf(
                    Category(name = "Food & Dining", icon = "🍽️", color = "#FF6B6B"),
                    Category(name = "Transportation", icon = "🚗", color = "#4ECDC4"),
                    Category(name = "Shopping", icon = "🛍️", color = "#FFE66D"),
                    Category(name = "Bills & Utilities", icon = "📄", color = "#95E1D3"),
                    Category(name = "Healthcare", icon = "🏥", color = "#F38181"),
                    Category(name = "Entertainment", icon = "🎬", color = "#AA96DA"),
                    Category(name = "Education", icon = "📚", color = "#FCBAD3"),
                    Category(name = "Others", icon = "📦", color = "#A8D8EA")
                )
                categoryDao.insertCategories(defaultCategories)

                // Add sample budget
                budgetDao.insertBudget(Budget(
                    month = "May 2024",
                    limitAmount = 30000.0,
                    currentSpent = 15450.0
                ))

                // Add sample transactions (30)
                val categories = listOf("Food & Dining", "Transportation", "Shopping", "Bills & Utilities", "Entertainment")
                val sampleTransactions = mutableListOf<Expense>()
                val random = Random()
                val currentTime = System.currentTimeMillis()

                // Add 1 large income
                sampleTransactions.add(Expense(
                    amount = 50000.0,
                    category = "Others",
                    date = currentTime - 1000 * 60 * 60 * 24 * 5,
                    note = "Monthly Salary",
                    paymentMethod = "Net Banking",
                    type = "INCOME"
                ))

                for (i in 1..29) {
                    sampleTransactions.add(Expense(
                        amount = (random.nextInt(1000) + 100).toDouble(),
                        category = categories[random.nextInt(categories.size)],
                        date = currentTime - (random.nextInt(30).toLong() * 24 * 60 * 60 * 1000),
                        note = "Sample transaction $i",
                        paymentMethod = "UPI",
                        type = "EXPENSE"
                    ))
                }
                sampleTransactions.forEach { expenseDao.insertExpense(it) }
            }
        }
    }
}
