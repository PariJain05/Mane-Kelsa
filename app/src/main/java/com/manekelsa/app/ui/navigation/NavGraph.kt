package com.manekelsa.app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.manekelsa.app.data.model.AvailabilityStatus
import com.manekelsa.app.data.model.Role
import com.manekelsa.app.data.model.User
import com.manekelsa.app.ui.screens.*

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Login : Screen("login")
    object RoleSelection : Screen("role_selection")
    object EmployerHome : Screen("employer_home")
    object WorkerHome : Screen("worker_home")
    object WorkerDetail : Screen("worker_detail")
}

@Composable
fun ManeKelsaNavGraph(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {
        composable(Screen.Splash.route) {
            SplashScreen(
                onSplashComplete = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            )
        }
        
        composable(Screen.Login.route) {
            val authViewModel: com.manekelsa.app.ui.viewmodel.AuthViewModel = androidx.hilt.navigation.compose.hiltViewModel()
            LoginScreen(
                viewModel = authViewModel,
                onLoginSuccess = {
                    navController.navigate(Screen.RoleSelection.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }
        
        composable(Screen.RoleSelection.route) {
            RoleSelectionScreen(
                onRoleSelected = { role ->
                    val nextRoute = if (role == Role.WORKER) Screen.WorkerHome.route else Screen.EmployerHome.route
                    navController.navigate(nextRoute) {
                        popUpTo(Screen.RoleSelection.route) { inclusive = true }
                    }
                }
            )
        }
        
        composable(Screen.EmployerHome.route) {
            // Mock data for UI preview
            val mockWorkers = listOf(
                User(id = "1", name = "Raju", skill = "Plumber", dailyRate = 800.0, phone = "9876543210"),
                User(id = "2", name = "Lakshmi", skill = "House Help", dailyRate = 500.0, phone = "9876543211")
            )
            EmployerHomeScreen(
                workers = mockWorkers,
                isLoading = false,
                onWorkerClick = { worker ->
                    // Normally pass ID and fetch, but for simplicity navigating to route
                    navController.navigate(Screen.WorkerDetail.route)
                }
            )
        }
        
        composable(Screen.WorkerHome.route) {
            WorkerHomeScreen(
                availabilityStatus = AvailabilityStatus.AVAILABLE,
                onToggleAvailability = { /* Update VM */ }
            )
        }
        
        composable(Screen.WorkerDetail.route) {
            val mockWorker = User(id = "1", name = "Raju", skill = "Plumber", dailyRate = 800.0, phone = "9876543210", description = "I have 10 years of experience in plumbing.")
            WorkerDetailScreen(
                worker = mockWorker,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
