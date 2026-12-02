package com.spirovski.kentapp.screens.login

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.spirovski.kentapp.components.ButtonMeals
import com.spirovski.kentapp.components.KentTextField
import com.spirovski.kentapp.components.KentTopAppBar
import com.spirovski.kentapp.navigation.Routes
import com.spirovski.kentapp.navigation.navigateAndClear
import com.spirovski.kentapp.navigation.navigateToScreen
import kentapp.composeapp.generated.resources.Res
import kentapp.composeapp.generated.resources.fitness_logo
import org.koin.compose.viewmodel.koinViewModel

@Composable
@Preview
fun LoginScreen() {

    val viewModel = koinViewModel<LoginViewModel>()
    val state by viewModel.state.collectAsStateWithLifecycle()

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    LaunchedEffect(state.success) {
        if (state.success) navigateAndClear(Routes.Home)
    }

    Scaffold(
        topBar = { KentTopAppBar(logo = Res.drawable.fitness_logo) }
    ) {

        Column(modifier = Modifier
            .background(Color.White)
            .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center) {

            KentTextField(
                value = email,
                onValueChange = { email = it },
                label = "Email",
                leadingIcon = Icons.Default.Email,
                keyboardType = KeyboardType.Email,
                modifier = Modifier.fillMaxWidth().padding(horizontal = 40.dp, vertical = 6.dp)
            )

            KentTextField(
                value = password,
                onValueChange = { password = it },
                label = "Password",
                leadingIcon = Icons.Default.Lock,
                keyboardType = KeyboardType.Password,
                imeAction = ImeAction.Done,
                isPassword = true,
                modifier = Modifier.fillMaxWidth().padding(horizontal = 40.dp, vertical = 6.dp)
            )

            Row(horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 40.dp, vertical = 12.dp)) {

                Text(text = "Forgot Password")
                Text(text = "Save Password")

            }

            Spacer(modifier = Modifier.padding(vertical = 10.dp))

            state.error?.let { message ->
                AlertDialog(
                    onDismissRequest = viewModel::clearError,
                    title = { Text("Login failed") },
                    text = { Text(message) },
                    confirmButton = { ButtonMeals(text = "Ok", onClick = viewModel::clearError) }
                )
            }

            ButtonMeals(
                text = if (state.isLoading) "Logging in..." else "Login",
                modifier = Modifier.fillMaxWidth().padding(horizontal = 70.dp, vertical = 6.dp),
                onClick = { if (!state.isLoading) viewModel.login(email, password) }
            )

            ButtonMeals(
                text = "Create New Account",
                modifier = Modifier.fillMaxWidth().padding(horizontal = 70.dp),
                onClick = { navigateToScreen(Routes.Register) }
            )

        }

    }

}