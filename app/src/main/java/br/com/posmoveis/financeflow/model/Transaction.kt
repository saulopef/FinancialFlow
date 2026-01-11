package br.com.posmoveis.financeflow.model

enum class TransactionType {
    INCOME, EXPENSE
}

data class Transaction(
    val id: Int = 0,
    val description: String,
    val value: Double,
    val type: TransactionType,
    val date: String
)
