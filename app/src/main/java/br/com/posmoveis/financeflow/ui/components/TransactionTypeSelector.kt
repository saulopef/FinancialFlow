package br.com.posmoveis.financeflow.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import br.com.posmoveis.financeflow.model.TransactionType
import br.com.posmoveis.financeflow.ui.theme.FinanceFlowTheme
import br.com.posmoveis.financeflow.ui.theme.GreenIncome
import br.com.posmoveis.financeflow.ui.theme.RedExpense

@Composable
fun TransactionTypeSelector(
    selectedType: TransactionType,
    onTypeSelected: (TransactionType) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth()
    ) {
        // Income Button
        TypeButton(
            text = "Receita",
            isSelected = selectedType == TransactionType.INCOME,
            activeColor = GreenIncome,
            icon = Icons.Default.ArrowUpward,
            onClick = { onTypeSelected(TransactionType.INCOME) },
            modifier = Modifier.weight(1f)
        )

        Spacer(modifier = Modifier.width(16.dp))

        // Expense Button
        TypeButton(
            text = "Despesa",
            isSelected = selectedType == TransactionType.EXPENSE,
            activeColor = RedExpense,
            icon = Icons.Default.ArrowDownward,
            onClick = { onTypeSelected(TransactionType.EXPENSE) },
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
private fun TypeButton(
    text: String,
    isSelected: Boolean,
    activeColor: Color,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val containerColor by animateColorAsState(
        targetValue = if (isSelected) Color.White else Color(0xFFF0F0F0),
        label = "containerColor"
    )
    
    val contentColor by animateColorAsState(
        targetValue = if (isSelected) activeColor else Color.Gray,
        label = "contentColor"
    )

    val borderColor by animateColorAsState(
        targetValue = if (isSelected) activeColor else Color.Transparent,
        label = "borderColor"
    )

    OutlinedButton(
        onClick = onClick,
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = containerColor,
            contentColor = contentColor
        ),
        border = BorderStroke(1.dp, borderColor)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = contentColor
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(text = text)
    }
}

@Preview
@Composable
fun TransactionTypeSelectorPreview() {
    FinanceFlowTheme {
        TransactionTypeSelector(
            selectedType = TransactionType.EXPENSE,
            onTypeSelected = {}
        )
    }
}
