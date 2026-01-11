package br.com.posmoveis.financeflow.data

import androidx.room.TypeConverter
import br.com.posmoveis.financeflow.model.TransactionType

class Converters {
    @TypeConverter
    fun fromTransactionType(value: TransactionType): String {
        return value.name
    }

    @TypeConverter
    fun toTransactionType(value: String): TransactionType {
        return TransactionType.valueOf(value)
    }
}
