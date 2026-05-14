package com.spendsense.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "budgets")
data class Budget(
    @PrimaryKey val id: Int = 1, // Usually one budget for the app or one per month
    val month: String,
    val limitAmount: Double,
    val currentSpent: Double
)
