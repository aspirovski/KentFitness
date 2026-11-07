package com.spirovski.kentapp.screens.trainer

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.spirovski.kentapp.components.ButtonMeals
import com.spirovski.kentapp.components.DivideHor
import com.spirovski.kentapp.components.KentBottomAppBar
import com.spirovski.kentapp.components.KentTopAppBar
import kentapp.composeapp.generated.resources.Res
import kentapp.composeapp.generated.resources.fitness_logo

@Preview
@Composable
fun TrainerScreen() {

    Scaffold(
        topBar = { KentTopAppBar(logo = Res.drawable.fitness_logo) },
        bottomBar = { KentBottomAppBar() }
    ) {

        Column(modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFe7e7e7))
            .padding(it),
            horizontalAlignment = Alignment.CenterHorizontally) {

            ScreenName()

            YourTrainer()

            DivideHor(modifier = Modifier.padding(top = 16.dp).fillMaxWidth())

            AllTrainers(trainers = listOf("Trainer 1", "Trainer 2", "Trainer 3"))

        }

    }

}

@Composable
fun ScreenName() {

    Card(modifier = Modifier.padding(12.dp),
        elevation = CardDefaults.cardElevation(4.dp)) {

        Column(modifier = Modifier.background(Color.White).fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally) {

            Text(text = "Personal Trainers",
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(10.dp))

        }

    }

}

@Composable
fun YourTrainer() {

    Row() {

        AsyncImage(model = null,
            contentDescription = "Trainer Headshot",
            modifier = Modifier.size(80.dp),
            contentScale = ContentScale.Crop)

        Column() {

            Text(text = "First Name",
                modifier = Modifier.padding(6.dp))
            Text(text = "Last Name",
                modifier = Modifier.padding(6.dp))
            Text(text = "Email",
                modifier = Modifier.padding(6.dp))
            Text(text = "Phone Number",
                modifier = Modifier.padding(6.dp))
            Text(text = "Portfolio Link",
                modifier = Modifier.padding(6.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {

                //TODO: Dugme i preostanato vreme

                ButtonMeals(text = "Buy Subscription",
                    onClick = {

                    })

                Column(horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center) {
                    Text(text = "Time Left")
                }

            }

        }

    }

}

@Composable
fun AllTrainers(trainers: List<String> = emptyList()) {

    val expandedStates = remember { mutableStateListOf(*Array(trainers.size) { false }) }

    LazyColumn(modifier = Modifier.fillMaxWidth().padding(start = 8.dp, end = 8.dp, top = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)) {

        items(trainers.size) { index ->

            Card(modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(4.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RectangleShape) {

                Row(modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically) {

                    Text(text = trainers[index],
                        modifier = Modifier.padding(16.dp))

                    IconButton(onClick = {
                        expandedStates[index] = !expandedStates[index]
                    }) {

                        Icon(imageVector = if (expandedStates[index]) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                            contentDescription = "Strelkata nagore/nadolu")

                    }

                }

                AnimatedVisibility(visible = expandedStates[index]) {

                    Column { HorizontalDivider(thickness = 2.dp, color = Color(0xFFCCCCCC)) }

                    Row(modifier = Modifier.fillMaxWidth().padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically) {

                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {

                            Text("Working hours")

                            Text("Actual full location")

                            Text("Card with slider for photos of the gym")

                        }

                        ButtonMeals(text = "Buy Subscription",
                            modifier = Modifier.padding(horizontal = 8.dp),
                            onClick = {

                                //TODO: BUY SUBSCRIPTION METHOD ; Cenovnikot vo dugmeto Buy Subscription

                            })

                    }

                }

            }

        }

    }

}

@Composable
fun BuyTrainer() {

}