package com.spirovski.kentapp.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.spirovski.kentapp.screens.edit.EditScreen
import com.spirovski.kentapp.screens.exercises.ExercisesListScreen
import com.spirovski.kentapp.screens.exercises_edit.EditExercisesScreen
import com.spirovski.kentapp.screens.gym.GymScreen
import com.spirovski.kentapp.screens.home.HomeScrn
import com.spirovski.kentapp.screens.splash.KentSplashScreen
import com.spirovski.kentapp.screens.meal_description.MealDescpt
import com.spirovski.kentapp.screens.meals.MealsAll
import com.spirovski.kentapp.screens.workout.WorkoutScrn
import com.spirovski.kentapp.screens.login.LoginScreen
import com.spirovski.kentapp.screens.meal_description.MealDescriptionViewModel
import com.spirovski.kentapp.screens.profile.ProfileScreen
import com.spirovski.kentapp.screens.register.RegisterScreen
import com.spirovski.kentapp.screens.trainer.TrainerScreen

var navController: NavHostController? = null

@Composable
fun NavGraph() {

    val viewModel = viewModel<MealDescriptionViewModel>()

    navController = rememberNavController()

    NavHost(
        navController = navController!!,
        startDestination = Routes.Splash
    ) {

        composable<Routes.Splash> {
            KentSplashScreen()
        }

        composable<Routes.Login> {
            LoginScreen()
        }

        composable<Routes.Register> {
            RegisterScreen()
        }

        composable<Routes.Home> {
            HomeScrn()
        }

        composable<Routes.Meals> {
            MealsAll()
        }

        composable<Routes.MealDescript> { backStackEntry ->
            val route = backStackEntry.toRoute<Routes.MealDescript>()
            MealDescpt(initialMealName = route.mealName)
        }

        composable<Routes.Profile> {
            ProfileScreen()
        }

        composable<Routes.Workout> { backStackEntry ->
            val route = backStackEntry.toRoute<Routes.Workout>()
            WorkoutScrn(showWelcomeSnackbar = route.showWelcomeSnackbar)
        }

        composable<Routes.Edit> {
            EditScreen()
        }

        composable<Routes.Exercise> {
            ExercisesListScreen()
        }

        composable<Routes.ExerciseEdit> { backStackEntry ->
            val route1 = backStackEntry.toRoute<Routes.ExerciseEdit>()
            EditExercisesScreen(initialExerciseName = route1.exerciseName)
        }

        composable<Routes.Gym> {
            GymScreen()
        }

        composable<Routes.Trainer> {
            TrainerScreen()
        }

    }

}