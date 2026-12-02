package com.spirovski.kentapp.di

import com.spirovski.kentapp.data.AuthRepository
import com.spirovski.kentapp.data.TokenStorage
import com.spirovski.kentapp.data.createHttpClient
import com.spirovski.kentapp.screens.exercises.ExerciseListViewModel
import com.spirovski.kentapp.screens.login.LoginViewModel
import com.spirovski.kentapp.screens.meal_description.MealDescriptionViewModel
import com.spirovski.kentapp.screens.profile.ProfileScreenViewModel
import com.spirovski.kentapp.screens.register.RegisterViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val sharedModule = module {
    single { createHttpClient() }
    single { TokenStorage() }
    single { AuthRepository(get(), get()) }

    viewModelOf(::MealDescriptionViewModel)
    viewModelOf(::ProfileScreenViewModel)
    viewModelOf(::ExerciseListViewModel)
    viewModelOf(::LoginViewModel)
    viewModelOf(::RegisterViewModel)
}