package com.fritorun.navigation

import androidx.compose.animation.*
import androidx.compose.animation.core.spring
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.IntOffset
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.fritorun.screens.auth.LoginScreen
import com.fritorun.screens.auth.RegisterScreen
import com.fritorun.screens.main.MainScreen
import com.fritorun.screens.recovery.NewRequestCodeScreen
import com.fritorun.screens.recovery.NewPasswordScreen
import com.fritorun.screens.recovery.VerifyCodeScreen

private val iosSpringOffset = spring<IntOffset>(
    dampingRatio = 0.8f,
    stiffness = 300f
)

private val iosSpringFloat = spring<Float>(
    dampingRatio = 0.8f,
    stiffness = 300f
)

private fun iosEnterTransition() = slideInHorizontally(
    initialOffsetX = { fullWidth -> fullWidth },
    animationSpec = iosSpringOffset
) + fadeIn(animationSpec = iosSpringFloat)

private fun iosExitTransition() = slideOutHorizontally(
    targetOffsetX = { fullWidth -> -fullWidth / 3 },
    animationSpec = iosSpringOffset
) + fadeOut(animationSpec = iosSpringFloat)

private fun iosPopEnterTransition() = slideInHorizontally(
    initialOffsetX = { fullWidth -> -fullWidth / 3 },
    animationSpec = iosSpringOffset
) + fadeIn(animationSpec = iosSpringFloat)

private fun iosPopExitTransition() = slideOutHorizontally(
    targetOffsetX = { fullWidth -> fullWidth },
    animationSpec = iosSpringOffset
) + fadeOut(animationSpec = iosSpringFloat)

@Composable
fun AppNavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Routes.LOGIN,
        enterTransition = { iosEnterTransition() },
        exitTransition = { iosExitTransition() },
        popEnterTransition = { iosPopEnterTransition() },
        popExitTransition = { iosPopExitTransition() }
    ) {
        composable(Routes.LOGIN) {
            LoginScreen(navController = navController)
        }

        composable(Routes.REGISTER) {
            RegisterScreen(navController = navController)
        }

        composable(Routes.REQUEST_CODE) {
            NewRequestCodeScreen(navController = navController)
        }

        composable(Routes.VERIFY_CODE) {
            VerifyCodeScreen(navController = navController)
        }

        composable(Routes.NEW_PASSWORD) {
            NewPasswordScreen(navController = navController)
        }

        composable(Routes.MAIN) {
            MainScreen(navController = navController)
        }
    }
}
