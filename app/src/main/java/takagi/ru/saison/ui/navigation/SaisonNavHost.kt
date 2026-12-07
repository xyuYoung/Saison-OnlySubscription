package takagi.ru.saison.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import takagi.ru.saison.ui.screens.settings.SettingsScreen
import takagi.ru.saison.ui.screens.subscription.SubscriptionDetailScreen
import takagi.ru.saison.ui.screens.subscription.SubscriptionScreen

@Composable
fun SaisonNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Subscription.route,
        modifier = modifier
    ) {
        composable(Screen.Subscription.route) {
            SubscriptionScreen(
                onNavigateToSettings = { navController.navigate(Screen.Settings.route) },
                onNavigateToDetail = { subscriptionId ->
                    navController.navigate(Screen.SubscriptionDetail.createRoute(subscriptionId))
                }
            )
        }

        composable(
            route = Screen.SubscriptionDetail.route,
            arguments = listOf(navArgument("subscriptionId") { type = NavType.LongType })
        ) { backStackEntry ->
            val subscriptionId = backStackEntry.arguments?.getLong("subscriptionId") ?: 0L
            SubscriptionDetailScreen(
                subscriptionId = subscriptionId,
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Screen.Settings.route) {
            SettingsScreen(onNavigateBack = { navController.popBackStack() })
        }
    }
}
