package com.example.uventapp.ui.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.uventapp.ui.screen.auth.LoginScreen
import com.example.uventapp.ui.screen.auth.RegistrationScreen
import com.example.uventapp.ui.screen.auth.SplashScreen
import com.example.uventapp.ui.screen.event.DetailEventScreen
import com.example.uventapp.ui.screen.event.EventListScreen
import com.example.uventapp.ui.screen.home.HomeScreen
import com.example.uventapp.ui.screen.registration.RegistrationFormScreen

object Screen {
    const val Splash = "splash"
    const val Login = "login"
    const val Register = "register"
    const val Home = "home"
    const val EventList = "event_list"
    const val DetailEvent = "detail_event"
    const val RegistrationForm = "registration_form"
    const val MyEvents = "my_events"
    const val Notifications = "notifications"
    const val Profile = "profile"
}

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Splash
    ) {
        // Layar Autentikasi
        composable(Screen.Splash) { SplashScreen(navController) }
        composable(Screen.Login) { LoginScreen(navController) }
        composable(Screen.Register) { RegistrationScreen(navController) }

        // Layar Utama & Navigasi Event
        composable(Screen.Home) { HomeScreen(navController) }
        composable(Screen.EventList) { EventListScreen(navController) }

        composable(
            route = "${Screen.DetailEvent}/{eventId}",
            arguments = listOf(navArgument("eventId") { type = NavType.StringType })
        ) { backStackEntry ->
            val eventId = backStackEntry.arguments?.getString("eventId")
            DetailEventScreen(navController = navController, eventId = eventId)
        }

        composable(Screen.RegistrationForm) { RegistrationFormScreen(navController) }

        // Placeholder untuk rute BottomNav lainnya
        composable(Screen.MyEvents) { TextPlaceholderScreen(title = "Event Saya") }
        composable(Screen.Notifications) { TextPlaceholderScreen(title = "Notifikasi") }
        composable(Screen.Profile) { TextPlaceholderScreen(title = "Akun/Profil") }
    }
}

@Composable
fun TextPlaceholderScreen(title: String) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(text = "$title Screen - Under Development")
    }
}
