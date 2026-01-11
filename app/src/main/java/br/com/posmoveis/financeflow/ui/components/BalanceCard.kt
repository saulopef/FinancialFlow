package br.com.posmoveis.financeflow.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.com.posmoveis.financeflow.ui.theme.FinanceFlowTheme
import br.com.posmoveis.financeflow.ui.theme.GreenIncome
import br.com.posmoveis.financeflow.ui.theme.RedExpense
import java.text.NumberFormat
import java.util.Locale

@Composable
fun BalanceCard(
    totalBalance: Double,
    incomeTotal: Double,
    expenseTotal: Double,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = RoundedCornerShape(24.dp)
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "SALDO TOTAL",
                style = MaterialTheme.typography.bodySmall.copy(
                    color = Color.Gray,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium
                )
            )
            
            Spacer(modifier = Modifier.height(8.dp))

            val format = NumberFormat.getCurrencyInstance(Locale("pt", "BR"))
            Text(
                text = format.format(totalBalance),
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = GreenIncome, // Using green as per mockup reference for positive balance
                    fontSize = 32.sp
                )
            )

            Spacer(modifier = Modifier.height(24.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                BalanceSummaryItem(
                    label = "RECEITAS",
                    value = incomeTotal,
                    color = GreenIncome,
                    icon = Icons.Default.ArrowUpward,
                    backgroundColor = GreenIncome.copy(alpha = 0.1f)
                )

                // Optional: Vertical Divider could go here if needed, but mockup doesn't clearly show one, just spacing.
                Spacer(modifier = Modifier.width(16.dp))

                BalanceSummaryItem(
                    label = "DESPESAS",
                    value = expenseTotal,
                    color = RedExpense,
                    icon = Icons.Default.ArrowDownward,
                    backgroundColor = RedExpense.copy(alpha = 0.1f)
                )
            }
        }
    }
}

@Composable
private fun BalanceSummaryItem(
    label: String,
    value: Double,
    color: Color,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    backgroundColor: Color
) {
    val format = NumberFormat.getCurrencyInstance(Locale("pt", "BR"))

    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
        ) {
             Row(verticalAlignment = Alignment.CenterVertically) {
                 Icon(
                     imageVector = icon,
                     contentDescription = null,
                     tint = color,
                     modifier = Modifier
                         .size(20.dp)
                         .background(backgroundColor, CircleShape)
                         .padding(2.dp)
                 )
                 Spacer(modifier = Modifier.width(4.dp))
                 Text(
                     text = label,
                     style = MaterialTheme.typography.bodySmall.copy(
                         color = Color.Gray,
                         fontWeight = FontWeight.SemiBold,
                         fontSize = 11.sp
                     )
                 )
             }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = format.format(value),
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = Color.Black,
                    fontSize = 16.sp
                )
            )
        }
    }
}

@Preview
@Composable
fun BalanceCardPreview() {
    FinanceFlowTheme {
        BalanceCard(
            totalBalance = 4250.00,
            incomeTotal = 5800.00,
            expenseTotal = 1550.00
        )
    }
}
