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
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Statement) {
        composable<Statement> {
            StatementScreen(
                onNewTransactionClick = {
                    navController.navigate(Register)
                }
            )
        }
        composable<Register> {
            RegisterScreen(
                onBackClick = {
                    navController.popBackStack()
                },
                onSaveClick = {
                    // Logic to be implemented later
                    navController.popBackStack()
                }
            )
        }
    }
}
