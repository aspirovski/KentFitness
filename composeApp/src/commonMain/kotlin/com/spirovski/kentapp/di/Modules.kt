package com.spirovski.kentapp.di

import com.spirovski.kentapp.screens.exercises.ExerciseListViewModel
import com.spirovski.kentapp.screens.meal_description.MealDescriptionViewModel
import com.spirovski.kentapp.screens.profile.ProfileScreenViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val sharedModule = module {
    viewModelOf(::MealDescriptionViewModel)
    viewModelOf(::ProfileScreenViewModel)
    viewModelOf(::ExerciseListViewModel)
}