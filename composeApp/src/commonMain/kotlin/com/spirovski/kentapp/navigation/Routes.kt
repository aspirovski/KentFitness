package com.spirovski.kentapp.navigation

import kotlinx.serialization.Serializable

fun navigateToScreen(route: Any) {
    navController?.navigate(route)
}

fun navigateAndClear(route: Any) {
    val controller = navController ?: return
    controller.navigate(route) {
        popUpTo(controller.graph.id) { inclusive = true }
    }
}

fun navigateBack() {
    navController?.navigateUp()
}

sealed interface Routes {

    @Serializable
    object Splash : Routes

    @Serializable
    object Register : Routes

    @Serializable
    object Login : Routes

    @Serializable
    object Home : Routes

    @Serializable
    object Meals: Routes

    @Serializable
    data class MealDescript(val mealName: String) : Routes

    @Serializable
    object Profile : Routes

    @Serializable
    data class Workout(val showWelcomeSnackbar: Boolean = true) : Routes

    @Serializable
    object Edit : Routes

    @Serializable
    object Exercise : Routes

    @Serializable
    data class ExerciseEdit(val exerciseName: String) : Routes

    @Serializable
    object Gym : Routes

    @Serializable
    object Trainer : Routes

}