package br.com.posmoveis.financeflow.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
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
import br.com.posmoveis.financeflow.model.Transaction
import br.com.posmoveis.financeflow.model.TransactionType
import br.com.posmoveis.financeflow.ui.theme.FinanceFlowTheme
import br.com.posmoveis.financeflow.ui.theme.GreenIncome
import br.com.posmoveis.financeflow.ui.theme.RedExpense
import java.text.NumberFormat
import java.util.Locale

@Composable
fun TransactionItem(
    transaction: Transaction,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Icon
            val iconConfig = when (transaction.type) {
                TransactionType.INCOME -> IconConfig(
                    icon = Icons.Default.ArrowUpward,
                    backgroundColor = GreenIncome.copy(alpha = 0.1f),
                    tint = GreenIncome
                )
                TransactionType.EXPENSE -> IconConfig(
                    icon = Icons.Default.ArrowDownward,
                    backgroundColor = RedExpense.copy(alpha = 0.1f),
                    tint = RedExpense
                )
            }

            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(iconConfig.backgroundColor),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = iconConfig.icon,
                    contentDescription = null,
                    tint = iconConfig.tint,
                    modifier = Modifier.size(24.dp)
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            // Description and Date
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = transaction.description,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = Color.Black
                    )
                )
                Text(
                    text = transaction.date,
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = Color.Gray,
                        fontSize = 12.sp
                    )
                )
            }

            // Value
            val valueFormatted = NumberFormat.getCurrencyInstance(Locale("pt", "BR"))
                .format(transaction.value)
            
            val valueColor = if (transaction.type == TransactionType.INCOME) GreenIncome else RedExpense
            val valuePrefix = if (transaction.type == TransactionType.INCOME) "+ " else "- "

            Text(
                text = "$valuePrefix$valueFormatted",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = valueColor
                )
            )
        }
    }
}

private data class IconConfig(
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
    val backgroundColor: Color,
    val tint: Color
)

@Preview
@Composable
fun TransactionItemPreview() {
    FinanceFlowTheme {
        Column(modifier = Modifier.padding(16.dp)) {
            TransactionItem(
                transaction = Transaction(
                    description = "Salário Mensal",
                    value = 5000.00,
                    type = TransactionType.INCOME,
                    date = "05/09/2023"
                )
            )
            TransactionItem(
                transaction = Transaction(
                    description = "Supermercado",
                    value = 450.00,
                    type = TransactionType.EXPENSE,
                    date = "15/09/2023"
                )
            )
        }
    }
}
