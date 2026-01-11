package br.com.posmoveis.financeflow.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.com.posmoveis.financeflow.model.Transaction
import br.com.posmoveis.financeflow.model.TransactionType
import br.com.posmoveis.financeflow.ui.components.BalanceCard
import br.com.posmoveis.financeflow.ui.components.TransactionItem
import br.com.posmoveis.financeflow.ui.theme.BackgroundLight
import br.com.posmoveis.financeflow.ui.theme.FinanceFlowTheme
import br.com.posmoveis.financeflow.ui.theme.PurplePrimary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StatementScreen(
    onNewTransactionClick: () -> Unit = {}
) {
    // Mock data for preview
    val transactions = listOf(
        Transaction(1, "Supermercado", 450.00, TransactionType.EXPENSE, "15/09/2023"),
        Transaction(2, "Uber", 24.90, TransactionType.EXPENSE, "15/09/2023"),
        Transaction(3, "Pagamento Recebido", 800.00, TransactionType.INCOME, "14/09/2023"),
        Transaction(4, "Salário Mensal", 5000.00, TransactionType.INCOME, "05/09/2023"),
        Transaction(5, "Netflix", 55.90, TransactionType.EXPENSE, "05/09/2023"),
        Transaction(6, "Amazon", 129.90, TransactionType.EXPENSE, "05/09/2023")
    )

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "Fluxo de Caixa",
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = {}) {
                        Icon(imageVector = Icons.Default.Menu, contentDescription = "Menu")
                    }
                },
                actions = {
                    IconButton(onClick = {}) {
                        Icon(imageVector = Icons.Default.Settings, contentDescription = "Configurações")
                    }
                },
                colors = androidx.compose.material3.TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = BackgroundLight
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onNewTransactionClick,
                containerColor = PurplePrimary,
                contentColor = Color.White
            ) {
                Icon(imageVector = Icons.Default.Add, contentDescription = "Nova Transação")
            }
        },
        containerColor = BackgroundLight
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(16.dp)
        ) {
            item {
                BalanceCard(
                    totalBalance = 4250.00,
                    incomeTotal = 5800.00,
                    expenseTotal = 1550.00,
                    modifier = Modifier.padding(bottom = 16.dp)
                )
            }

            items(transactions) { transaction ->
                TransactionItem(transaction = transaction)
            }

            item {
                Spacer(modifier = Modifier.height(72.dp)) // Space for FAB
            }
        }
    }
}

@Preview
@Composable
fun StatementScreenPreview() {
    FinanceFlowTheme {
        StatementScreen()
    }
}
