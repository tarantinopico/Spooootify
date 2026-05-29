package com.spotifyclone.ios.presentation.components

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.spotifyclone.ios.presentation.navigation.Screen
import com.spotifyclone.ios.presentation.theme.IOSBlueLight
import com.spotifyclone.ios.presentation.theme.IOSBlueDark
import com.spotifyclone.ios.util.iosBackgroundBlur
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.LibraryMusic
import androidx.compose.material.icons.rounded.Settings

@Composable
fun IOSTabBar(navController: NavController) {
    val items = listOf(
        Screen.Home to Icons.Rounded.Home,
        Screen.Search to Icons.Rounded.Search,
        Screen.Downloads to Icons.Rounded.LibraryMusic,
        Screen.Settings to Icons.Rounded.Settings
    )

    val navBackStackEntry = navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry.value?.destination?.route

    val isDark = isSystemInDarkTheme()
    val primaryColor = if (isDark) IOSBlueDark else IOSBlueLight

    NavigationBar(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .iosBackgroundBlur(isSystemInDarkTheme = isDark),
        containerColor = Color.Transparent,
        contentColor = primaryColor,
        tonalElevation = 0.dp
    ) {
        items.forEach { (screen, icon) ->
            val label = screen.route.replaceFirstChar { it.uppercase() }
            val selected = currentRoute == screen.route
            NavigationBarItem(
                selected = selected,
                onClick = {
                    if (!selected) {
                        navController.navigate(screen.route) {
                            popUpTo(Screen.Home.route) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                },
                icon = { Icon(icon, contentDescription = label) },
                label = { Text(label, fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = primaryColor,
                    selectedTextColor = primaryColor,
                    unselectedIconColor = Color.Gray,
                    unselectedTextColor = Color.Gray,
                    indicatorColor = Color.Transparent
                )
            )
        }
    }
}
