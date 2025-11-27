package com.example.gamesapp.ui.view

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.gamesapp.theme.BlackBackground
import com.example.gamesapp.theme.GamesAppTheme
import com.example.gamesapp.theme.Gold
import com.example.gamesapp.theme.Gold700
import com.example.gamesapp.ui.home.HomeScreen
import org.koin.compose.getKoin

class MainComposeActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()
            Scaffold(
                modifier = Modifier.fillMaxSize(),
                bottomBar = { BottomNavigationBar(navController) }
            ) { paddingValues ->
                AppNavigation(navController, Modifier.padding(paddingValues))
            }
        }
    }
}

// BottomNavigationBar.kt
@Composable
fun BottomNavigationBar(navController: NavHostController) {

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    NavigationBar(
        modifier = Modifier.wrapContentHeight(),
        containerColor = BlackBackground
    ) {
        Destination.entries.forEach { screen ->
            NavigationBarItem(
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Gold,
                    selectedTextColor = Gold,
                    unselectedIconColor = Gold700,
                    unselectedTextColor = Gold700,
                    indicatorColor = BlackBackground
                ),
                selected = currentRoute == screen.route,
                onClick = { navController.navigate(screen.route) },
                icon = { Icon(screen.icon, screen.contentDescription)},
                label = { Text(screen.label) },
                alwaysShowLabel = false
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BottomNavigationBarPreview() {
    /*
    GamesAppTheme {
        BottomNavigationBar(rememberNavController())
    }

     */
    BottomNavigationBar(rememberNavController())
}

// AppNavigation.kt
@Composable
fun AppNavigation(navController: NavHostController, modifier: Modifier = Modifier) {
    NavHost(navController, startDestination = Destination.Home.route, modifier = modifier) {
        composable(Destination.Home.route) { HomeScreen(navController, getKoin().get()) }
        //composable(Destination.Search.route) { SearchScreen(getKoin().get()) }
        //composable(Destination.Favorites.route) { FavoritesScreen(navController, getKoin().get()) }
        //composable(Destination.Profile.route) { ProfileScreen(getKoin().get()) }

        /*
        composable(
            route = "productDetail/{productJson}",
            arguments = listOf(navArgument("productJson") { type = NavType.StringType })
        ) { backStackEntry ->
            val productJson = backStackEntry.arguments?.getString("productJson") ?: ""
            val decodedJson = URLDecoder.decode(productJson, "UTF-8")
            val product = Gson().fromJson(decodedJson, Product::class.java)

            ProductDetailScreen(product, getKoin().get())
        }

         */
    }
}

@Preview
@Composable
fun AppNavigationPreview() {
    GamesAppTheme() {
        val navController = rememberNavController()
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            bottomBar = { BottomNavigationBar(navController.apply {
                currentDestination?.route = Destination.Home.route
            }) }
        ) { paddingValues ->
            AppNavigation(navController, Modifier.padding(paddingValues))
        }
    }
}

enum class Destination(
    val route: String,
    val label: String,
    val icon: ImageVector,
    val contentDescription: String
) {
    Home("home", "Home", Icons.Default.Home, "Home"),
    Search("search", "Search", Icons.Default.Search, "Search"),
    Favorites("favorites", "Favorites", Icons.Default.Favorite, "Favorites"),
    Profile("profile", "Profile", Icons.Default.Person, "Profile")
}