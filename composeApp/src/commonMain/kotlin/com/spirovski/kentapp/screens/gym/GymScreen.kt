package com.spirovski.kentapp.screens.gym

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.spirovski.kentapp.components.ButtonMeals
import com.spirovski.kentapp.components.KentBottomAppBar
import com.spirovski.kentapp.components.KentTopAppBar
import kentapp.composeapp.generated.resources.Res
import kentapp.composeapp.generated.resources.fitness_logo

@Preview
@Composable
fun GymScreen() {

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

            GymList(gyms = mutableListOf("Xtreme Fitness", "Flex Gym", "Planet Fitness"),
                gymLocation = mutableListOf("Bitola, MK", "Bitola, MK", "Bitola, MK"))

        }

    }

}

@Composable
fun ScreenName() {

    Card(modifier = Modifier.padding(12.dp),
        elevation = CardDefaults.cardElevation(4.dp)) {

        Column(modifier = Modifier.background(Color.White).fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally) {

            Text(text = "Local Gyms",
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(10.dp))

        }

    }

}

@Composable
fun GymList(gyms: MutableList<String>, gymLocation: MutableList<String>) {

    val expandedStates = remember { mutableStateListOf(*Array(gyms.size) { false }) }

    LazyColumn(modifier = Modifier
        .fillMaxSize()
        .padding(8.dp)) {

        items(gyms.size) { index ->

                    Card(modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp),
                        elevation = CardDefaults.cardElevation(4.dp),
                        shape = RectangleShape,
                        colors = CardDefaults.cardColors(containerColor = Color.White)
                    ) {

                        Row(modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically) {

                            Text(text = "${gyms[index]} | ${gymLocation[index]}",
                                modifier = Modifier.padding(16.dp))

                            IconButton(onClick = {
                                expandedStates[index] = !expandedStates[index]
                            }) {

                                Icon(imageVector = if (expandedStates[index]) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                                    contentDescription = "Strelkata nagore/nadolu")

                            }

                        }

                        AnimatedVisibility(visible = expandedStates[index]) {

                            Column {
                                HorizontalDivider(thickness = 2.dp, color = Color(0xFFCCCCCC))
                            }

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
fun BuySubscription() {

}