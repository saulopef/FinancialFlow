package br.com.posmoveis.financeflow.model

enum class TipoMovimentacao {
    RECEITA, DESPESA
}

data class Movimentacao(
    val id: Int = 0,
    val descricao: String,
    val valor: Double,
    val tipo: TipoMovimentacao,
    val data: String
)
