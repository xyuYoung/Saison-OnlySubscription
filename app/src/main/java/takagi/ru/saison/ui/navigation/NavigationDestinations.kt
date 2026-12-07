package takagi.ru.saison.ui.navigation

sealed class Screen(val route: String) {
    object Subscription : Screen("subscription")
    object SubscriptionDetail : Screen("subscription_detail/{subscriptionId}") {
        fun createRoute(subscriptionId: Long) = "subscription_detail/$subscriptionId"
    }
    object Settings : Screen("settings")
}
