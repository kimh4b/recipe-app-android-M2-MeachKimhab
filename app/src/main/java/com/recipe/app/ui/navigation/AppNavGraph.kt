package com.recipe.app.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.recipe.app.ui.screens.detail.MealDetailScreen
import com.recipe.app.ui.screens.explore.ExploreScreen
import com.recipe.app.ui.screens.favourites.FavouritesScreen
import com.recipe.app.ui.screens.home.HomeScreen
import com.recipe.app.ui.screens.onboarding.OnboardingScreen
import com.recipe.app.ui.screens.onboarding.OnboardingViewModel

sealed class Screen(val route: String) {
    object Onboarding : Screen("onboarding")
    object Home : Screen("home")
    object Explore : Screen("explore")
    object Favourites : Screen("favourites")
    object MealDetail : Screen("meal_detail/{mealId}") {
        fun createRoute(id: String) = "meal_detail/$id"
    }
}

data class BottomNavItem(val label: String, val icon: ImageVector, val screen: Screen)

val bottomNavItems = listOf(
    BottomNavItem("Home", Icons.Default.Home, Screen.Home),
    BottomNavItem("Explore", Icons.Default.Search, Screen.Explore),
    BottomNavItem("Favourites", Icons.Default.Favorite, Screen.Favourites),
)

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()
    val onboardingVm: OnboardingViewModel = hiltViewModel()
    val onboardingDone by onboardingVm.onboardingDone.collectAsState(initial = null)

    if (onboardingDone == null) return // wait for datastore

    val startDestination = if (onboardingDone == true) Screen.Home.route else Screen.Onboarding.route



    Scaffold(
        bottomBar = {
            val navBackStackEntry by navController.currentBackStackEntryAsState()
            val currentDest = navBackStackEntry?.destination
            val currentRoute = currentDest?.route
            if (currentRoute in listOf(Screen.Home.route, Screen.Explore.route, Screen.Favourites.route)) {
                NavigationBar {
                    bottomNavItems.forEach { item ->
                        NavigationBarItem(
                            selected = currentDest?.hierarchy?.any { it.route == item.screen.route } == true,
                            onClick = {
                                navController.navigate(item.screen.route) {
                                    popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = { Icon(item.icon, contentDescription = item.label) },
                            label = { Text(item.label) }
                        )
                    }
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = startDestination,
            modifier = Modifier.padding(padding)
        ) {
            composable(Screen.Onboarding.route) {
                OnboardingScreen(
                    onFinish = {
                        onboardingVm.setOnboardingDone()
                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Onboarding.route) { inclusive = true }
                        }
                    }
                )
            }
            composable(Screen.Home.route) {
                HomeScreen(
                    onMealClick = { id -> navController.navigate(Screen.MealDetail.createRoute(id)) },
                    onCategoryClick = { category ->
                        navController.navigate(Screen.Explore.route + "?category=$category")
                    }
                )
            }
            composable(
                route = Screen.Explore.route + "?category={category}",
                arguments = listOf(navArgument("category") { defaultValue = "" })
            ) { backStack ->
                val preselectedCategory = backStack.arguments?.getString("category") ?: ""
                ExploreScreen(
                    preselectedCategory = preselectedCategory,
                    onMealClick = { id -> navController.navigate(Screen.MealDetail.createRoute(id)) }
                )
            }
            composable(Screen.Explore.route) {
                ExploreScreen(
                    onMealClick = { id -> navController.navigate(Screen.MealDetail.createRoute(id)) }
                )
            }
            composable(Screen.Favourites.route) {
                FavouritesScreen(
                    onMealClick = { id -> navController.navigate(Screen.MealDetail.createRoute(id)) }
                )
            }
            composable(
                route = Screen.MealDetail.route,
                arguments = listOf(navArgument("mealId") { type = NavType.StringType })
            ) {
                MealDetailScreen(
                    onBack = { navController.navigateUp() }
                )
            }
        }
    }
}
