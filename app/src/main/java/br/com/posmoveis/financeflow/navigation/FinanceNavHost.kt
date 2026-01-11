package br.com.posmoveis.financeflow.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import br.com.posmoveis.financeflow.ui.screens.RegisterScreen
import br.com.posmoveis.financeflow.ui.screens.StatementScreen
import kotlinx.serialization.Serializable

@Serializable
object Statement

@Serializable
object Register

@Composable
fun FinanceNavHost() {
    val context = androidx.compose.ui.platform.LocalContext.current
    val application = context.applicationContext as br.com.posmoveis.financeflow.FinanceApplication
    val db = application.database
    val viewModel: br.com.posmoveis.financeflow.viewmodel.FinanceViewModel = androidx.lifecycle.viewmodel.compose.viewModel(
        factory = br.com.posmoveis.financeflow.viewmodel.FinanceViewModelFactory(db.transactionDao())
    )
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Statement) {
        composable<Statement> {
            StatementScreen(
                viewModel = viewModel,
                onNewTransactionClick = {
                    navController.navigate(Register)
                }
            )
        }
        composable<Register> {
            RegisterScreen(
                viewModel = viewModel,
                onBackClick = {
                    navController.popBackStack()
                },
                onSaveClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}
