package com.spendsense.ui.screens.budget

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BudgetScreen(
    navController: NavController,
    viewModel: BudgetViewModel = hiltViewModel()
) {
    val budget by viewModel.currentBudget.collectAsState()
    
    LaunchedEffect(budget) {
        budget?.let { viewModel.budgetAmount = it.limitAmount.toInt().toString() }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Budget Management") },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            Text(
                text = "Set Monthly Budget",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            
            OutlinedTextField(
                value = viewModel.budgetAmount,
                onValueChange = { if (it.all { char -> char.isDigit() }) viewModel.budgetAmount = it },
                label = { Text("Monthly Limit (₹)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )
            
            Button(
                onClick = { viewModel.updateBudget() },
                modifier = Modifier.fillMaxWidth().height(56.dp)
            ) {
                Text("Save Budget")
            }
            
            HorizontalDivider()
            
            if (budget != null) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = "Current Status", fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(text = "Limit: ₹${budget!!.limitAmount.toInt()}")
                        Text(text = "Spent: ₹${budget!!.currentSpent.toInt()}")
                        Text(text = "Remaining: ₹${(budget!!.limitAmount - budget!!.currentSpent).toInt()}")
                    }
                }
            }
        }
    }
}
