package com.spirovski.kentapp.screens.exercises

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import org.koin.core.component.KoinComponent

class ExerciseListViewModel : ViewModel(), KoinComponent {

    val exercises = mutableStateListOf<String>()
    val selectedExercises = mutableStateListOf<Int>()

    fun addExercise(name: String) {
        exercises.add(name)
    }

    fun removeSelected() {
        selectedExercises.sortedDescending().forEach { exercises.removeAt(it) }
        selectedExercises.clear()
    }

    fun toggleSelection(index: Int) {
        if (selectedExercises.contains(index)) selectedExercises.remove(index)
        else selectedExercises.add(index)
    }

}