package com.spirovski.kentapp.screens.exercises_edit

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.spirovski.kentapp.components.ButtonMeals
import com.spirovski.kentapp.components.KentBottomAppBar
import com.spirovski.kentapp.components.KentTopAppBar
import com.spirovski.kentapp.components.UniTextField
import kentapp.composeapp.generated.resources.Res
import kentapp.composeapp.generated.resources.fitness_logo

@Composable
@Preview
fun EditExercisesScreen(initialExerciseName: String = "") {

    Scaffold(
        topBar = { KentTopAppBar(logo = Res.drawable.fitness_logo) },
        bottomBar = { KentBottomAppBar() }
    ) {

        Column(modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFe7e7e7))
            .padding(it)
            .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)) {

            screenName()

            exerciseDetails()

            //TODO: Youtube video za vezhbata - klavanje preku Youtube link

            ButtonMeals(text = "Save Exercise",
                onClick = {})

        }

    }

}

@Composable
fun screenName() {

    Card(modifier = Modifier.padding(12.dp),
        elevation = CardDefaults.cardElevation(4.dp)) {

        Column(modifier = Modifier.background(Color.White).fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally) {

            Text(text = "Edit or Add Exercises",
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(10.dp))

        }

    }

}

@Composable
fun exerciseDetails() {

    var expanded1 by remember { mutableStateOf(false) }
    var expanded2 by remember { mutableStateOf(false) }

    val bodyParts = listOf("Chest", "Back", "Legs", "Shoulders", "Biceps", "Triceps")
    val categoryExercise = listOf("Isolation", "Compound")

    var exerciseName by remember { mutableStateOf("") }
    var exerciseBodyPart by remember { mutableStateOf("") }
    var exerciseCategory by remember { mutableStateOf("") }
    var exerciseDescription by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(2.dp)) {

        Card(modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 4.dp),
            elevation = CardDefaults.cardElevation(4.dp)) {

            Column(modifier = Modifier.background(Color.White).fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally) {

                UniTextField(
                    value = exerciseName,
                    onValueChange = { exerciseName = it },
                    placeholder = "Enter exercise name",
                    modifier = Modifier.fillMaxWidth(),
                    unfocusedContainerColor = Color.White,
                    focusedContainerColor = Color.White,
                    placeholderColor = Color(0xFFAAAAAA))

            }

        }

        Card(modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 4.dp),
            elevation = CardDefaults.cardElevation(4.dp)) {

            Column(modifier = Modifier.background(Color.White).fillMaxWidth()) {

                Row(modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically) {

                    Box(modifier = Modifier.weight(1f)) {

                        UniTextField(
                            value = exerciseBodyPart,
                            onValueChange = { exerciseBodyPart = it },
                            placeholder = "Choose part of the body",
                            unfocusedContainerColor = Color.White,
                            focusedContainerColor = Color.White,
                            placeholderColor = Color(0xFFAAAAAA),
                            modifier = Modifier.fillMaxWidth()
                        )

                        DropdownMenu(
                            expanded = expanded1,
                            onDismissRequest = { expanded1 = false }
                        ) {
                            bodyParts.forEach { part ->
                                DropdownMenuItem(
                                    text = { Text(part) },
                                    onClick = {
                                        exerciseBodyPart = part
                                        expanded1 = false
                                    }
                                )
                            }
                        }

                    }

                    IconButton(onClick = {
                        expanded1 =! expanded1
                    }) {

                        Icon(imageVector = if (expanded1) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                            contentDescription = "Strelkata nagore/nadolu")

                    }

                }
                
            }

        }

        Card(modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 4.dp),
            elevation = CardDefaults.cardElevation(4.dp)) {

            Column(modifier = Modifier.background(Color.White).fillMaxWidth()) {

                Row(modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically) {

                    Box(modifier = Modifier.weight(1f)) {

                        UniTextField(
                            value = exerciseCategory,
                            onValueChange = { exerciseCategory = it },
                            placeholder = "Choose exercise category",
                            unfocusedContainerColor = Color.White,
                            focusedContainerColor = Color.White,
                            placeholderColor = Color(0xFFAAAAAA)
                        )

                        DropdownMenu(
                            expanded = expanded2,
                            onDismissRequest = { expanded2 = false }
                        ) {

                            categoryExercise.forEach { category ->
                                DropdownMenuItem(
                                    text = { Text(category) },
                                    onClick = {
                                        exerciseCategory = category
                                        expanded2 = false
                                    }
                                )
                            }

                        }

                    }

                    IconButton(onClick = {
                        expanded2 =! expanded2
                    }) {

                        Icon(imageVector = if (expanded2) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                            contentDescription = "Strelkata nagore/nadolu")

                    }

                }

            }

        }

        Card(modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 4.dp),
            elevation = CardDefaults.cardElevation(4.dp)) {

            Column(modifier = Modifier.background(Color.White).fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally) {

                UniTextField(
                    value = exerciseDescription,
                    onValueChange = { exerciseDescription = it },
                    placeholder = "Enter exercise description",
                    modifier = Modifier.fillMaxWidth(),
                    unfocusedContainerColor = Color.White,
                    focusedContainerColor = Color.White,
                    placeholderColor = Color(0xFFAAAAAA))

            }

        }

    }

}