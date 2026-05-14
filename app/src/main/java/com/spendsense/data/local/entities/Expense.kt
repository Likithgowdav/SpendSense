package com.spendsense.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "expenses")
data class Expense(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val amount: Double,
    val category: String,
    val date: Long, // timestamp
    val note: String,
    val paymentMethod: String,
    val type: String // EXPENSE or INCOME
)
