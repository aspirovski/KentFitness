package com.spirovski.kentapp.screens.exercises

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.spirovski.kentapp.components.ButtonMeals
import com.spirovski.kentapp.components.KentBottomAppBar
import com.spirovski.kentapp.components.KentTopAppBar
import com.spirovski.kentapp.navigation.Routes
import com.spirovski.kentapp.navigation.navigateToScreen
import kentapp.composeapp.generated.resources.Res
import kentapp.composeapp.generated.resources.fitness_logo
import org.koin.compose.viewmodel.koinViewModel

@Composable
@Preview
@OptIn(ExperimentalFoundationApi::class)
fun ExercisesListScreen() {

    val viewModel = koinViewModel<ExerciseListViewModel>()

    val exercises = remember { mutableStateListOf<String>() }
    val selectedExercises = remember { mutableStateListOf<Int>() }

    Scaffold(
        topBar = { KentTopAppBar(logo = Res.drawable.fitness_logo) },
        bottomBar = { KentBottomAppBar() }
    ) {

        Column(modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(it)
            .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally) {

            ExercisesList(exercise = exercises, selectedExercise = selectedExercises)

            ButtonMeals("Add Exercise",
                modifier = Modifier.fillMaxWidth().padding(10.dp),
                onClick = {
                    navigateToScreen(Routes.ExerciseEdit)
                })

            ButtonMeals("Remove Exercise",
                modifier = Modifier.fillMaxWidth().padding(10.dp),
                onClick = {
                    viewModel.removeSelected()
                })

        }

    }

}

@Composable
fun ExercisesList(exercise: MutableList<String>, selectedExercise: MutableList<Int>) {

    Card(modifier = Modifier
        .fillMaxWidth()
        .height(350.dp)
        .padding(horizontal = 16.dp),
        colors = CardDefaults.cardColors(Color.LightGray),
        shape = RoundedCornerShape(8.dp),
        elevation = CardDefaults.cardElevation(8.dp)
    ) {

        LazyColumn(modifier = Modifier.padding(8.dp)) {

            items(exercise.size) { index ->

                val isSelected = selectedExercise.contains(index)

                Card(modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
                    .combinedClickable(
                        onClick = {
                            navigateToScreen(Routes.ExerciseEdit(exercise[index]))
                        },
                        onLongClick = {
                            if (isSelected) selectedExercise.remove(index) else selectedExercise.add(index)
                        }
                    ),
                    elevation = CardDefaults.cardElevation(4.dp),
                    shape = RoundedCornerShape(5.dp)) {

                    Text(text = exercise[index], modifier = Modifier.padding(12.dp))

                }

            }

        }

    }

}