package br.com.posmoveis.financeflow

import android.app.Application
import br.com.posmoveis.financeflow.data.AppDatabase

class FinanceApplication : Application() {
    val database: AppDatabase by lazy { AppDatabase.getDatabase(this) }
}
