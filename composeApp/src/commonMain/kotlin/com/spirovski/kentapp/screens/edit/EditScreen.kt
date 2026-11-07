package com.spirovski.kentapp.screens.edit

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Tab
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.spirovski.kentapp.components.ButtonMeals
import com.spirovski.kentapp.components.KentBottomAppBar
import com.spirovski.kentapp.components.KentTopAppBar
import com.spirovski.kentapp.components.UniTextField
import com.spirovski.kentapp.navigation.Routes
import com.spirovski.kentapp.navigation.navigateToScreen
import com.spirovski.kentapp.screens.home.BottomBarTabs
import kentapp.composeapp.generated.resources.Res
import kentapp.composeapp.generated.resources.fitness_logo

@Composable
@Preview
fun EditScreen() {

    val bottomBarIcons = listOf(
        BottomBarTabs(icon = Icons.Default.Home, onClick = { navigateToScreen(Routes.Home) }),
        BottomBarTabs(icon = Icons.Default.AccountCircle, onClick = {}),
        BottomBarTabs(icon = Icons.Default.Add, onClick = {}),
        BottomBarTabs(icon = Icons.Default.Tab, onClick = {})
    )

    Scaffold(
        topBar = { KentTopAppBar(logo = Res.drawable.fitness_logo) },
        bottomBar = { KentBottomAppBar() }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(Color.White)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {

            PersonalInfo()
            PersonalParameters()
            ButtonMeals(text = "Save",
                modifier = Modifier.fillMaxWidth().padding(horizontal = 40.dp),
                onClick = {

                })

        }

    }

}

@Composable
fun PersonalInfo() {

    var firstNameInfo by remember { mutableStateOf("") }
    var lastNameInfo by remember { mutableStateOf("") }
    var emailInfo by remember { mutableStateOf("") }
    var phoneNumberInfo by remember { mutableStateOf("") }

    Card(modifier = Modifier.padding(12.dp),
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(Color.White)) {

        Text(text = "Personal Info",
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
            textAlign = TextAlign.Center,
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp)

        Row(
            modifier = Modifier
                .background(Color.White)
                .fillMaxWidth()
                .padding(start = 12.dp, end = 12.dp, bottom = 12.dp, top = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.Top
        ) {

            Card(modifier = Modifier.weight(1f)) {

                Column(modifier = Modifier.background(Color.White),
                    verticalArrangement = Arrangement.spacedBy(10.dp)) {

                    UniTextField(
                        value = firstNameInfo,
                        onValueChange = { firstNameInfo = it },
                        placeholder = "First Name")

                    UniTextField(
                        value = lastNameInfo,
                        onValueChange = { lastNameInfo = it },
                        placeholder = "Last Name")

                }
                
            }

            Card(modifier = Modifier.weight(1f)) {

                Column(modifier = Modifier.background(Color.White),
                    verticalArrangement = Arrangement.spacedBy(10.dp)) {

                    UniTextField(
                        value = emailInfo,
                        onValueChange = { emailInfo = it },
                        placeholder = "Email")

                    UniTextField(
                        value = phoneNumberInfo,
                        onValueChange = { phoneNumberInfo = it },
                        placeholder = "Phone Number")

                }

            }

        }

    }

}

@Composable
fun PersonalParameters() {

    var heightInfo by remember { mutableStateOf("") }
    var weightInfo by remember { mutableStateOf("") }
    var phaseInfo by remember { mutableStateOf("") }
    var workoutInfo by remember { mutableStateOf("") }

    Card(modifier = Modifier.padding(12.dp),
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(Color.White)) {

        Text(text = "Personal Parameters",
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
            textAlign = TextAlign.Center,
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp)

        Row(
            modifier = Modifier
                .background(Color.White)
                .fillMaxWidth()
                .padding(start = 12.dp, end = 12.dp, bottom = 12.dp, top = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.Top
        ) {

            Card(modifier = Modifier.weight(1f)) {

                Column(modifier = Modifier.background(Color.White),
                    verticalArrangement = Arrangement.spacedBy(10.dp)) {

                    UniTextField(
                        value = heightInfo,
                        onValueChange = { heightInfo = it },
                        placeholder = "Height")

                    UniTextField(
                        value = weightInfo,
                        onValueChange = { weightInfo = it },
                        placeholder = "Weight")

                }

            }

            Card(modifier = Modifier.weight(1f)) {

                Column(modifier = Modifier.background(Color.White),
                    verticalArrangement = Arrangement.spacedBy(10.dp)) {

                    UniTextField(
                        value = phaseInfo,
                        onValueChange = { phaseInfo = it },
                        placeholder = "Phase")

                    UniTextField(
                        value = workoutInfo,
                        onValueChange = { workoutInfo = it },
                        placeholder = "Phone Number")

                }

            }

        }

    }

}